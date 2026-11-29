package gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import gsb.modele.Visite;

/**
 * Accès à la table {@code VISITE} : recherche, liste, création, mise à jour,
 * et requêtes annexes (références, visiteurs, médecins à revoir).
 * <p>
 * Les règles métier sont dans {@link gsb.service.VisiteService}.
 */
public class VisiteDao {

	/** Liste des colonnes lues, dans l'ordre attendu par {@link #lire(ResultSet)}. */
	private static final String COLONNES = "REFERENCE, DATEVISITE, COMMENTAIRE, MATRICULE, CODEMED, "
			+ "MED_OFFERT_1, QUANTITE_MED_1, MED_OFFERT_2, QUANTITE_MED_2";

	/**
	 * Double les apostrophes pour ne pas casser la requête SQL.
	 *
	 * @param s texte à protéger (peut être {@code null})
	 * @return le texte protégé, ou une chaîne vide si {@code s} est {@code null}
	 */
	private static String esc(String s) {
		return s == null ? "" : s.replace("\\", "\\\\").replace("'", "''");
	}

	/**
	 * Valeur SQL d'un texte.
	 *
	 * @param s texte (peut être {@code null} ou vide)
	 * @return {@code 'texte'} protégé, ou {@code NULL} si le texte est vide
	 */
	private static String sqlTexte(String s) {
		return (s == null || s.isEmpty()) ? "NULL" : "'" + esc(s) + "'";
	}

	/**
	 * Construit une visite à partir de la ligne courante d'un résultat.
	 *
	 * @param rs résultat positionné sur une ligne, colonnes dans l'ordre de
	 *           {@link #COLONNES}
	 * @return la visite lue
	 * @throws SQLException si une colonne ne peut pas être lue
	 */
	private static Visite lire(ResultSet rs) throws SQLException {
		return new Visite(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
				rs.getString(6), rs.getInt(7), rs.getString(8), rs.getInt(9));
	}

	/**
	 * Recherche une visite par sa référence.
	 *
	 * @param reference référence de la visite
	 * @return la visite, ou {@code null} si la référence n'existe pas
	 */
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

	/**
	 * Retourne les visites d'un visiteur pour une date.
	 *
	 * @param matricule matricule du visiteur
	 * @param dateSql   date au format aaaa-mm-jj
	 * @return la liste des visites, triées par référence (vide si aucune)
	 */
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

	/**
	 * Retourne toutes les références de visite (pour une liste déroulante).
	 *
	 * @return les références, triées
	 */
	public static ArrayList<String> retournerReferences() {
		return retournerColonne("select REFERENCE from VISITE order by REFERENCE");
	}

	/**
	 * Retourne tous les matricules de visiteurs (pour une liste déroulante).
	 *
	 * @return les matricules, triés
	 */
	public static ArrayList<String> retournerMatricules() {
		return retournerColonne("select MATRICULE from VISITEUR order by MATRICULE");
	}

	/**
	 * Retourne tous les codes de médecins (pour une liste déroulante).
	 *
	 * @return les codes, triés
	 */
	public static ArrayList<String> retournerCodesMedecins() {
		return retournerColonne("select CODEMED from MEDECIN order by CODEMED");
	}

	/**
	 * Exécute une requête qui renvoie une seule colonne de texte.
	 *
	 * @param requete requête SQL de type SELECT
	 * @return les valeurs de la première colonne (liste vide si la requête
	 *         échoue)
	 */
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

	/**
	 * Calcule la prochaine référence libre (v0001, v0002...).
	 *
	 * @return la référence suivante, au format {@code vNNNN}
	 */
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

	/**
	 * Crée une visite planifiée : le commentaire et les échantillons restent
	 * {@code NULL}.
	 *
	 * @param v la visite à enregistrer (référence, date, visiteur, médecin)
	 * @return 1 si l'insertion a réussi, 0 sinon
	 */
	public static int creer(Visite v) {
		int nb = ConnexionMySql.execReqMaj("insert into VISITE (REFERENCE, DATEVISITE, MATRICULE, CODEMED) values ('"
				+ esc(v.getReference()) + "', '" + esc(v.getDateVisite()) + "', '" + esc(v.getMatricule())
				+ "', '" + esc(v.getCodeMed()) + "')");
		ConnexionMySql.fermerConnexionBd();
		return nb;
	}

	/**
	 * Enregistre le commentaire et les échantillons offerts d'une visite.
	 *
	 * @param v la visite avec ses nouvelles valeurs (la référence identifie la
	 *          ligne à modifier)
	 * @return 1 si la mise à jour a réussi, 0 sinon
	 */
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

	/**
	 * Modifie uniquement le commentaire d'une visite.
	 *
	 * @param reference   référence de la visite
	 * @param commentaire nouveau commentaire (vide pour l'effacer)
	 * @return 1 si la mise à jour a réussi, 0 sinon
	 */
	public static int mettreAJourCommentaire(String reference, String commentaire) {
		int nb = ConnexionMySql.execReqMaj("update VISITE set COMMENTAIRE = " + sqlTexte(commentaire)
				+ " where REFERENCE = '" + esc(reference) + "'");
		ConnexionMySql.fermerConnexionBd();
		return nb;
	}

	/**
	 * Retourne les médecins jamais visités ou dont la dernière visite date de
	 * plus de 8 mois.
	 *
	 * @return une liste de tableaux {code, nom, prénom, dernière visite}, la
	 *         dernière visite valant « Jamais » si aucune visite n'existe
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