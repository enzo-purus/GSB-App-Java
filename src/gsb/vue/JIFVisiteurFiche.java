package gsb.vue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import gsb.modele.Visiteur;

/**
 * Fiche de consultation d'un visiteur (lecture seule).
 */
public class JIFVisiteurFiche extends JIFVisiteur implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JButton jbFermer;

	/**
	 * @param unVisiteur le visiteur à afficher
	 */
	public JIFVisiteurFiche(Visiteur unVisiteur) {
		super("Fiche Visiteur");

		// Ordre d'affichage = ordre de la maquette
		ajouterLigne("Matricule", jtMatricule);
		ajouterLigne("Nom", jtNom);
		ajouterLigne("Prénom", jtPrenom);
		ajouterLigne("Téléphone", jtTelephone);
		ajouterLigne("Adresse", jtAdresse);
		ajouterLigne("Date entrée", jtDateEntree);
		ajouterLigne("Prime", jtPrime);
		ajouterLigne("Code Unité", jtCodeUnite);
		ajouterLigne("Nom Unité", jtNomUnite);

		remplirChamps(unVisiteur);
		setChampsEditables(false);

		jbFermer = new JButton("FERMER");
		jbFermer.addActionListener(this);
		pBas.add(jbFermer);
	}

	/**
	 * Ferme la fiche quand on clique sur le bouton FERMER.
	 *
	 * @param e l'événement du bouton cliqué
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == jbFermer) {
			dispose();
		}
	}
}