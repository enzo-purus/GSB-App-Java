package gsb.vue;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;

import gsb.service.VisiteurService;

/**
 * Formulaire d'ajout d'un visiteur.
 * <p>
 * Ergonomie mise en place (voir "Contraintes" du cahier des charges) :
 * <ul>
 * <li>le bouton "Ajouter" reste grisé tant que les champs obligatoires ne sont
 * pas remplis,</li>
 * <li>le mot de passe est masqué (JPasswordField) et doit faire au moins 8
 * caractères,</li>
 * <li>en cas d'erreur, un message précis s'affiche et le curseur est replacé
 * dans le champ fautif,</li>
 * <li>après un ajout réussi, le formulaire est vidé, prêt pour une nouvelle
 * saisie.</li>
 * </ul>
 * Deux niveaux de contrôle : la vue vérifie le FORMAT (pour replacer le curseur
 * au bon endroit), le service vérifie les RÈGLES MÉTIER (matricule déjà
 * existant, etc.).
 */
public class JIFVisiteurAjout extends JIFVisiteur {

	private static final long serialVersionUID = 1L;

	/** Longueur minimale du mot de passe demandée dans le cahier des charges. */
	private static final int LONGUEUR_MIN_MDP = 8;

	// Champs propres à l'ajout (absents de la fiche de consultation)
	private JTextField jtLogin;
	private JPasswordField jpMdp; // champ masqué : affiche des •••• au lieu du texte

	private JButton jbAjouter;

	/**
	 * Construit le formulaire d'ajout (aucun paramètre : il ne dépend d'aucune
	 * donnée existante).
	 */
	public JIFVisiteurAjout() {
		super("Ajout d'un Visiteur");

		jtLogin = new JTextField();
		jpMdp = new JPasswordField();
		jpMdp.setToolTipText("8 caractères minimum"); // bulle d'aide au survol

		// Ordre d'affichage = ordre de la maquette. Le * indique un champ obligatoire.
		ajouterLigne("Matricule *", jtMatricule);
		ajouterLigne("Nom *", jtNom);
		ajouterLigne("Prénom *", jtPrenom);
		ajouterLigne("Login *", jtLogin);
		ajouterLigne("Mot de passe *", jpMdp);
		ajouterLigne("Téléphone", jtTelephone);
		ajouterLigne("Adresse", jtAdresse);
		ajouterLigne("Date entrée * (jj/mm/aaaa)", jtDateEntree);
		ajouterLigne("Prime", jtPrime);
		ajouterLigne("Code Unité *", jtCodeUnite);
		ajouterLigne("Nom Unité", jtNomUnite);

		// Bouton Ajouter : grisé au départ
		jbAjouter = new JButton("Ajouter");
		jbAjouter.setEnabled(false);
		jbAjouter.addActionListener(e -> ajouter());
		pBas.add(jbAjouter);

		// À chaque frappe dans un champ obligatoire, on recalcule si le bouton
		// doit être actif ou non.
		for (JTextComponent c : champsObligatoires()) {
			JIFVisiteur.surveillerSaisie(c, this::majEtatBouton);
		}
	}

	/**
	 * @return la liste des champs qui doivent être remplis pour pouvoir ajouter
	 */
	private JTextComponent[] champsObligatoires() {
		return new JTextComponent[] { jtMatricule, jtNom, jtPrenom, jtLogin, jpMdp, jtDateEntree, jtCodeUnite };
	}

	/**
	 * Active le bouton Ajouter seulement si TOUS les champs obligatoires sont
	 * remplis.
	 */
	private void majEtatBouton() {
		boolean toutRempli = true;
		for (JTextComponent c : champsObligatoires()) {
			if (c.getText().trim().isEmpty()) {
				toutRempli = false;
			}
		}
		jbAjouter.setEnabled(toutRempli);
	}

