package gsb.vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.modele.Visite;
import gsb.modele.dao.StockerDao;
import gsb.modele.dao.VisiteDao;
import gsb.service.VisiteService;

/**
 * Mise à jour d'une visite : commentaire et 2 médicaments offerts au maximum
 * (le stock du visiteur est diminué).
 */
/** Construit la fenêtre : liste des visiteurs et tableau du stock (affiché au choix du visiteur). */
/**
 * @param menu le menu principal, utilisé pour ouvrir le récapitulatif
 */
public class JIFVisiteMaj extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> cbReference;
	private JComboBox<String> cbMed1;
	private JComboBox<String> cbMed2;
	private JTextField jtDate;
	private JTextField jtVisiteur;
	private JTextField jtMedecin;
	private JTextField jtCommentaire;
	private JTextField jtQte1;
	private JTextField jtQte2;
	private JButton jbModifier;

	public JIFVisiteMaj() {
		super("Mise à jour d'une visite", true, true, true, true);

		cbReference = new JComboBox<String>();
		for (String r : VisiteDao.retournerReferences()) {
			cbReference.addItem(r);
		}
		cbReference.setSelectedIndex(-1);
		cbMed1 = creerComboMedicaments();
		cbMed2 = creerComboMedicaments();
		jtDate = lectureSeule();
		jtVisiteur = lectureSeule();
		jtMedecin = lectureSeule();
		jtCommentaire = new JTextField();
		jtQte1 = new JTextField();
		jtQte2 = new JTextField();

		JPanel pChamps = new JPanel(new GridLayout(0, 2, 5, 6));
		pChamps.setBorder(BorderFactory.createEmptyBorder(8, 10, 5, 10));
		pChamps.add(new JLabel("Référence"));
		pChamps.add(cbReference);
		pChamps.add(new JLabel("Date visite"));
		pChamps.add(jtDate);
		pChamps.add(new JLabel("Matricule visiteur"));
		pChamps.add(jtVisiteur);
		pChamps.add(new JLabel("Code médecin"));
		pChamps.add(jtMedecin);
		pChamps.add(new JLabel("Commentaire"));
		pChamps.add(jtCommentaire);
		pChamps.add(new JLabel("Dépôt légal 1"));
		pChamps.add(cbMed1);
		pChamps.add(new JLabel("Quantité offerte 1"));
		pChamps.add(jtQte1);
		pChamps.add(new JLabel("Dépôt légal 2"));
		pChamps.add(cbMed2);
		pChamps.add(new JLabel("Quantité offerte 2"));
		pChamps.add(jtQte2);

		jbModifier = new JButton("Modifier");
		jbModifier.setEnabled(false);
		jbModifier.addActionListener(e -> modifier());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbModifier);

		cbReference.addActionListener(e -> charger());

		getContentPane().add(pChamps, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
	}

	private JTextField lectureSeule() {
		JTextField t = new JTextField();
		t.setEditable(false);
		t.setBackground(Color.WHITE);
		return t;
	}

	/** Liste déroulante "dépôt légal - nom", avec une première ligne vide (aucun). */
	private JComboBox<String> creerComboMedicaments() {
		JComboBox<String> cb = new JComboBox<String>();
		cb.addItem("");
		for (String m : StockerDao.retournerMedicaments()) {
			cb.addItem(m);
		}
		return cb;
	}

	private String depotChoisi(JComboBox<String> cb) {
		String s = (String) cb.getSelectedItem();
		return (s == null || s.isEmpty()) ? "" : s.split(" - ")[0];
	}

	private void selectionner(JComboBox<String> cb, String depot) {
		cb.setSelectedIndex(0);
		if (depot == null) {
			return;
		}
		for (int i = 0; i < cb.getItemCount(); i++) {
			if (cb.getItemAt(i).startsWith(depot + " - ")) {
				cb.setSelectedIndex(i);
				return;
			}
		}
	}

	private void charger() {
		String ref = (String) cbReference.getSelectedItem();
		Visite v = VisiteService.rechercherVisite(ref);
		if (v == null) {
			return;
		}
		jtDate.setText(v.getDateVisite());
		jtVisiteur.setText(v.getMatricule());
		jtMedecin.setText(v.getCodeMed());
		jtCommentaire.setText(v.getCommentaire() == null ? "" : v.getCommentaire());
		selectionner(cbMed1, v.getMedOffert1());
		selectionner(cbMed2, v.getMedOffert2());
		jtQte1.setText(v.getMedOffert1() == null ? "" : String.valueOf(v.getQuantiteMed1()));
		jtQte2.setText(v.getMedOffert2() == null ? "" : String.valueOf(v.getQuantiteMed2()));

		// Échantillons déjà enregistrés : on ne peut plus les modifier
		boolean dejaFait = v.getMedOffert1() != null || v.getMedOffert2() != null;
		cbMed1.setEnabled(!dejaFait);
		cbMed2.setEnabled(!dejaFait);
		jtQte1.setEditable(!dejaFait);
		jtQte2.setEditable(!dejaFait);
		jbModifier.setEnabled(true);
	}

	private void modifier() {
		try {
			VisiteService.mettreAJourVisite((String) cbReference.getSelectedItem(), jtCommentaire.getText(),
					depotChoisi(cbMed1), jtQte1.getText(), depotChoisi(cbMed2), jtQte2.getText());
			JOptionPane.showMessageDialog(this, "Visite mise à jour.", "Modification réussie",
					JOptionPane.INFORMATION_MESSAGE);
			charger(); // réaffiche l'état enregistré
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
			String m = ex.getMessage();
			JTextField cible = m.contains("médicament 2") ? jtQte2
					: (m.contains("Commentaire") || m.contains("commentaire")) ? jtCommentaire : jtQte1;
			cible.requestFocusInWindow();
			cible.selectAll();
		}
	}
}