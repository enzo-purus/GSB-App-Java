package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class JIFMedicamentAjout extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLdepotLegal;
    protected JLabel JLnomCommercial;
    protected JLabel JLcomposition;
    protected JLabel JLeffets;
    protected JLabel JLcontreIndication;
    protected JLabel JLcodeFamille;
    protected JLabel JLlibellefamille;

    protected JTextField JTdepotLegal;
    protected JTextField JTnomCommercial;
    protected JTextField JTcomposition;
    protected JTextField JTeffets;
    protected JTextField JTcontreIndication;
    protected JTextField JTcodeFamille;
    protected JTextField JTlibellefamille;

    protected JButton jbAjouter;

    public JIFMedicamentAjout() {
        p = new JPanel(new BorderLayout(10, 10));
        pTexte = new JPanel(new GridLayout(7, 2, 5, 5));
        pBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JLdepotLegal = new JLabel("Dépôt légal");
        JLnomCommercial = new JLabel("Nom commercial");
        JLcomposition = new JLabel("Composition");
        JLeffets = new JLabel("Effets");
        JLcontreIndication = new JLabel("Contre indications");
        JLcodeFamille = new JLabel("Code Famille");
        JLlibellefamille = new JLabel("Libellé famille");

        JTdepotLegal = new JTextField(20);
        JTnomCommercial = new JTextField(20);
        JTcomposition = new JTextField(20);
        JTeffets = new JTextField(20);
        JTcontreIndication = new JTextField(20);
        JTcodeFamille = new JTextField(20);
        JTlibellefamille = new JTextField(20);

        pTexte.add(JLdepotLegal);
        pTexte.add(wrapTf(JTdepotLegal));
        pTexte.add(JLnomCommercial);
        pTexte.add(wrapTf(JTnomCommercial));
        pTexte.add(JLcomposition);
        pTexte.add(wrapTf(JTcomposition));
        pTexte.add(JLeffets);
        pTexte.add(wrapTf(JTeffets));
        pTexte.add(JLcontreIndication);
        pTexte.add(wrapTf(JTcontreIndication));
        pTexte.add(JLcodeFamille);
        pTexte.add(wrapTf(JTcodeFamille));
        pTexte.add(JLlibellefamille);
        pTexte.add(wrapTf(JTlibellefamille));

        // Création explicite du bouton AJOUTER
        jbAjouter = new JButton("AJOUTER");
        jbAjouter.addActionListener(this);
        pBoutons.add(jbAjouter);

        JPanel pCenter = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pCenter.add(pTexte);

        p.add(pCenter, BorderLayout.CENTER);
        p.add(pBoutons, BorderLayout.SOUTH);

        Container contentPane = getContentPane();
        contentPane.add(p);
    }

    private JPanel wrapTf(JTextField tf) {
        JPanel jp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        jp.add(tf);
        return jp;
    }

    public void viderText() {
        JTdepotLegal.setText("");
        JTnomCommercial.setText("");
        JTcomposition.setText("");
        JTeffets.setText("");
        JTcontreIndication.setText("");
        JTcodeFamille.setText("");
        JTlibellefamille.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jbAjouter) {
            String depotLegal = JTdepotLegal.getText().trim();
            String nomCommercial = JTnomCommercial.getText().trim();
            String composition = JTcomposition.getText().trim();
            String effets = JTeffets.getText().trim();
            String contreIndication = JTcontreIndication.getText().trim();
            String codeFamille = JTcodeFamille.getText().trim();
            String libelleFamille = JTlibellefamille.getText().trim();

            if (depotLegal.isEmpty() || nomCommercial.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Le dépôt légal et le nom commercial sont obligatoires.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
                return;
            }

Medicament unMedicament = new Medicament(depotLegal, nomCommercial, composition, effets, contreIndication, codeFamille, libelleFamille);
            
            // Si la méthode est void ou boolean, on appelle simplement la méthode :
            MedicamentDao.creer(unMedicament);
            
            JOptionPane.showMessageDialog(this, "Médicament ajouté avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
            viderText();
        }
    }
}