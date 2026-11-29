package gsb.vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import gsb.modele.Visiteur;
import gsb.service.AuthService;

/**
 * Fenêtre de connexion affichée avant le menu principal.
 * Trois essais maximum, puis l'application se ferme.
 */
/** Construit la fenêtre : liste des visiteurs et tableau du stock (affiché au choix du visiteur). */
public class JDialogLogin extends JDialog {

	private static final long serialVersionUID = 1L;
	private static final int ESSAIS_MAX = 3;

	private JTextField jtLogin;
	private JPasswordField jpMdp;
	private JButton jbConnexion;
	private Visiteur visiteurConnecte;
	private int essais = 0;

	public JDialogLogin() {
		super((Frame) null, "GSB - Connexion", true); // modale : bloque tant qu'elle est ouverte

		jtLogin = new JTextField(15);
		jpMdp = new JPasswordField(15);

		JPanel pChamps = new JPanel(new GridLayout(0, 2, 5, 10));
		pChamps.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
		pChamps.add(new JLabel("Login"));
		pChamps.add(jtLogin);
		pChamps.add(new JLabel("Mot de passe"));
		pChamps.add(jpMdp);

		jbConnexion = new JButton("Connexion");
		jbConnexion.setEnabled(false);
		jbConnexion.addActionListener(e -> connecter());
		JButton jbQuitter = new JButton("Quitter");
		jbQuitter.addActionListener(e -> dispose());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbConnexion);
		pBas.add(jbQuitter);

		// Le bouton Connexion n'est actif que si les deux champs sont remplis
		Runnable maj = () -> jbConnexion.setEnabled(
				!jtLogin.getText().trim().isEmpty() && jpMdp.getPassword().length > 0);
		JIFVisiteur.surveillerSaisie(jtLogin, maj);
		JIFVisiteur.surveillerSaisie(jpMdp, maj);

		getContentPane().add(pChamps, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
		getRootPane().setDefaultButton(jbConnexion); // la touche Entrée valide
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
	}

	private void connecter() {
		try {
			visiteurConnecte = AuthService.authentifier(jtLogin.getText(), new String(jpMdp.getPassword()));
			dispose();
		} catch (Exception ex) {
			essais++;
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de connexion", JOptionPane.ERROR_MESSAGE);
			jpMdp.setText("");
			if (essais >= ESSAIS_MAX) {
				JOptionPane.showMessageDialog(this, "Trop d'échecs : l'application va se fermer.", "Accès refusé",
						JOptionPane.ERROR_MESSAGE);
				dispose();
			} else {
				jpMdp.requestFocusInWindow();
			}
		}
	}

	/** @return le visiteur connecté, ou null si la connexion a été abandonnée */
	public Visiteur getVisiteurConnecte() {
		return visiteurConnecte;
	}
}