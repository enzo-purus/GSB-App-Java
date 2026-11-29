package gsb.vue;

import gsb.modele.Medecin;

/**
 * Fiche d'un médecin, ouverte depuis la liste des médecins.
 */
/**
 * @param unMedecin le médecin à afficher
 */

public class JIFMedecinFiche extends JIFMedecin {

	private static final long serialVersionUID = 1L;

	public JIFMedecinFiche(Medecin unMedecin) {
		super();
		this.remplirText(unMedecin);

	}

}
