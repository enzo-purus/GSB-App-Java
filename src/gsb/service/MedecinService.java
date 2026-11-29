package gsb.service;

import gsb.modele.Medecin;
import gsb.modele.dao.MedecinDao;

/**
 * Règles métier liées aux médecins : recherche avec contrôle du paramètre.
 */
public class MedecinService {

	/**
	 * Recherche un médecin par son code.
	 *
	 * @param unCodeMedecin code du médecin recherché
	 * @return le médecin, ou {@code null} si le code est {@code null} ou inconnu
	 */
	public static Medecin rechercherMedecin(String unCodeMedecin) {
		Medecin unMedecin = null;
		try {
			if (unCodeMedecin == null) {
				throw new Exception("Donnee obligatoire : code");
			}
			unMedecin = MedecinDao.rechercher(unCodeMedecin);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return unMedecin;
	}
}