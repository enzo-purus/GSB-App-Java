package gsb.vue;

/**
 * Classe mère des fenêtres internes qui affichent la fiche d'un médicament
 * (dépôt légal, nom commercial, composition, effets, contre-indications,
 * famille).
 */
/** Construit la fenêtre vide : crée les étiquettes, les champs et le bouton FERMER. */
/**
 * Recopie les données d'un médicament dans les champs de la fenêtre.
 *
 * @param unMedicament le médicament à afficher
 */
/** Vide tous les champs de la fenêtre. */
import gsb.modele.Medicament;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class JIFMedicament extends JInternalFrame {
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
    
    protected JButton jbFermer;
	
    public JIFMedicament() {
        p = new JPanel(new BorderLayout(10, 10));  
        pBoutons = new JPanel();    
        pTexte = new JPanel(new GridLayout(7, 2, 5, 8)); 
    	
        JLdepotLegal = new JLabel("Dépôt légal");
        JLnomCommercial = new JLabel("Nom commercial");
        JLcomposition = new JLabel("Composition");
        JLeffets = new JLabel("Effets");
        JLcontreIndication = new JLabel("Contre indications");
        JLcodeFamille = new JLabel("Code Famille");
        JLlibellefamille = new JLabel("Libellé famille");
         
        // Définition d'une taille standard en colonnes pour garder des cases compactes
        JTdepotLegal = new JTextField(20);
        JTnomCommercial = new JTextField(20);
        JTcomposition = new JTextField(20);
        JTeffets = new JTextField(20);    
        JTcontreIndication = new JTextField(20);
        JTcodeFamille = new JTextField(20);
        JTlibellefamille = new JTextField(20);
         
        // Astuce : on enveloppe chaque champ dans un FlowLayout à gauche pour éviter qu'il ne s'étire en largeur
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
        
        jbFermer = new JButton("FERMER");
        pBoutons.add(jbFermer);
		
        // Panneau central pour regrouper proprement le formulaire sans l'étirer
        JPanel pCenter = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pCenter.add(pTexte);

        p.add(pCenter, BorderLayout.CENTER);
        p.add(pBoutons, BorderLayout.SOUTH);
        
        Container contentPane = getContentPane();
        contentPane.add(p);
    }
    
    // Méthode utilitaire pour empêcher le champ de s'étirer dans la grille
    private JPanel wrapTf(JTextField tf) {
        JPanel jp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        jp.add(tf);
        return jp;
    }
    
    public void remplirText(Medicament unMedicament) {
        JTdepotLegal.setText(unMedicament.getDepotLegal());        
        JTnomCommercial.setText(unMedicament.getNomCommercial());
        JTcomposition.setText(unMedicament.getComposition());
        JTeffets.setText(unMedicament.getEffets());    
        JTcontreIndication.setText(unMedicament.getContreIndication());
        JTcodeFamille.setText(unMedicament.getCodeFamille());
        JTlibellefamille.setText(unMedicament.getLibellefamille());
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
}