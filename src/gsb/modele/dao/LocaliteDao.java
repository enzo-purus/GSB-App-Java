package gsb.modele.dao;

import gsb.modele.Localite;

import java.sql.ResultSet;

/**
 * Accès à la table {@code LOCALITE}.
 */
public class LocaliteDao {

	/**
	 * Recherche une localité par son code postal.
	 *
	 * @param codeLocalite code postal (5 chiffres)
	 * @return la localité, ou {@code null} si elle n'existe pas ou si la
	 *         requête échoue
	 */
	public static Localite rechercher(String codeLocalite) {
		Localite uneLocalite = null;
		ResultSet reqSelection = ConnexionMySql
				.execReqSelection("select * from LOCALITE where CODEPOSTAL='" + codeLocalite + "'");
		try {
			if (reqSelection.next()) {
				uneLocalite = new Localite(reqSelection.getString(1), reqSelection.getString(2));
			}
		} catch (Exception e) {
			System.out.println(
					"erreur reqSelection.next() pour la requete - select * from LOCALITE where CODEPOSTAL='"
							+ codeLocalite + "'");
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return uneLocalite;
	}

	/**
	 * Création d'une localité : non implémentée.
	 *
	 * @param uneNouvelleLocalite non utilisé
	 * @return toujours {@code null}
	 * @deprecated stub, non implémenté
	 */
	@Deprecated
	public static char[] creer(Localite uneNouvelleLocalite) {
		return null;
	}
}