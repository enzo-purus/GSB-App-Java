package gsb.vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import gsb.service.VisiteService;

/**
 * Liste des médecins à revoir (pas visités depuis plus de 8 mois), avec la
 * possibilité de créer une visite pour le médecin sélectionné.
 */
public class JIFMedecinARevoir extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private MenuPrincipal fenetreContainer;
	private JTable table;
	private JButton jbCreer;

	/**
	 * Construit la fenêtre : charge les médecins à revoir.
	 *
	 * @param menu le menu principal, utilisé pour ouvrir la création de visite
	 */
	public JIFMedecinARevoir(MenuPrincipal menu) {
		super("Médecins à revoir", true, true, true, true);
		fenetreContainer = menu;

		DefaultTableModel modele = new DefaultTableModel(
				new String[] { "Code", "Nom", "Prénom", "Dernière visite" }, 0);
		for (String[] ligne : VisiteService.medecinsARevoir()) {
			modele.addRow(ligne);
		}
		table = new JTable(modele);
		table.setDefaultEditor(Object.class, null); // lecture seule
		table.getSelectionModel().addListSelectionListener(e -> jbCreer.setEnabled(table.getSelectedRow() >= 0));
		// Double-clic : ouvre directement la création de visite
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					creerVisite();
				}
			}
		});

		jbCreer = new JButton("Créer une visite");
		jbCreer.setEnabled(false);
		jbCreer.addActionListener(e -> creerVisite());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbCreer);

		getContentPane().add(new JScrollPane(table), BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
	}

	/** Ouvre la création d'une visite pour le médecin sélectionné. */
	private void creerVisite() {
		int ligne = table.getSelectedRow();
		if (ligne >= 0) {
			String codeMedecin = (String) table.getValueAt(ligne, 0);
			fenetreContainer.ouvrirFenetre(new JIFVisiteAjout(codeMedecin));
		}
	}
}