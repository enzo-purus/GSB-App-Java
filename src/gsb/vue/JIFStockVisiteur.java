package gsb.vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import gsb.modele.Stocker;
import gsb.modele.Visiteur;
import gsb.modele.dao.StockerDao;
import gsb.modele.dao.VisiteurDao;

/**
 * Stock d'échantillons de médicaments pour un visiteur.
 */
/** Construit la fenêtre : liste des visiteurs et tableau du stock (affiché au choix du visiteur). */
/** Construit le formulaire : le bouton reste grisé tant que la quantité est vide. */
public class JIFStockVisiteur extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> cbVisiteur;
	private DefaultTableModel modele;

	public JIFStockVisiteur() {
		super("Stock échantillon pour un visiteur", true, true, true, true);

		cbVisiteur = new JComboBox<String>();
		for (Visiteur v : VisiteurDao.retournerCollectionDesVisiteur()) {
			cbVisiteur.addItem(v.getMatricule());
		}
		cbVisiteur.setSelectedIndex(-1); // rien de sélectionné au départ
		cbVisiteur.addActionListener(e -> chargerStock());

		JPanel pHaut = new JPanel(new FlowLayout(FlowLayout.LEFT));
		pHaut.add(new JLabel("Code visiteur"));
		pHaut.add(cbVisiteur);

		modele = new DefaultTableModel(new String[] { "Code", "Nom", "Stock" }, 0);
		JTable table = new JTable(modele);
		table.setEnabled(false); // lecture seule

		getContentPane().add(pHaut, BorderLayout.NORTH);
		getContentPane().add(new JScrollPane(table), BorderLayout.CENTER);
	}

	private void chargerStock() {
		modele.setRowCount(0); // vide le tableau
		String matricule = (String) cbVisiteur.getSelectedItem();
		if (matricule == null) {
			return;
		}
		for (Stocker s : StockerDao.retournerStock(matricule)) {
			modele.addRow(new Object[] { s.getDepotLegal(), s.getNomMedicament(), s.getQuantite() });
		}
	}
}