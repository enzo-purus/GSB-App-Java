package gsb.vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.modele.Visiteur;
import gsb.modele.dao.StockerDao;
import gsb.modele.dao.VisiteurDao;
import gsb.service.StockerService;

/**
 * Ajout d'échantillons de médicaments au stock d'un visiteur.
 */
/** Construit la fenêtre : liste des visiteurs et tableau du stock (affiché au choix du visiteur). */
/** Construit le formulaire : la référence suivante est proposée, le bouton reste grisé tant que la référence ou la date est vide. */
public class JIFStockAjout extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> cbVisiteur;
	private JComboBox<String> cbMedicament;
	private JTextField jtQuantite;
	private JButton jbAjouter;

	public JIFStockAjout() {
		super("Ajout échantillons pour un visiteur", true, true, true, true);

		cbVisiteur = new JComboBox<String>();
		for (Visiteur v : VisiteurDao.retournerCollectionDesVisiteur()) {
			cbVisiteur.addItem(v.getMatricule());
		}
		cbMedicament = new JComboBox<String>();
		for (String m : StockerDao.retournerMedicaments()) {
			cbMedicament.addItem(m);
		}
		jtQuantite = new JTextField();

		JPanel pChamps = new JPanel(new GridLayout(0, 2, 5, 10));
		pChamps.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
		pChamps.add(new JLabel("Code visiteur"));
		pChamps.add(cbVisiteur);
		pChamps.add(new JLabel("Dépôt légal"));
		pChamps.add(cbMedicament);
		pChamps.add(new JLabel("Quantité"));
		pChamps.add(jtQuantite);

		jbAjouter = new JButton("Ajouter quantité");
		jbAjouter.setEnabled(false);
		jbAjouter.addActionListener(e -> ajouter());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbAjouter);

		// Bouton actif seulement si une quantité est saisie
		JIFVisiteur.surveillerSaisie(jtQuantite,
				() -> jbAjouter.setEnabled(!jtQuantite.getText().trim().isEmpty()));

		getContentPane().add(pChamps, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
	}

	private void ajouter() {
		String matricule = (String) cbVisiteur.getSelectedItem();
		String choixMedicament = (String) cbMedicament.getSelectedItem();
		// "depotLegal - nom" : on ne garde que ce qui est avant " - "
		String depotLegal = choixMedicament == null ? null : choixMedicament.split(" - ")[0];

		try {
			StockerService.ajouterEchantillons(matricule, depotLegal, jtQuantite.getText());
			JOptionPane.showMessageDialog(this, "Stock mis à jour.", "Ajout réussi",
					JOptionPane.INFORMATION_MESSAGE);
			jtQuantite.setText("");
			jtQuantite.requestFocusInWindow();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de saisie",
					JOptionPane.ERROR_MESSAGE);
			jtQuantite.requestFocusInWindow();
			jtQuantite.selectAll();
		}
	}
}