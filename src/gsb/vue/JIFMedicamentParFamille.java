package gsb.vue;

/**
 * Liste des médicaments, filtrable par famille grâce à une liste déroulante
 * (le tableau se met à jour dès qu'on choisit une famille).
 */
/**
 * @param uneFenetreContainer le menu principal
 */
import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class JIFMedicamentParFamille extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private ArrayList<Medicament> lesMedicaments;

	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pNord;
	protected JPanel pSud;
	protected JLabel JLfamille;
	protected JComboBox<String> JCBfamille;
	protected JButton JBfermer;
	protected MenuPrincipal fenetreContainer;
	protected JTable table;

	public JIFMedicamentParFamille(MenuPrincipal uneFenetreContainer) {
		fenetreContainer = uneFenetreContainer;
		
		p = new JPanel(new BorderLayout(10, 10)); 

		// Récupération de tous les médicaments
		lesMedicaments = MedicamentDao.retournerCollectionDesMedicament();
		if (lesMedicaments == null) {
			lesMedicaments = new ArrayList<Medicament>();
		}

		// 1. Panneau du HAUT : Liste déroulante des familles dynamique
		pNord = new JPanel();
		JLfamille = new JLabel("Famille");
		
		// Extraction des familles uniques pour alimenter la liste déroulante
		Vector<String> vectorFamilles = new Vector<String>();
		vectorFamilles.add("Toutes les familles");
		for (Medicament m : lesMedicaments) {
			if (m.getCodeFamille() != null && !vectorFamilles.contains(m.getCodeFamille())) {
				vectorFamilles.add(m.getCodeFamille());
			}
		}
		
		JCBfamille = new JComboBox<String>(vectorFamilles);
		JCBfamille.addActionListener(this); // Écouteur pour filtrer au choix
		
		pNord.add(JLfamille);
		pNord.add(JCBfamille);
		p.add(pNord, BorderLayout.NORTH);

		// 2. Configuration initiale du tableau (tous les médicaments par défaut)
		updateTableData(lesMedicaments);

		// 3. Panneau du BAS (Bouton FERMER)
		pSud = new JPanel();
		JBfermer = new JButton("FERMER");
		JBfermer.addActionListener(this);
		pSud.add(JBfermer);
		p.add(pSud, BorderLayout.SOUTH);

		// 4. Mise en forme de la fenêtre
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	// Méthode pour mettre à jour le tableau selon la liste de médicaments passée
	private void updateTableData(ArrayList<Medicament> liste) {
		int nbLignes = liste.size();
		String[][] data = new String[nbLignes][5];
		int i = 0;
		for (Medicament unMedicament : liste) {
			data[i][0] = unMedicament.getDepotLegal();
			data[i][1] = unMedicament.getNomCommercial();
			data[i][2] = unMedicament.getComposition();
			data[i][3] = unMedicament.getEffets();
			data[i][4] = unMedicament.getContreIndication();
			i++;
		}
		
		String[] columnNames = {"Depot Légal", "Nom commercial", "Composition", "Effets", "Contre indications"};
		
		if (table == null) {
			table = new JTable(data, columnNames);
			scrollPane = new JScrollPane(table);
			scrollPane.setPreferredSize(new Dimension(600, 200));
			p.add(scrollPane, BorderLayout.CENTER);
		} else {
			table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
		}
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		Object source = arg0.getSource();
		
   		if (source == JBfermer) {
   			this.dispose(); 
   		} else if (source == JCBfamille) {
   			// Filtrer le tableau lorsque l'utilisateur sélectionne une famille dans la liste
   			String familleChoisie = (String) JCBfamille.getSelectedItem();
   			ArrayList<Medicament> listeFiltree = new ArrayList<Medicament>();
   			
   			if (familleChoisie.equals("Toutes les familles")) {
   				listeFiltree = lesMedicaments;
   			} else {
   				for (Medicament m : lesMedicaments) {
   					if (familleChoisie.equals(m.getCodeFamille())) {
   						listeFiltree.add(m);
   					}
   				}
   			}
   			updateTableData(listeFiltree);
   		}
	}
}