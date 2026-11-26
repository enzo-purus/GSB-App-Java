package gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import gsb.modele.Stocker;

public class StockerDao {

	/** Stock de tous les médicaments d'un visiteur. */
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

	/** @return la quantité en stock, ou -1 si le visiteur n'a pas encore ce médicament */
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
	 * sinon crée un enregistrement dans STOCK.
	 *
	 * @return true si l'écriture en base a réussi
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

	/** Liste "depotLegal - nomCommercial" pour alimenter une liste déroulante. */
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
	 * Retire une quantité du stock (uniquement si le stock est suffisant).
	 *
	 * @return true si le stock a bien été diminué
	 */
	public static boolean retirerQuantite(String matricule, String depotLegal, int quantite) {
		int nb = ConnexionMySql.execReqMaj("update STOCK set STOCK = STOCK - " + quantite
				+ " where MATRICULE = '" + matricule + "' and MED_DEPOTLEGAL = '" + depotLegal
				+ "' and STOCK >= " + quantite);
		ConnexionMySql.fermerConnexionBd();
		return nb == 1;
	}
}