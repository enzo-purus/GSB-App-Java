package gsb.vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.JTextComponent;

import gsb.modele.Visiteur;

import java.awt.Color;

/**
 * Classe "mère" de toutes les fenêtres internes qui affichent un formulaire
 * Visiteur (fiche de consultation et formulaire d'ajout).
 * <p>
 * Elle ne fait que préparer ce qui est COMMUN aux deux fenêtres :
 * <ul>
 * <li>les champs de saisie (matricule, nom, prénom, ...),</li>
 * <li>deux panneaux : un pour les champs, un pour les boutons,</li>
 * <li>quelques méthodes utilitaires (remplir, vider, rendre non modifiable).</li>
 * </ul>
 * Les classes filles ({@link JIFVisiteurFiche} et {@link JIFVisiteurAjout})
 * choisissent ensuite quels champs elles affichent, dans quel ordre, et
 * quels boutons elles ajoutent. Cela évite de copier-coller le même code deux
 * fois (principe d'héritage / de réutilisation).
 */
public class JIFVisiteur extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	// "protected" : les classes filles ont besoin d'accéder à ces champs.
	protected JTextField jtMatricule;
	protected JTextField jtNom;
	protected JTextField jtPrenom;
	protected JTextField jtTelephone;
	protected JTextField jtAdresse;
	protected JTextField jtDateEntree;
	protected JTextField jtPrime;
	protected JTextField jtCodeUnite;
	protected JTextField jtNomUnite;

	/** Panneau central : une ligne par champ (libellé à gauche, champ à droite). */
	protected JPanel pChamps;

	/** Panneau du bas : contient le ou les boutons (FERMER, Ajouter...). */
	protected JPanel pBas;

	/**
	 * Construit la fenêtre vide : crée les champs et les deux panneaux. Les
	 * champs ne sont PAS encore ajoutés à l'écran : c'est le travail des
	 * classes filles, via {@link #ajouterLigne(String, JComponent)}.
	 *
	 * @param titre
	 *            titre affiché dans la barre de la fenêtre interne
	 */
	public JIFVisiteur(String titre) {
		// JInternalFrame(titre, redimensionnable, fermable, maximisable, iconifiable)
		super(titre, true, true, true, true);

		// Création des champs de saisie
		jtMatricule = new JTextField();
		jtNom = new JTextField();
		jtPrenom = new JTextField();
		jtTelephone = new JTextField();
		jtAdresse = new JTextField();
		jtDateEntree = new JTextField();
		jtPrime = new JTextField();
		jtCodeUnite = new JTextField();
		jtNomUnite = new JTextField();

		// GridLayout(0, 2, 5, 5) : 2 colonnes (libellé | champ), autant de
		// lignes que nécessaire, 5 pixels d'espace entre les cellules.
		pChamps = new JPanel(new GridLayout(0, 2, 5, 5));
		// Marge de 10 pixels autour du formulaire pour aérer l'affichage
		pChamps.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));

		// Le contentPane d'une JInternalFrame est en BorderLayout par défaut
		getContentPane().add(pChamps, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);

		// Taille par défaut (MenuPrincipal.ouvrirFenetre() la redéfinit ensuite)
		setSize(480, 380);
	}

	/**
	 * Ajoute une ligne "libellé + champ" dans le formulaire. L'ordre des
	 * appels détermine l'ordre d'affichage à l'écran.
	 *
	 * @param libelle
	 *            texte affiché à gauche
	 * @param champ
	 *            composant Swing affiché à droite (JTextField, JPasswordField...)
	 */
	protected void ajouterLigne(String libelle, JComponent champ) {
		pChamps.add(new JLabel(libelle));
		pChamps.add(champ);
	}

	/**
	 * Recopie les données d'un visiteur dans les champs de la fenêtre.
	 * <p>
	 * C'EST LA SEULE MÉTHODE de la vue qui dépend des getters de ta classe
	 * modèle {@code Visiteur} : si un nom de getter est différent chez toi,
	 * c'est ici qu'il faut le corriger.
	 *
	 * @param v
	 *            le visiteur à afficher
	 */
	protected void remplirChamps(Visiteur v) {
		jtMatricule.setText(v.getMatricule());
		jtNom.setText(v.getNom());
		jtPrenom.setText(v.getPrenom());
		jtTelephone.setText(v.getTelephone());
		jtAdresse.setText(v.getAdresse());
		// String.valueOf() accepte n'importe quel type (Date, LocalDate, float...)
		// ADAPTER : si getDateEntree() renvoie une java.util.Date, on peut
		// l'afficher en jj/mm/aaaa avec new SimpleDateFormat("dd/MM/yyyy").format(...)
		jtDateEntree.setText(String.valueOf(v.getDateEntree()));
		jtPrime.setText(String.valueOf(v.getPrime()));

		// Le visiteur appartient à une unité (comme le médecin à une localité)
		jtCodeUnite.setText(v.getCodeUnite());
		jtNomUnite.setText(v.getNomUnite());
		
		String date = v.getDateEntree();
		jtDateEntree.setText(date != null && date.length() >= 10 ? date.substring(0, 10) : "");
	}

	/**
	 * Vide tous les champs communs du formulaire.
	 */
	protected void viderChamps() {
		for (JTextComponent c : champsCommuns()) {
			c.setText("");
		}
	}

	/**
	 * Rend les champs communs modifiables ou non. Pour la fiche de
	 * consultation, on les met en lecture seule.
	 *
	 * @param editable
	 *            true = l'utilisateur peut taper dedans, false = lecture seule
	 */
	protected void setChampsEditables(boolean editable) {
		for (JTextComponent c : champsCommuns()) {
			c.setEditable(editable);
			c.setBackground(Color.WHITE);
			c.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		}
	}

	/**
	 * @return le tableau des 9 champs communs (pratique pour faire des boucles)
	 */
	private JTextComponent[] champsCommuns() {
		return new JTextComponent[] { jtMatricule, jtNom, jtPrenom, jtTelephone, jtAdresse, jtDateEntree, jtPrime,
				jtCodeUnite, jtNomUnite };
	}

	/**
	 * Exécute une action à chaque fois que le contenu d'un champ change (une
	 * lettre tapée, une lettre effacée, un copier-coller...). Sert à activer ou
	 * désactiver un bouton "en direct" selon ce qui est saisi.
	 * <p>
	 * Méthode statique sans "private" : {@link JIFVisiteurListe} peut aussi
	 * l'utiliser (même package gsb.vue).
	 *
	 * @param champ
	 *            le champ à surveiller
	 * @param action
	 *            le code à exécuter à chaque modification
	 */
	static void surveillerSaisie(JTextComponent champ, Runnable action) {
		// Le "Document" est l'objet qui contient le texte d'un champ Swing
		champ.getDocument().addDocumentListener(new DocumentListener() {
			@Override
			public void insertUpdate(DocumentEvent e) {
				action.run();
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				action.run();
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
				action.run();
			}
		});
	}
}