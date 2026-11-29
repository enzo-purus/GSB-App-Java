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
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.modele.Visite;
import gsb.modele.dao.VisiteDao;
import gsb.service.VisiteService;

/**
 * Récapitulatif (lecture seule) d'une visite.
 */
/** Construit la fenêtre : liste des visiteurs et tableau du stock (affiché au choix du visiteur). */
public class JIFVisiteRecap extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> cbReference;
	private JTextField jtDate = champ();
	private JTextField jtVisiteur = champ();
	private JTextField jtMedecin = champ();
	private JTextField jtCommentaire = champ();
	private JTextField jtMed1 = champ();
	private JTextField jtQte1 = champ();
	private JTextField jtMed2 = champ();
	private JTextField jtQte2 = champ();

	/**
	 * @param referenceInitiale référence à afficher tout de suite (null pour choisir dans la liste)
	 */
	public JIFVisiteRecap(String referenceInitiale) {
		super("Récapitulatif d'une visite", true, true, true, true);

		cbReference = new JComboBox<String>();
		for (String r : VisiteDao.retournerReferences()) {
			cbReference.addItem(r);
		}
		cbReference.setSelectedIndex(-1);
		cbReference.addActionListener(e -> charger());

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
		pChamps.add(jtMed1);
		pChamps.add(new JLabel("Quantité offerte 1"));
		pChamps.add(jtQte1);
		pChamps.add(new JLabel("Dépôt légal 2"));
		pChamps.add(jtMed2);
		pChamps.add(new JLabel("Quantité offerte 2"));
		pChamps.add(jtQte2);

		JButton jbFermer = new JButton("FERMER");
		jbFermer.addActionListener(e -> dispose());
		JPanel pBas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pBas.add(jbFermer);

		getContentPane().add(pChamps, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);

		if (referenceInitiale != null) {
			cbReference.setSelectedItem(referenceInitiale);
		}
	}

	private static JTextField champ() {
		JTextField t = new JTextField();
		t.setEditable(false);
		t.setBackground(Color.WHITE);
		return t;
	}

	private void charger() {
		Visite v = VisiteService.rechercherVisite((String) cbReference.getSelectedItem());
		if (v == null) {
			return;
		}
		jtDate.setText(v.getDateVisite());
		jtVisiteur.setText(v.getMatricule());
		jtMedecin.setText(v.getCodeMed());
		jtCommentaire.setText(v.getCommentaire() == null ? "" : v.getCommentaire());
		jtMed1.setText(v.getMedOffert1() == null ? "" : v.getMedOffert1());
		jtQte1.setText(v.getMedOffert1() == null ? "" : String.valueOf(v.getQuantiteMed1()));
		jtMed2.setText(v.getMedOffert2() == null ? "" : v.getMedOffert2());
		jtQte2.setText(v.getMedOffert2() == null ? "" : String.valueOf(v.getQuantiteMed2()));
	}
}