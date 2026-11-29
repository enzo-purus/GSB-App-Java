package gsb.modele.dao;

import gsb.modele.Medicament;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Accès à la table {@code MEDICAMENT}.
 */
public class MedicamentDao {

	/**
	 * Recherche un médicament par son dépôt légal.
	 *
	 * @param codeMedicament dépôt légal du médicament
	 * @return le médicament, ou {@code null} s'il n'existe pas ou si la
	 *         requête échoue
	 */
	public static Medicament rechercher(String codeMedicament) {
		Medicament unMedicament = null;
		ResultSet reqSelection = ConnexionMySql
				.execReqSelection("select * from MEDICAMENT where MED_DEPOTLEGAL ='" + codeMedicament + "'");
		try {
			if (reqSelection != null && reqSelection.next()) {
				unMedicament = new Medicament(
						reqSelection.getString(1), // dépôt légal
						reqSelection.getString(2), // nom commercial
						reqSelection.getString(3), // composition
						reqSelection.getString(4), // effets
						reqSelection.getString(5), // contre-indications
						reqSelection.getString(6), // prix échantillon
						reqSelection.getString(7), // code famille
						reqSelection.getString(8)); // libellé famille
			}
		} catch (Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete medicament");
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unMedicament;
	}

	/**
	 * Retourne tous les médicaments sous forme de liste.
	 *
	 * @return la liste des médicaments (vide si la requête échoue)
	 */
	public static ArrayList<Medicament> retournerCollectionDesMedicament() {
		ArrayList<Medicament> collectionDesMedicaments = new ArrayList<Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT");
		try {
			if (reqSelection != null) {
				while (reqSelection.next()) {
					String codeMedicament = reqSelection.getString(1);
					collectionDesMedicaments.add(MedicamentDao.rechercher(codeMedicament));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesMedicament()");
		}
		return collectionDesMedicaments;
	}

	/**
	 * Retourne tous les médicaments sous forme de dictionnaire.
	 *
	 * @return une table associant chaque dépôt légal à son médicament (vide si
	 *         la requête échoue)
	 */
	public static HashMap<String, Medicament> retournerDictionnaireDesMedicament() {
		HashMap<String, Medicament> diccoDesMedicaments = new HashMap<String, Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT");
		try {
			if (reqSelection != null) {
				while (reqSelection.next()) {
					String codeMedicament = reqSelection.getString(1);
					diccoDesMedicaments.put(codeMedicament, MedicamentDao.rechercher(codeMedicament));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDiccoDesMedicaments()");
		}
		return diccoDesMedicaments;
	}

	/**
	 * Création d'un médicament : non implémentée.
	 *
	 * @param unNouveauMedicament non utilisé
	 * @return toujours {@code null}
	 * @deprecated stub, non implémenté
	 */
	@Deprecated
	public static char[] creer(Medicament unNouveauMedicament) {
		return null;
	}

	/**
	 * @return toujours {@code null}
	 * @deprecated stub : utiliser {@link #retournerCollectionDesMedicament()}
	 */
	@Deprecated
	public static ArrayList<Medicament> retournerCollectionDesMedicaments() {
		return null;
	}
}