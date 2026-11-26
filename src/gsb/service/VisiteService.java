package gsb.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import gsb.modele.Visite;
import gsb.modele.dao.StockerDao;
import gsb.modele.dao.VisiteDao;
import gsb.modele.dao.VisiteurDao;

public class VisiteService {

	/** Convertit une date jj/mm/aaaa en aaaa-mm-jj (format de la base). */
	public static String convertirDate(String saisie) throws Exception {
		try {
			SimpleDateFormat entree = new SimpleDateFormat("dd/MM/yyyy");
			entree.setLenient(false);
			return new SimpleDateFormat("yyyy-MM-dd").format(entree.parse(saisie.trim()));
		} catch (ParseException | NullPointerException e) {
			throw new Exception("La date doit être au format jj/mm/aaaa.");
		}
	}

	public static Visite rechercherVisite(String reference) {
		if (reference == null || reference.trim().isEmpty()) {
			return null;
		}
		return VisiteDao.rechercher(reference.trim());
	}

	/**
	 * Planifie une visite (commentaire vide, pas encore effectuée).
	 *
	 * @param dateSaisie au format jj/mm/aaaa
	 * @throws Exception message clair si une règle n'est pas respectée
	 */
	public static void creerVisite(String reference, String dateSaisie, String matricule, String codeMed)
			throws Exception {
		if (reference == null || reference.trim().isEmpty()) {
			throw new Exception("La référence est obligatoire.");
		}
		reference = reference.trim();
		if (reference.length() > 5) {
			throw new Exception("La référence ne doit pas dépasser 5 caractères.");
		}
		String dateSql = convertirDate(dateSaisie);
		if (matricule == null || matricule.isEmpty()) {
			throw new Exception("Le visiteur est obligatoire.");
		}
		if (codeMed == null || codeMed.isEmpty()) {
			throw new Exception("Le médecin est obligatoire.");
		}
		if (VisiteDao.rechercher(reference) != null) {
			throw new Exception("La référence " + reference + " existe déjà.");
		}
		if (VisiteurDao.rechercher(matricule) == null) {
			throw new Exception("Le visiteur " + matricule + " n'existe pas.");
		}
		if (!VisiteDao.retournerCodesMedecins().contains(codeMed)) {
			throw new Exception("Le médecin " + codeMed + " n'existe pas.");
		}
		if (VisiteDao.creer(new Visite(reference, dateSql, null, matricule, codeMed, null, 0, null, 0)) != 1) {
			throw new Exception("L'enregistrement en base a échoué (voir la console).");
		}
	}

	/**
	 * Met à jour une visite : commentaire et échantillons offerts (2 maximum).
	 * Les échantillons sont retirés du stock du visiteur. Si les échantillons
	 * ont déjà été enregistrés, seul le commentaire est modifié (pour ne pas
	 * retirer deux fois le stock).
	 *
	 * @param depot1 dépôt légal du 1er médicament (vide si aucun)
	 * @param depot2 dépôt légal du 2e médicament (vide si aucun)
	 * @throws Exception message clair si une règle n'est pas respectée
	 */
	public static void mettreAJourVisite(String reference, String commentaire, String depot1, String q1Saisie,
			String depot2, String q2Saisie) throws Exception {
		if (reference == null || reference.trim().isEmpty()) {
			throw new Exception("La référence est obligatoire.");
		}
		reference = reference.trim();
		commentaire = commentaire == null ? "" : commentaire.trim();
		if (commentaire.length() > 100) {
			throw new Exception("Le commentaire ne doit pas dépasser 100 caractères.");
		}
		depot1 = (depot1 == null || depot1.isEmpty()) ? null : depot1;
		depot2 = (depot2 == null || depot2.isEmpty()) ? null : depot2;
		int q1 = lireQuantite(depot1, q1Saisie, 1);
		int q2 = lireQuantite(depot2, q2Saisie, 2);
		if (depot1 != null && depot1.equals(depot2)) {
			throw new Exception("Les deux médicaments doivent être différents.");
		}

		Visite v = VisiteDao.rechercher(reference);
		if (v == null) {
			throw new Exception("La visite " + reference + " n'existe pas.");
		}

		// Échantillons déjà enregistrés : on ne modifie que le commentaire
		if (v.getMedOffert1() != null || v.getMedOffert2() != null) {
			if (VisiteDao.mettreAJourCommentaire(reference, commentaire) != 1) {
				throw new Exception("L'enregistrement en base a échoué (voir la console).");
			}
			return;
		}

		// Vérification des stocks AVANT toute écriture
		verifierStock(v.getMatricule(), depot1, q1);
		verifierStock(v.getMatricule(), depot2, q2);

		// Retrait du stock (avec annulation si le 2e retrait échoue)
		boolean retire1 = false;
		if (depot1 != null) {
			if (!StockerDao.retirerQuantite(v.getMatricule(), depot1, q1)) {
				throw new Exception("Impossible de retirer le stock du médicament 1.");
			}
			retire1 = true;
		}
		if (depot2 != null && !StockerDao.retirerQuantite(v.getMatricule(), depot2, q2)) {
			if (retire1) {
				StockerDao.ajouterQuantite(v.getMatricule(), depot1, q1);
			}
			throw new Exception("Impossible de retirer le stock du médicament 2.");
		}

		Visite maj = new Visite(reference, v.getDateVisite(), commentaire, v.getMatricule(), v.getCodeMed(),
				depot1, q1, depot2, q2);
		if (VisiteDao.mettreAJour(maj) != 1) {
			// annulation des retraits de stock
			if (depot1 != null) {
				StockerDao.ajouterQuantite(v.getMatricule(), depot1, q1);
			}
			if (depot2 != null) {
				StockerDao.ajouterQuantite(v.getMatricule(), depot2, q2);
			}
			throw new Exception("L'enregistrement en base a échoué (voir la console).");
		}
	}

	/** Visites d'un visiteur pour une date saisie en jj/mm/aaaa. */
	public static ArrayList<Visite> visitesDuJour(String matricule, String dateSaisie) throws Exception {
		if (matricule == null || matricule.isEmpty()) {
			throw new Exception("Le visiteur est obligatoire.");
		}
		return VisiteDao.retournerVisites(matricule, convertirDate(dateSaisie));
	}

	private static int lireQuantite(String depot, String saisie, int numero) throws Exception {
		if (depot == null) {
			return 0;
		}
		try {
			int q = Integer.parseInt(saisie.trim());
			if (q > 0) {
				return q;
			}
		} catch (NumberFormatException | NullPointerException e) {
			// traité ci-dessous
		}
		throw new Exception("La quantité du médicament " + numero + " doit être un entier supérieur à 0.");
	}

	private static void verifierStock(String matricule, String depot, int quantite) throws Exception {
		if (depot == null) {
			return;
		}
		int dispo = StockerDao.rechercherQuantite(matricule, depot);
		if (dispo < quantite) {
			throw new Exception("Stock insuffisant pour " + depot + " (disponible : " + Math.max(dispo, 0) + ").");
		}
	}
	
	/** Médecins à revoir (aucune visite depuis plus de 8 mois). */
	public static ArrayList<String[]> medecinsARevoir() {
		return VisiteDao.retournerMedecinsARevoir();
	}
}