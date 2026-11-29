package gsb.vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import gsb.modele.Visite;
import gsb.modele.dao.VisiteDao;
import gsb.service.VisiteService;

/**
 * Liste des visites d'un visiteur pour une date.
 */
/** Construit la fenêtre : liste des visiteurs et tableau du stock (affiché au choix du visiteur). */
/** Construit la fenêtre de connexion (modale) : le bouton est grisé tant que le login ou le mot de passe est vide. */
public class JIFVisiteListe extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private MenuPrincipal fenetreContainer;
	private JComboBox<String> cbVisiteur;
	private JTextField jtDate;
	private JButton jbAfficher;
	private JButton jbDetail;
	private DefaultTableModel modele;
	private JTable table;

	public JIFVisiteListe(MenuPrincipal menu) {
		super("Liste des visites", true, true, true, true);
		fenetreContainer = menu;

		cbVisiteur = new JComboBox<String>();
		for (String m : VisiteDao.retournerMatricules()) {
			cbVisiteur.addItem(m);
		}
		jtDate = new JTextField(10);
		jbAfficher = new JButton("Afficher");
		jbAfficher.setEnabled(false);
		jbAfficher.addActionListener(e -> afficher());
		JIFVisiteur.surveillerSaisie(jtDate, () -> jbAfficher.setEnabled(!jtDate.getText().trim().isEmpty()));

		JPanel pHaut = new JPanel(new FlowLayout(FlowLayout.LEFT));
		pHaut.add(new JLabel("Code visiteur"));
		pHaut.add(cbVisiteur);
		pHaut.add(new JLabel("Date (jj/mm/aaaa)"));
		pHaut.add(jtDate);
		pHaut.add(jbAfficher);

		modele = new DefaultTableModel(new String[] { "Référence", "Code médecin", "Commentaire" }, 0);
		table = new JTable(modele);
		table.setDefaultEditor(Object.class, null); // lecture seule
		table.getSelectionModel().addListSelectionListener(e -> jbDetail.setEnabled(table.getSelectedRow() >= 0));

		jbDetail = new JButton("Visite détaillée");
		jbDetail.setEnabled(false);
		jbDetail.addActionListener(e -> ouvrirDetail());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbDetail);

		getContentPane().add(pHaut, BorderLayout.NORTH);
		getContentPane().add(new JScrollPane(table), BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
	}

	private void afficher() {
		modele.setRowCount(0);
		try {
			for (Visite v : VisiteService.visitesDuJour((String) cbVisiteur.getSelectedItem(), jtDate.getText())) {
				modele.addRow(new Object[] { v.getReference(), v.getCodeMed(),
						v.getCommentaire() == null ? "" : v.getCommentaire() });
			}
			if (modele.getRowCount() == 0) {
				JOptionPane.showMessageDialog(this, "Aucune visite pour ce visiteur à cette date.", "Information",
						JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
			jtDate.requestFocusInWindow();
			jtDate.selectAll();
		}
	}

	private void ouvrirDetail() {
		int ligne = table.getSelectedRow();
		if (ligne >= 0) {
			fenetreContainer.ouvrirFenetre(new JIFVisiteRecap((String) modele.getValueAt(ligne, 0)));
		}
	}
}