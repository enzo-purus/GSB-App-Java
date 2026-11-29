package gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import gsb.modele.Stocker;

/**
 * Accès à la table {@code STOCK} (échantillons de médicaments par visiteur) et
 * lecture de la liste des médicaments.
 * <p>
 * Les contrôles de saisie sont faits par {@link gsb.service.StockerService}.
 */
public class StockerDao {

	/**
	 * Retourne le stock de tous les médicaments d'un visiteur.
	 *
	 * @param matricule matricule du visiteur
	 * @return la liste des lignes de stock (vide si le visiteur n'a aucun stock
	 *         ou si la requête échoue)
	 */
	public static ArrayList<Stocker> retournerStock(String matricule) {
		ArrayList<Stocker> liste = new ArrayList<Stocker>();
		ResultSet rs = ConnexionMySql.execReqSelection(
				"select s.MED_DEPOTLEGAL, m.MED_NOMCOMMERCIAL, s.STOCK from STOCK s, MEDICAMENT m "
				+ "where s.MED_DEPOTLEGAL = m.MED_DEPOTLEGAL and s.MATRICULE = '" + matricule + "'");
		if (rs == null) {
			return liste;
		}
		try {
			while (rs.next()) {
				liste.add(new Stocker(matricule, rs.getString(1), rs.getString(2), rs.getInt(3)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return liste;
	}

	/**
	 * Recherche la quantité en stock d'un médicament pour un visiteur.
	 *
	 * @param matricule  matricule du visiteur
	 * @param depotLegal dépôt légal du médicament
	 * @return la quantité en stock, ou -1 si le visiteur n'a pas encore ce
	 *         médicament (ou si la requête échoue)
	 */
	public static int rechercherQuantite(String matricule, String depotLegal) {
		int quantite = -1;
		ResultSet rs = ConnexionMySql.execReqSelection("select STOCK from STOCK where MATRICULE = '"
				+ matricule + "' and MED_DEPOTLEGAL = '" + depotLegal + "'");
		if (rs == null) {
			return -1;
		}
		try {
			if (rs.next()) {
				quantite = rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return quantite;
	}

	/**
	 * Ajoute une quantité au stock : met à jour la ligne si elle existe,
	 * sinon crée un enregistrement dans {@code STOCK}.
	 *
	 * @param matricule  matricule du visiteur
	 * @param depotLegal dépôt légal du médicament
	 * @param quantite   quantité à ajouter (supérieure à 0)
	 * @return {@code true} si l'écriture en base a réussi
	 */
	public static boolean ajouterQuantite(String matricule, String depotLegal, int quantite) {
		int nb;
		if (rechercherQuantite(matricule, depotLegal) == -1) {
			nb = ConnexionMySql.execReqMaj("insert into STOCK (MED_DEPOTLEGAL, MATRICULE, STOCK) values ('"
					+ depotLegal + "', '" + matricule + "', " + quantite + ")");
		} else {
			nb = ConnexionMySql.execReqMaj("update STOCK set STOCK = STOCK + " + quantite
					+ " where MATRICULE = '" + matricule + "' and MED_DEPOTLEGAL = '" + depotLegal + "'");
		}
		ConnexionMySql.fermerConnexionBd();
		return nb == 1;
	}

	/**
	 * Retourne la liste des médicaments pour alimenter une liste déroulante.
	 *
	 * @return des textes de la forme « dépôt légal - nom commercial », triés par
	 *         dépôt légal (liste vide si la requête échoue)
	 */
	public static ArrayList<String> retournerMedicaments() {
		ArrayList<String> liste = new ArrayList<String>();
		ResultSet rs = ConnexionMySql.execReqSelection(
				"select MED_DEPOTLEGAL, MED_NOMCOMMERCIAL from MEDICAMENT order by MED_DEPOTLEGAL");
		if (rs == null) {
			return liste;
		}
		try {
			while (rs.next()) {
				liste.add(rs.getString(1) + " - " + rs.getString(2));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return liste;
	}

	/**
	 * Retire une quantité du stock, uniquement si le stock est suffisant.
	 *
	 * @param matricule  matricule du visiteur
	 * @param depotLegal dépôt légal du médicament
	 * @param quantite   quantité à retirer
	 * @return {@code true} si le stock a bien été diminué, {@code false} si le
	 *         stock est insuffisant ou si l'écriture échoue
	 */
	public static boolean retirerQuantite(String matricule, String depotLegal, int quantite) {
		int nb = ConnexionMySql.execReqMaj("update STOCK set STOCK = STOCK - " + quantite
				+ " where MATRICULE = '" + matricule + "' and MED_DEPOTLEGAL = '" + depotLegal
				+ "' and STOCK >= " + quantite);
		ConnexionMySql.fermerConnexionBd();
		return nb == 1;
	}
}