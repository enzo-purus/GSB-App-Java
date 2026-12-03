package gsb.vue;

import gsb.modele.Medicament;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Liste des médicaments (code, nom, famille) avec ouverture de la fiche
 * détaillée à partir du code saisi.
 */
public class JIFMedicamentFiche extends JIFMedicament implements ActionListener {
    private static final long serialVersionUID = 1L;

    /**
     * Construit la fiche d'un médicament en lecture seule.
     *
     * @param unMedicament le médicament à afficher
     */
    public JIFMedicamentFiche(Medicament unMedicament) {
        super();
        this.remplirText(unMedicament);
        
        // Désactivation de la modification et forçage du fond blanc
        JTdepotLegal.setEditable(false);
        JTdepotLegal.setBackground(Color.white);
        
        JTnomCommercial.setEditable(false);
        JTnomCommercial.setBackground(Color.white);
        
        JTcomposition.setEditable(false);
        JTcomposition.setBackground(Color.white);
        
        JTeffets.setEditable(false);
        JTeffets.setBackground(Color.white);
        
        JTcontreIndication.setEditable(false);
        JTcontreIndication.setBackground(Color.white);
        
        JTcodeFamille.setEditable(false);
        JTcodeFamille.setBackground(Color.white);
        
        JTlibellefamille.setEditable(false);
        JTlibellefamille.setBackground(Color.white);

        // Ecouteur sur le bouton fermer
        jbFermer.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jbFermer) {
            this.dispose();
        }
    }
}