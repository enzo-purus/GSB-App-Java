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
 * Fenêtre principale de l'application GSB : barre de menus et bureau
 * contenant une seule fenêtre interne à la fois.
 */
public class MenuPrincipal extends JFrame implements ActionListener {

	private static final long serialVersionUID = 2591453837113855452L;

	protected JInternalFrame myJInternalFrame;
	protected JDesktopPane desktopPane;
	protected JMenuBar mbar;

	public MenuPrincipal() { 

		myJInternalFrame = new JInternalFrame(); // une seule JInternalFrame à la fois
		desktopPane = new JDesktopPane();
		desktopPane.setBackground(Color.white);
		JPanel contentPane = (JPanel) this.getContentPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);

		setTitle("GSB");
		setSize(500, 400);

		mbar = new JMenuBar();
		mbar.add(creerMenu("Medecins", "Consultation Medecin", "Liste Medecins", "Medecins a revoir"));
		mbar.add(creerMenu("Medicaments", "Consultation Medicament", "Ajout Medicaments", "Medicament par famille"));
		mbar.add(creerMenu("Visiteur", "Liste Visiteurs", "Ajout Visiteur", "Stock Visiteur", "Ajout Echantillons"));
		mbar.add(creerMenu("Visites", "Ajout Visite", "Mise a jour Visite", "Liste Visites", "Recapitulatif Visite"));
		setJMenuBar(mbar);

		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	/**
	 * Crée un menu et ses entrées ; chaque entrée écoute cette fenêtre.
	 *
	 * @param titre   titre du menu
	 * @param entrees libellés des entrées, dans l'ordre d'affichage
	 * @return le menu construit
	 */
	private JMenu creerMenu(String titre, String... entrees) {
		JMenu menu = new JMenu(titre);
		for (String libelle : entrees) {
			JMenuItem item = new JMenuItem(libelle);
			item.addActionListener(this);
			menu.add(item);
		}
		return menu;
	}

	/**
	 * Ouvre la fenêtre correspondant à l'entrée de menu choisie.
	 *
	 * @param evt l'événement de l'entrée de menu cliquée
	 */
	@Override
	public void actionPerformed(ActionEvent evt) {
		if (!(evt.getSource() instanceof JMenuItem)) {
			return;
		}
		String choix = evt.getActionCommand();

		if (choix.equals("Consultation Medecin")) {
			ouvrirFenetre(new JIFMedecinCons());
		} else if (choix.equals("Liste Medecins")) {
			ouvrirFenetre(new JIFMedecinListeDic(this));
		} else if (choix.equals("Medecins a revoir")) {
			ouvrirFenetre(new JIFMedecinARevoir(this));
		
		} else if (choix.equals("Consultation Medicament")) {
			ouvrirFenetre(new JIFMedicamentListe(this));
		} else if (choix.equals("Ajout Medicaments")) {
			ouvrirFenetre(new JIFMedicamentAjout());
		} else if (choix.equals("Medicament par famille")) {
			ouvrirFenetre(new JIFMedicamentParFamille(this));

		} else if (choix.equals("Liste Visiteurs")) {
			ouvrirFenetre(new JIFVisiteurListe(this));
		} else if (choix.equals("Ajout Visiteur")) {
			ouvrirFenetre(new JIFVisiteurAjout());
		} else if (choix.equals("Stock Visiteur")) {
			ouvrirFenetre(new JIFStockVisiteur());
		} else if (choix.equals("Ajout Echantillons")) {
			ouvrirFenetre(new JIFStockAjout());

		} else if (choix.equals("Ajout Visite")) {
			ouvrirFenetre(new JIFVisiteAjout());
		} else if (choix.equals("Mise a jour Visite")) {
			ouvrirFenetre(new JIFVisiteMaj());
		} else if (choix.equals("Liste Visites")) {
			ouvrirFenetre(new JIFVisiteListe(this));
		} else if (choix.equals("Recapitulatif Visite")) {
			ouvrirFenetre(new JIFVisiteRecap(null));
		}
	}

	/**
	 * Construit la fenêtre principale : bureau et barre de menus (Medecins,
	 * Medicaments, Visiteur, Visites).
	 */
	/**
	 * Affiche une fenêtre interne en remplaçant la précédente (une seule
	 * fenêtre est ouverte à la fois).
	 *
	 * @param uneFenetre la fenêtre à afficher
	 */
	public void ouvrirFenetre(JInternalFrame uneFenetre) {
		myJInternalFrame.dispose(); // la fenêtre précédente est libérée
		myJInternalFrame = uneFenetre;
		myJInternalFrame.setVisible(true);
		myJInternalFrame.setResizable(true);
		myJInternalFrame.setMaximizable(true);
		myJInternalFrame.setClosable(true);
		myJInternalFrame.setSize(480, 380);
		desktopPane.add(myJInternalFrame);
	}
}