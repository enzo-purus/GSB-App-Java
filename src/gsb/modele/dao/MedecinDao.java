package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Medecin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Accès à la table {@code MEDECIN}. La localité de chaque médecin est lue par
 * {@link LocaliteDao}.
 */
public class MedecinDao {

	/**
	 * Recherche un médecin par son code.
	 *
	 * @param codeMedecin code du médecin (ex. m001)
	 * @return le médecin, ou {@code null} s'il n'existe pas ou si la requête
	 *         échoue
	 */
	public static Medecin rechercher(String codeMedecin) {
		Medecin unMedecin = null;
		Localite uneLocalite = null;
		ResultSet reqSelection = ConnexionMySql
				.execReqSelection("select * from MEDECIN where CODEMED ='" + codeMedecin + "'");
		try {
			if (reqSelection.next()) {
				uneLocalite = LocaliteDao.rechercher(reqSelection.getString(5));
				unMedecin = new Medecin(reqSelection.getString(1), reqSelection.getString(2),
						reqSelection.getString(3), reqSelection.getString(4), uneLocalite,
						reqSelection.getString(6), reqSelection.getString(7), reqSelection.getString(8));
			}
		} catch (Exception e) {
			System.out.println(
					"erreur reqSelection.next() pour la requete - select * from MEDECIN where CODEMED ='"
							+ codeMedecin + "'");
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unMedecin;
	}

	/**
	 * Retourne tous les médecins sous forme de liste.
	 *
	 * @return la liste des médecins (vide si la requête échoue)
	 */
	public static ArrayList<Medecin> retournerCollectionDesMedecins() {
		ArrayList<Medecin> collectionDesMedecins = new ArrayList<Medecin>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from MEDECIN");
		try {
			while (reqSelection.next()) {
				String codeMedecin = reqSelection.getString(1);
				collectionDesMedecins.add(MedecinDao.rechercher(codeMedecin));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesMedecins()");
		}
		return collectionDesMedecins;
	}

	/**
	 * Retourne tous les médecins sous forme de dictionnaire.
	 *
	 * @return une table associant chaque code à son médecin (vide si la
	 *         requête échoue)
	 */
	public static HashMap<String, Medecin> retournerDictionnaireDesMedecins() {
		HashMap<String, Medecin> diccoDesMedecins = new HashMap<String, Medecin>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from MEDECIN");
		try {
			while (reqSelection.next()) {
				String codeMedecin = reqSelection.getString(1);
				diccoDesMedecins.put(codeMedecin, MedecinDao.rechercher(codeMedecin));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDiccoDesMedecins()");
		}
		return diccoDesMedecins;
	}

	/**
	 * Création d'un médecin : non implémentée.
	 *
	 * @param unNouveauMedecin non utilisé
	 * @return toujours {@code null}
	 * @deprecated stub, non implémenté
	 */
	@Deprecated
	public static char[] creer(Medecin unNouveauMedecin) {
		return null;
	}
}