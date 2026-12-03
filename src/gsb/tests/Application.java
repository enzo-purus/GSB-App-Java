package gsb.tests;

import javax.swing.SwingUtilities;

import gsb.vue.JDialogLogin;
import gsb.vue.MenuPrincipal;

/**
 * Point d'entrée de l'application GSB : affiche la fenêtre de connexion, puis
 * le menu principal si l'authentification est réussit.
 */
public class Application {

	/**
	 * Lance l'application.
	 *
	 * @param args non utilisé
	 */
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
