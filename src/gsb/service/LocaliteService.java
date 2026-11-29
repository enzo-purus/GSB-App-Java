package gsb.service;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;

/**
 * Règles métier liées aux localités : recherche avec contrôle du paramètre.
 */
public class LocaliteService {

	/**
	 * Recherche une localité par son code postal.
	 *
	 * @param unCodeLocalite code postal recherché
	 * @return la localité, ou {@code null} si le code est {@code null} ou
	 *         inconnu
	 */
	public static Localite rechercherLocalite(String unCodeLocalite) {
		Localite unLocalite = null;
		try {
			if (unCodeLocalite == null) {
				throw new Exception("Donnee obligatoire : code");
			}
			unLocalite = LocaliteDao.rechercher(unCodeLocalite);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return unLocalite;
	}
}