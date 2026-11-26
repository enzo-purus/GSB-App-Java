package gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import gsb.modele.Visite;

public class VisiteDao {

	private static final String COLONNES = "REFERENCE, DATEVISITE, COMMENTAIRE, MATRICULE, CODEMED, "
			+ "MED_OFFERT_1, QUANTITE_MED_1, MED_OFFERT_2, QUANTITE_MED_2";

	/** Double les apostrophes pour ne pas casser la requête. */
	private static String esc(String s) {
		return s == null ? "" : s.replace("\\", "\\\\").replace("'", "''");
	}

	/** Valeur SQL d'un texte : 'texte' ou NULL. */
	private static String sqlTexte(String s) {
		return (s == null || s.isEmpty()) ? "NULL" : "'" + esc(s) + "'";
	}

	private static Visite lire(ResultSet rs) throws SQLException {
		return new Visite(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
				rs.getString(6), rs.getInt(7), rs.getString(8), rs.getInt(9));
	}

	/** @return la visite, ou null si la référence n'existe pas */
	public static Visite rechercher(String reference) {
		Visite v = null;
		ResultSet rs = ConnexionMySql.execReqSelection(
				"select " + COLONNES + " from VISITE where REFERENCE = '" + esc(reference) + "'");
		if (rs == null) {
			return null;
		}
		try {
			if (rs.next()) {
				v = lire(rs);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return v;
	}

	/** Visites d'un visiteur pour une date (aaaa-mm-jj). */
	public static ArrayList<Visite> retournerVisites(String matricule, String dateSql) {
		ArrayList<Visite> liste = new ArrayList<Visite>();
		ResultSet rs = ConnexionMySql.execReqSelection("select " + COLONNES + " from VISITE where MATRICULE = '"
				+ esc(matricule) + "' and DATEVISITE = '" + esc(dateSql) + "' order by REFERENCE");
		if (rs == null) {
			return liste;
		}
		try {
			while (rs.next()) {
				liste.add(lire(rs));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return liste;
	}

	public static ArrayList<String> retournerReferences() {
		return retournerColonne("select REFERENCE from VISITE order by REFERENCE");
	}

	public static ArrayList<String> retournerMatricules() {
		return retournerColonne("select MATRICULE from VISITEUR order by MATRICULE");
	}

	public static ArrayList<String> retournerCodesMedecins() {
		return retournerColonne("select CODEMED from MEDECIN order by CODEMED");
	}

	private static ArrayList<String> retournerColonne(String requete) {
		ArrayList<String> liste = new ArrayList<String>();
		ResultSet rs = ConnexionMySql.execReqSelection(requete);
		if (rs == null) {
			return liste;
		}
		try {
			while (rs.next()) {
				liste.add(rs.getString(1));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return liste;
	}

	/** Prochaine référence libre : v0001, v0002... */
	public static String prochaineReference() {
		String max = null;
		ResultSet rs = ConnexionMySql.execReqSelection("select max(REFERENCE) from VISITE");
		if (rs != null) {
			try {
				if (rs.next()) {
					max = rs.getString(1);
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		ConnexionMySql.fermerConnexionBd();
		int numero = 0;
		try {
			if (max != null) {
				numero = Integer.parseInt(max.substring(1));
			}
		} catch (NumberFormatException e) {
			numero = 0;
		}
		return String.format("v%04d", numero + 1);
	}

	/** Crée une visite planifiée (commentaire et échantillons restent NULL). */
	public static int creer(Visite v) {
		int nb = ConnexionMySql.execReqMaj("insert into VISITE (REFERENCE, DATEVISITE, MATRICULE, CODEMED) values ('"
				+ esc(v.getReference()) + "', '" + esc(v.getDateVisite()) + "', '" + esc(v.getMatricule())
				+ "', '" + esc(v.getCodeMed()) + "')");
		ConnexionMySql.fermerConnexionBd();
		return nb;
	}

	/** Enregistre le commentaire et les échantillons offerts. */
	public static int mettreAJour(Visite v) {
		String q1 = v.getMedOffert1() == null ? "NULL" : String.valueOf(v.getQuantiteMed1());
		String q2 = v.getMedOffert2() == null ? "NULL" : String.valueOf(v.getQuantiteMed2());
		int nb = ConnexionMySql.execReqMaj("update VISITE set COMMENTAIRE = " + sqlTexte(v.getCommentaire())
				+ ", MED_OFFERT_1 = " + sqlTexte(v.getMedOffert1()) + ", QUANTITE_MED_1 = " + q1
				+ ", MED_OFFERT_2 = " + sqlTexte(v.getMedOffert2()) + ", QUANTITE_MED_2 = " + q2
				+ " where REFERENCE = '" + esc(v.getReference()) + "'");
		ConnexionMySql.fermerConnexionBd();
		return nb;
	}

	public static int mettreAJourCommentaire(String reference, String commentaire) {
		int nb = ConnexionMySql.execReqMaj("update VISITE set COMMENTAIRE = " + sqlTexte(commentaire)
				+ " where REFERENCE = '" + esc(reference) + "'");
		ConnexionMySql.fermerConnexionBd();
		return nb;
	}
	
	/**
	 * Médecins jamais visités ou dont la dernière visite date de plus de 8 mois.
	 *
	 * @return une liste de tableaux {code, nom, prénom, dernière visite ("Jamais" si aucune)}
	 */
	public static ArrayList<String[]> retournerMedecinsARevoir() {
		ArrayList<String[]> liste = new ArrayList<String[]>();
		ResultSet rs = ConnexionMySql.execReqSelection(
				"select m.CODEMED, m.NOM, m.PRENOM, max(v.DATEVISITE) "
				+ "from MEDECIN m left join VISITE v on v.CODEMED = m.CODEMED "
				+ "group by m.CODEMED, m.NOM, m.PRENOM "
				+ "having max(v.DATEVISITE) is null "
				+ "or max(v.DATEVISITE) < date_format(date_sub(curdate(), interval 8 month), '%Y-%m-%d') "
				+ "order by max(v.DATEVISITE)");
		if (rs == null) {
			return liste;
		}
		try {
			while (rs.next()) {
				String derniere = rs.getString(4) == null ? "Jamais" : rs.getString(4);
				liste.add(new String[] { rs.getString(1), rs.getString(2), rs.getString(3), derniere });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return liste;
	}
}