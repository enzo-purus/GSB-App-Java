package gsb.vue;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;


import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 * Liste de tous les visiteurs (matricule, nom, prénom) avec ouverture de la
 * fiche détaillée à partir du matricule saisi.
 */
public class JIFVisiteurListe extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private ArrayList<Visiteur> lesVisiteurs;
	private JTable table;


	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pSaisie;
	protected JTextField JTcodeVisiteur;
	protected JButton JBafficherFiche;
	protected MenuPrincipal fenetreContainer;

	/**
	 * Construit la fenêtre : charge les visiteurs et remplit le tableau.
	 *
	 * @param uneFenetreContainer le menu principal, utilisé pour ouvrir la fiche
	 */

	public JIFVisiteurListe(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des visiteurs dans la collection
		lesVisiteurs = VisiteurDao.retournerCollectionDesVisiteur();

		int nbLignes = lesVisiteurs.size();		
		

		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][3] ; // 3 colonnes pour correspondre à Matricule, Nom, Famille
		for(Visiteur unVisiteur: lesVisiteurs){
			data[i][0] = unVisiteur.getMatricule();
			data[i][1] = unVisiteur.getNom();
			data[i][2] = unVisiteur.getPrenom();
			i++;
		}
		String[] columnNames = {"Matricule", "Nom", "Prénom"};
		table = new JTable(data, columnNames);
		
		table.setDefaultEditor(Object.class, null); // lecture seule
		table.getSelectionModel().addListSelectionListener(e -> {
			int ligne = table.getSelectedRow();
			if (ligne >= 0) {
				JTcodeVisiteur.setText((String) table.getValueAt(ligne, 0));
			}
		});
		table.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				if (e.getClickCount() == 2) {
					JBafficherFiche.doClick();
				}
			}
		});
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTcodeVisiteur= new JTextField(20);
		JTcodeVisiteur.setMaximumSize(JTcodeVisiteur.getPreferredSize());
		JBafficherFiche = new JButton("Fiche Visiteurs détaillée");
		JBafficherFiche.addActionListener(this);
		pSaisie.add(JTcodeVisiteur);
		pSaisie.add(JBafficherFiche);
		p.add(pSaisie);
		
		// mise en forme de la fenetre
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * Ouvre la fiche du visiteur dont le matricule est saisi, s'il existe.
	 *
	 * @param arg0 l'événement du bouton cliqué
	 */
	@Override
	public void actionPerformed(ActionEvent arg0) {
		Object source = arg0.getSource();
		if (source == JBafficherFiche){
			Visiteur unVisiteur= VisiteurDao.rechercher(JTcodeVisiteur.getText());
   			if (unVisiteur!= null){
   	   			fenetreContainer.ouvrirFenetre(new JIFVisiteurFiche(unVisiteur));
   			}
   		}	
	}
}
