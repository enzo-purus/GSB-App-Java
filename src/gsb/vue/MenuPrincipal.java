package gsb.vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class MenuPrincipal extends JFrame implements ActionListener {

	/**
	 * Commentaire pour <code>serialVersionUID</code>
	 */
	private static final long serialVersionUID = 2591453837113855452L;

	protected JInternalFrame myJInternalFrame;
	protected JDesktopPane desktopPane;
	protected JMenuBar mbar;
	protected JMenu mMedecins;
	protected JMenu mMedicaments;

	JMenu mVisiteur;

	/**
	 * 
	 */
	public MenuPrincipal() {

		myJInternalFrame = new JInternalFrame(); // pour affichage d'une seule
													// JInternalFrame a la fois
		desktopPane = new JDesktopPane();
		desktopPane.setBackground(Color.white);
		JPanel contentPane = (JPanel) this.getContentPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);

		setTitle("GSB");
		setSize(500, 400);

		// Ajout d'une barre de menus a la fenetre
		mbar = new JMenuBar();
		mMedecins = new JMenu("Medecins");
		JMenuItem mC1 = new JMenuItem("Consultation Medecin");
		mC1.addActionListener(this); // installation d'un ecouteur d'action
		mMedecins.add(mC1);
		JMenuItem mC2 = new JMenuItem("Liste Medecins");
		mC2.addActionListener(this);
		mMedecins.add(mC2);

		mMedicaments = new JMenu("Medicaments");		
		JMenuItem mE1 = new JMenuItem("Consultation Medicament");
		mE1.addActionListener(this);
		mMedicaments.add(mE1);
		
		JMenuItem mE2 = new JMenuItem("Ajout Medicaments"); // ou "Ajout d'un médicament"
		mE2.addActionListener(this);
		mMedicaments.add(mE2);
		
		JMenuItem mE3 = new JMenuItem("Medicament par famille");
		mE3.addActionListener(this); // <-- Vérifie bien que l'écouteur est ajouté ici aussi !
		mMedicaments.add(mE3);
		

		mVisiteur = new JMenu("Visiteur");
		JMenuItem mA1 = new JMenuItem("Liste Visiteurs");
		mA1.addActionListener(this);          // ✅ bon écouteur
		mVisiteur.add(mA1);
		//JMenuItem mA2 = new JMenuItem("Fiche Visiteurs");
		//mA2.addActionListener(this);
		//mVisiteur.add(mA2);
		JMenuItem mA3 = new JMenuItem("Ajout Visiteur");
		mA3.addActionListener(this);
		mVisiteur.add(mA3);
		
		JMenuItem mA4 = new JMenuItem("Stock Visiteur");
		mA4.addActionListener(this);
		mVisiteur.add(mA4);

		JMenuItem mA5 = new JMenuItem("Ajout Echantillons");
		mA5.addActionListener(this);
		mVisiteur.add(mA5);

		mbar.add(mMedecins);
		mbar.add(mMedicaments);
		mbar.add(mVisiteur);
		setJMenuBar(mbar);
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
	    if (evt.getSource() instanceof JMenuItem) {
	        String choixOption = evt.getActionCommand();

	        if (choixOption.equals("Consultation Medecin")) {
	            ouvrirFenetre(new JIFMedecinCons());

	        } else if (choixOption.equals("Liste Medecins")) {
	            ouvrirFenetre(new JIFMedecinListeDic(this));

	        } else if (choixOption.equals("Consultation Medicament")) {
	            ouvrirFenetre(new JIFMedicamentListe(this));

	        } else if (choixOption.equals("Ajout Medicaments")) {
	            ouvrirFenetre(new JIFMedicamentAjout());

	        } else if (choixOption.equals("Medicament par famille")) {
	            ouvrirFenetre(new JIFMedicamentParFamille(this));

	        } else if (choixOption.equals("Liste Visiteurs")) {
	            ouvrirFenetre(new JIFVisiteurListe(this));

	        } //else if (choixOption.equals("Fiche Visiteurs")) {
	          //  ouvrirFenetre(new JIFVisiteurFiche(this));

	        //} 
	        else if (choixOption.equals("Ajout Visiteur")) {
	            ouvrirFenetre(new JIFVisiteurAjout());

	        } else if (choixOption.equals("Stock Visiteur")) {
	            ouvrirFenetre(new JIFStockVisiteur());

	        } else if (choixOption.equals("Ajout Echantillons")) {
	            ouvrirFenetre(new JIFStockAjout());
	        }
	    }
	}

	public void ouvrirFenetre(JInternalFrame uneFenetre) {
		myJInternalFrame.dispose(); // si une fenetre etait deja affichee, elle
									// est liberee
		myJInternalFrame = uneFenetre;
		myJInternalFrame.setVisible(true);
		myJInternalFrame.setResizable(true);
		myJInternalFrame.setMaximizable(true);
		myJInternalFrame.setClosable(true);
		myJInternalFrame.setSize(480, 380);
		desktopPane.add(myJInternalFrame);
	}

}
