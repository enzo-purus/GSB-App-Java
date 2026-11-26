package gsb.service;

import gsb.modele.dao.StockerDao;
import gsb.modele.dao.VisiteurDao;

public class StockerService {

	/**
	 * @throws Exception avec un message clair si une règle n'est pas respectée
	 */
	public static void ajouterEchantillons(String matricule, String depotLegal, String quantiteSaisie)
			throws Exception {
		if (matricule == null || matricule.isEmpty()) {
			throw new Exception("Le visiteur est obligatoire.");
		}
		if (depotLegal == null || depotLegal.isEmpty()) {
			throw new Exception("Le médicament est obligatoire.");
		}
		int quantite;
		try {
			quantite = Integer.parseInt(quantiteSaisie.trim());
		} catch (NumberFormatException e) {
			throw new Exception("La quantité doit être un nombre entier.");
		}
		if (quantite <= 0) {
			throw new Exception("La quantité doit être supérieure à 0.");
		}
		if (VisiteurDao.rechercher(matricule) == null) {
			throw new Exception("Le visiteur " + matricule + " n'existe pas.");
		}
		if (!StockerDao.ajouterQuantite(matricule, depotLegal, quantite)) {
			throw new Exception("L'enregistrement en base a échoué (voir la console).");
		}
	}
}