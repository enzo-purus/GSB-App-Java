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

import gsb.modele.dao.VisiteDao;
import gsb.service.VisiteService;

/**
 * Création (planification) d'une visite. Le commentaire n'est pas saisi :
 * la visite n'est pas encore effectuée.
 */
/** Construit la fenêtre : liste des visiteurs et tableau du stock (affiché au choix du visiteur). */
/** Construit la fenêtre : choisir une référence charge la visite. */
public class JIFVisiteAjout extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private JTextField jtReference;
	private JTextField jtDate;
	private JComboBox<String> cbVisiteur;
	private JComboBox<String> cbMedecin;
	private JButton jbAjouter;

	/** Formulaire vide. */
	public JIFVisiteAjout() {
		this(null);
	}

	/**
	 * @param codeMedecin médecin à présélectionner (null pour ne rien présélectionner)
	 */
	public JIFVisiteAjout(String codeMedecin) {
		super("Ajout d'une visite", true, true, true, true);

		jtReference = new JTextField(VisiteDao.prochaineReference()); // proposée, modifiable
		jtDate = new JTextField();
		cbVisiteur = new JComboBox<String>();
		for (String m : VisiteDao.retournerMatricules()) {
			cbVisiteur.addItem(m);
		}
		cbMedecin = new JComboBox<String>();
		for (String c : VisiteDao.retournerCodesMedecins()) {
			cbMedecin.addItem(c);
		}
		if (codeMedecin != null) {
			cbMedecin.setSelectedItem(codeMedecin);
		}

		JPanel pChamps = new JPanel(new GridLayout(0, 2, 5, 10));
		pChamps.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
		pChamps.add(new JLabel("Référence *"));
		pChamps.add(jtReference);
		pChamps.add(new JLabel("Date visite * (jj/mm/aaaa)"));
		pChamps.add(jtDate);
		pChamps.add(new JLabel("Matricule visiteur"));
		pChamps.add(cbVisiteur);
		pChamps.add(new JLabel("Code médecin"));
		pChamps.add(cbMedecin);

		jbAjouter = new JButton("Ajouter");
		jbAjouter.setEnabled(false);
		jbAjouter.addActionListener(e -> ajouter());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbAjouter);

		Runnable maj = () -> jbAjouter.setEnabled(
				!jtReference.getText().trim().isEmpty() && !jtDate.getText().trim().isEmpty());
		JIFVisiteur.surveillerSaisie(jtReference, maj);
		JIFVisiteur.surveillerSaisie(jtDate, maj);

		getContentPane().add(pChamps, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
	}

	private void ajouter() {
		try {
			VisiteService.creerVisite(jtReference.getText(), jtDate.getText(), (String) cbVisiteur.getSelectedItem(),
					(String) cbMedecin.getSelectedItem());
			JOptionPane.showMessageDialog(this, "La visite " + jtReference.getText().trim() + " a été créée.",
					"Ajout réussi", JOptionPane.INFORMATION_MESSAGE);
			jtReference.setText(VisiteDao.prochaineReference());
			jtDate.setText("");
			jtDate.requestFocusInWindow();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
			JTextField cible = ex.getMessage().contains("date") ? jtDate : jtReference;
			cible.requestFocusInWindow();
			cible.selectAll();
		}
	}
}