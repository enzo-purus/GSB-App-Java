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
	
	/**
	 * Contrôle les saisies puis enregistre un nouveau médicament.
	 *
	 * @param depotLegal       dépôt légal (obligatoire, unique, 10 caractères maximum)
	 * @param nomCommercial    nom commercial (obligatoire, 25 caractères maximum)
	 * @param composition      composition (255 caractères maximum)
	 * @param effets           effets (255 caractères maximum)
	 * @param contreIndication contre-indications (255 caractères maximum)
	 * @param codeFamille      code de la famille (3 caractères maximum)
	 * @param libelleFamille   libellé de la famille (80 caractères maximum)
	 * @throws Exception avec un message clair si une règle n'est pas respectée,
	 *                   si le dépôt légal existe déjà ou si l'écriture échoue
	 */
	public static void ajouterMedicament(String depotLegal, String nomCommercial, String composition,
			String effets, String contreIndication, String codeFamille, String libelleFamille)
			throws Exception {
		if (depotLegal == null || depotLegal.trim().isEmpty()) {
			throw new Exception("Le dépôt légal est obligatoire.");
		}
		if (depotLegal.length() > 10) {
			throw new Exception("Le dépôt légal ne doit pas dépasser 10 caractères.");
		}
		if (nomCommercial == null || nomCommercial.trim().isEmpty()) {
			throw new Exception("Le nom commercial est obligatoire.");
		}
		if (nomCommercial.length() > 25) {
			throw new Exception("Le nom commercial ne doit pas dépasser 25 caractères.");
		}
		if (composition != null && composition.length() > 255) {
			throw new Exception("La composition ne doit pas dépasser 255 caractères.");
		}
		if (effets != null && effets.length() > 255) {
			throw new Exception("Les effets ne doivent pas dépasser 255 caractères.");
		}
		if (contreIndication != null && contreIndication.length() > 255) {
			throw new Exception("Les contre-indications ne doivent pas dépasser 255 caractères.");
		}
		if (codeFamille != null && codeFamille.length() > 3) {
			throw new Exception("Le code famille ne doit pas dépasser 3 caractères.");
		}
		if (libelleFamille != null && libelleFamille.length() > 80) {
			throw new Exception("Le libellé famille ne doit pas dépasser 80 caractères.");
		}
		if (MedicamentDao.rechercher(depotLegal) != null) {
			throw new Exception("Le dépôt légal " + depotLegal + " existe déjà.");
		}
		Medicament m = new Medicament(depotLegal, nomCommercial, composition, effets, contreIndication, null,
				codeFamille, libelleFamille);
		if (MedicamentDao.creer(m) != 1) {
			throw new Exception("L'enregistrement en base a échoué (voir la console).");
		}
	}
}