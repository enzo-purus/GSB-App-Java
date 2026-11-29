package gsb.service;

import gsb.modele.dao.StockerDao;
import gsb.modele.dao.VisiteurDao;

/**
 * Règles métier liées aux échantillons de médicaments des visiteurs.
 * Cette classe contrôle les saisies puis appelle {@link StockerDao}.
 */
public class StockerService {

	/**
	 * Ajoute des échantillons au stock d'un visiteur. La ligne de stock est
	 * créée si le visiteur n'avait pas encore ce médicament, sinon la quantité
	 * est augmentée.
	 *
	 * @param matricule      matricule du visiteur (doit exister)
	 * @param depotLegal     dépôt légal du médicament
	 * @param quantiteSaisie quantité saisie (entier supérieur à 0)
	 * @throws Exception avec un message clair si le visiteur ou le médicament
	 *                   est vide, si la quantité n'est pas un entier supérieur
	 *                   à 0, si le visiteur n'existe pas ou si l'écriture en
	 *                   base échoue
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