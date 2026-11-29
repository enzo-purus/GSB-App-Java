package gsb.vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.service.MedicamentService;

/**
 * Formulaire d'ajout d'un médicament. Le bouton AJOUTER reste grisé tant que
 * le dépôt légal et le nom commercial ne sont pas remplis. En cas d'erreur, un
 * message précis s'affiche et le curseur est replacé dans le champ concerné.
 */
public class JIFMedicamentAjout extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private JTextField jtDepotLegal = new JTextField();
	private JTextField jtNomCommercial = new JTextField();
	private JTextField jtComposition = new JTextField();
	private JTextField jtEffets = new JTextField();
	private JTextField jtContreIndication = new JTextField();
	private JTextField jtCodeFamille = new JTextField();
	private JTextField jtLibelleFamille = new JTextField();
	private JButton jbAjouter;

	/** Construit le formulaire (champs obligatoires marqués d'une étoile). */
	public JIFMedicamentAjout() {
		super("Ajout d'un médicament", true, true, true, true);

		JPanel pChamps = new JPanel(new GridLayout(0, 2, 5, 8));
		pChamps.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		pChamps.add(new JLabel("Dépôt légal *"));
		pChamps.add(jtDepotLegal);
		pChamps.add(new JLabel("Nom commercial *"));
		pChamps.add(jtNomCommercial);
		pChamps.add(new JLabel("Composition"));
		pChamps.add(jtComposition);
		pChamps.add(new JLabel("Effets"));
		pChamps.add(jtEffets);
		pChamps.add(new JLabel("Contre indications"));
		pChamps.add(jtContreIndication);
		pChamps.add(new JLabel("Code Famille"));
		pChamps.add(jtCodeFamille);
		pChamps.add(new JLabel("Libellé famille"));
		pChamps.add(jtLibelleFamille);

		jbAjouter = new JButton("AJOUTER");
		jbAjouter.setEnabled(false);
		jbAjouter.addActionListener(e -> ajouter());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbAjouter);

		Runnable maj = () -> jbAjouter.setEnabled(
				!jtDepotLegal.getText().trim().isEmpty() && !jtNomCommercial.getText().trim().isEmpty());
		JIFVisiteur.surveillerSaisie(jtDepotLegal, maj);
		JIFVisiteur.surveillerSaisie(jtNomCommercial, maj);

		getContentPane().add(pChamps, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
	}

	/** Contrôle et enregistre le médicament, puis informe l'utilisateur. */
	private void ajouter() {
		try {
			MedicamentService.ajouterMedicament(jtDepotLegal.getText().trim(), jtNomCommercial.getText().trim(),
					jtComposition.getText().trim(), jtEffets.getText().trim(),
					jtContreIndication.getText().trim(), jtCodeFamille.getText().trim(),
					jtLibelleFamille.getText().trim());
			JOptionPane.showMessageDialog(this, "Médicament ajouté avec succès.", "Ajout réussi",
					JOptionPane.INFORMATION_MESSAGE);
			viderChamps();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
			JTextField cible = champEnErreur(ex.getMessage());
			cible.requestFocusInWindow();
			cible.selectAll();
		}
	}

	/**
	 * Détermine le champ à remettre au premier plan d'après le message d'erreur.
	 *
	 * @param message message de l'exception du service
	 * @return le champ concerné (le dépôt légal par défaut)
	 */
	private JTextField champEnErreur(String message) {
		if (message.contains("nom commercial")) {
			return jtNomCommercial;
		} else if (message.contains("composition")) {
			return jtComposition;
		} else if (message.contains("effets")) {
			return jtEffets;
		} else if (message.contains("contre-indications")) {
			return jtContreIndication;
		} else if (message.contains("code famille")) {
			return jtCodeFamille;
		} else if (message.contains("libellé famille")) {
			return jtLibelleFamille;
		}
		return jtDepotLegal;
	}

	/** Vide tous les champs et replace le curseur sur le dépôt légal. */
	private void viderChamps() {
		jtDepotLegal.setText("");
		jtNomCommercial.setText("");
		jtComposition.setText("");
		jtEffets.setText("");
		jtContreIndication.setText("");
		jtCodeFamille.setText("");
		jtLibelleFamille.setText("");
		jtDepotLegal.requestFocusInWindow();
	}
}