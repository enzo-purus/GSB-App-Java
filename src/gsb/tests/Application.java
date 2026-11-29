package gsb.tests;

import javax.swing.SwingUtilities;

import gsb.vue.JDialogLogin;
import gsb.vue.MenuPrincipal;

/**
 * Point d'entrée de l'application : connexion, puis menu principal.
 */
public class Application {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JDialogLogin login = new JDialogLogin();
			login.setVisible(true); // attend la fermeture de la fenêtre
			if (login.getVisiteurConnecte() != null) {
				new MenuPrincipal();
			} else {
				System.exit(0);
			}
		});
	}
}

/**package gsb.tests;

import gsb.vue.MenuPrincipal;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 *
public class Application {

	public static void main(String[] args) {
		MenuPrincipal application;
		application = new MenuPrincipal();// TODO Raccord de methode auto-genere

	}

}*/