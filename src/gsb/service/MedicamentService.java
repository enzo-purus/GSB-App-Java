package gsb.service;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Règles métier liées aux médicaments : recherche avec contrôle du paramètre.
 */
public class MedicamentService {

	/**
	 * Recherche un médicament par son dépôt légal.
	 *
	 * @param unCodeMedicament dépôt légal recherché
	 * @return le médicament, ou {@code null} si le code est {@code null} ou
	 *         inconnu
	 */
	public static Medicament rechercherMedicament(String unCodeMedicament) {
		Medicament unMedicament = null;
		try {
			if (unCodeMedicament == null) {
				throw new Exception("Donnee obligatoire : code");
			}
			unMedicament = MedicamentDao.rechercher(unCodeMedicament);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return unMedicament;
	}
}