package gsb.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

/**
 * Règles métier liées aux visiteurs : recherche, liste et ajout avec contrôle
 * des saisies. Cette classe fait le lien entre les fenêtres
 * ({@code gsb.vue}) et {@link VisiteurDao}.
 */
public class VisiteurService {

	/**
	 * Recherche un visiteur par son matricule.
	 *
	 * @param unCodeVisiteur matricule recherché
	 * @return le visiteur, ou {@code null} si le matricule est {@code null} ou
	 *         inconnu
	 */
	public static Visiteur rechercherVisiteur(String unCodeVisiteur) {
		Visiteur unVisiteur = null;
		try {
			if (unCodeVisiteur == null) {
				throw new Exception("Donnee obligatoire : code");
			}
			unVisiteur = VisiteurDao.rechercher(unCodeVisiteur);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return unVisiteur;
	}

	/**
	 * Retourne tous les visiteurs.
	 *
	 * @return une table associant chaque matricule à son visiteur
	 */
	public static Map<String, Visiteur> rechercherTousLesVisiteurs() {
		return VisiteurDao.retournerDictionnaireDesVisiteur();
	}

	/**
	 * Contrôle les règles métier puis enregistre le visiteur.
	 * <p>
	 * Règles : matricule obligatoire et unique (4 caractères maximum), nom,
	 * prénom et login obligatoires (50 caractères maximum), mot de passe de 8 à
	 * 20 caractères, date d'entrée valide, prime positive ou vide, code unité
	 * obligatoire (4 caractères maximum).
	 *
	 * @param matricule matricule du nouveau visiteur
	 * @param nom       nom de famille
	 * @param prenom    prénom
	 * @param login     identifiant de connexion
	 * @param mdp       mot de passe (8 caractères minimum)
	 * @param telephone numéro de téléphone (20 caractères maximum, facultatif)
	 * @param adresse   adresse (50 caractères maximum, facultative)
	 * @param date      date d'entrée au format jj/mm/aaaa (saisie de l'utilisateur)
	 * @param prime     vide ou nombre positif (arrondi à l'entier)
	 * @param codeUnite code de l'unité
	 * @param nomUnite  nom de l'unité (facultatif)
	 * @throws Exception avec un message clair si une règle n'est pas respectée,
	 *                   si le matricule existe déjà ou si l'écriture en base
	 *                   échoue
	 */
	public static void ajouterVisiteur(String matricule, String nom, String prenom, String login, String mdp,
			String telephone, String adresse, String date, String prime, String codeUnite, String nomUnite)
			throws Exception {

		if (matricule == null || matricule.trim().isEmpty()) {
			throw new Exception("Le matricule est obligatoire.");
		}
		if (matricule.length() > 4) {
			throw new Exception("Le matricule ne doit pas dépasser 4 caractères.");
		}
		if (nom == null || nom.trim().isEmpty() || nom.length() > 50) {
			throw new Exception("Le nom est obligatoire (50 caractères maximum).");
		}
		if (prenom == null || prenom.trim().isEmpty() || prenom.length() > 50) {
			throw new Exception("Le prénom est obligatoire (50 caractères maximum).");
		}
		if (login == null || login.trim().isEmpty() || login.length() > 50) {
			throw new Exception("Le login est obligatoire (50 caractères maximum).");
		}
		if (mdp == null || mdp.length() < 8) {
			throw new Exception("Le mot de passe doit contenir au moins 8 caractères.");
		}
		if (mdp.length() > 20) {
			throw new Exception("Le mot de passe ne doit pas dépasser 20 caractères.");
		}
		if (telephone != null && telephone.length() > 20) {
			throw new Exception("Le téléphone ne doit pas dépasser 20 caractères.");
		}
		if (adresse != null && adresse.length() > 50) {
			throw new Exception("L'adresse ne doit pas dépasser 50 caractères.");
		}
		if (codeUnite == null || codeUnite.trim().isEmpty() || codeUnite.length() > 4) {
			throw new Exception("Le code unité est obligatoire (4 caractères maximum).");
		}
		if (nomUnite != null && nomUnite.length() > 50) {
			throw new Exception("Le nom de l'unité ne doit pas dépasser 50 caractères.");
		}

		// Date jj/mm/aaaa -> aaaa-mm-jj (format attendu par MySQL)
		String dateSql;
		try {
			SimpleDateFormat saisie = new SimpleDateFormat("dd/MM/yyyy");
			saisie.setLenient(false);
			Date d = saisie.parse(date);
			dateSql = new SimpleDateFormat("yyyy-MM-dd").format(d);
		} catch (ParseException | NullPointerException e) {
			throw new Exception("La date d'entrée doit être au format jj/mm/aaaa.");
		}

		// Prime : facultative, la colonne est un entier -> on arrondit
		String primeSql = "";
		if (prime != null && !prime.trim().isEmpty()) {
			try {
				double p = Double.parseDouble(prime.trim().replace(',', '.'));
				if (p < 0) {
					throw new NumberFormatException();
				}
				primeSql = String.valueOf(Math.round(p));
			} catch (NumberFormatException e) {
				throw new Exception("La prime doit être un nombre positif.");
			}
		}

		if (VisiteurDao.rechercher(matricule) != null) {
			throw new Exception("Le matricule " + matricule + " existe déjà.");
		}

		Visiteur nouveau = new Visiteur(matricule, nom, prenom, login, mdp, adresse, null, telephone, dateSql,
				primeSql, codeUnite, nomUnite);
		if (VisiteurDao.creer(nouveau) != 1) {
			throw new Exception("L'enregistrement en base a échoué (voir la console).");
		}
	}
}