	/**
	 * Déclenchée par le clic sur "Ajouter" : contrôle les saisies, appelle le
	 * service, puis informe l'utilisateur du résultat.
	 */
	private void ajouter() {
		// getPassword() renvoie un tableau de caractères : on le convertit en String
		String mdp = new String(jpMdp.getPassword());
		String date = jtDateEntree.getText().trim();
		String prime = jtPrime.getText().trim();

		// ----- 1) Contrôles de format côté interface -----
		// À la 1re erreur trouvée : message + curseur dans le champ + on s'arrête (return)
		if (mdp.length() < LONGUEUR_MIN_MDP) {
			afficherErreur("Le mot de passe doit contenir au moins " + LONGUEUR_MIN_MDP + " caractères.", jpMdp);
			return;
		}
		if (!dateValide(date)) {
			afficherErreur("La date d'entrée doit être au format jj/mm/aaaa (exemple : 25/11/2026).", jtDateEntree);
			return;
		}
		// La prime est facultative : on ne la contrôle que si elle est renseignée
		if (!prime.isEmpty() && !primeValide(prime)) {
			afficherErreur("La prime doit être un nombre positif (exemple : 250 ou 250.50).", jtPrime);
			return;
		}

		// ----- 2) Appel du service (règles métier + écriture en base) -----
		try {
			// ADAPTER : adapte cet appel à la signature de TON service.
			// On lui passe les valeurs brutes (String) : c'est lui qui convertit
			// (date, prime...), vérifie les règles et construit l'objet Visiteur.
			VisiteurService.ajouterVisiteur(jtMatricule.getText().trim(), jtNom.getText().trim(),
					jtPrenom.getText().trim(), jtLogin.getText().trim(), mdp, jtTelephone.getText().trim(),
					jtAdresse.getText().trim(), date, prime, jtCodeUnite.getText().trim(),
					jtNomUnite.getText().trim());

			// ----- 3) Succès : on prévient l'utilisateur et on prépare une nouvelle saisie -----
			JOptionPane.showMessageDialog(this, "Le visiteur " + jtMatricule.getText().trim() + " a été ajouté.",
					"Ajout réussi", JOptionPane.INFORMATION_MESSAGE);
			viderChamps(); // champs communs (hérité de JIFVisiteur)
			jtLogin.setText(""); // champs propres à cette fenêtre
			jpMdp.setText("");
			jtMatricule.requestFocusInWindow();

		} catch (Exception ex) {
			// Le service lève une exception avec un message clair (ex : "matricule
			// déjà utilisé"). On l'affiche tel quel, curseur sur le matricule.
			afficherErreur(ex.getMessage(), jtMatricule);
		}
	}

	/**
	 * Affiche une erreur dans une boîte de dialogue puis replace le curseur
	 * dans le champ concerné, avec son contenu sélectionné pour corriger vite.
	 *
	 * @param message
	 *            le texte de l'erreur
	 * @param champ
	 *            le champ à remettre au premier plan
	 */
	private void afficherErreur(String message, JComponent champ) {
		JOptionPane.showMessageDialog(this, message, "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
		champ.requestFocusInWindow();
		if (champ instanceof JTextComponent) {
			((JTextComponent) champ).selectAll();
		}
	}

	/**
	 * Vérifie qu'une chaîne est une vraie date au format jj/mm/aaaa.
	 *
	 * @param texte
	 *            la saisie de l'utilisateur
	 * @return true si la date est valide
	 */
	private boolean dateValide(String texte) {
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		format.setLenient(false); // refuse le 31/02/2026 au lieu de le "corriger" en mars
		try {
			format.parse(texte);
			return true;
		} catch (ParseException e) {
			return false;
		}
	}

	/**
	 * Vérifie qu'une chaîne est un nombre positif (la virgule est acceptée).
	 *
	 * @param texte
	 *            la saisie de l'utilisateur
	 * @return true si c'est un nombre >= 0
	 */
	private boolean primeValide(String texte) {
		try {
			return Double.parseDouble(texte.replace(',', '.')) >= 0;
		} catch (NumberFormatException e) {
			return false;
		}
	}
}