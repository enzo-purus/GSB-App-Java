package gsb.vue;

import gsb.modele.Medecin;

public class JIFMedecinFiche extends JIFMedecin {

	private static final long serialVersionUID = 1L;

	/**
	 * Construit la fiche d'un médecin.
	 *
	 * @param unMedecin le médecin à afficher
	 */
	public JIFMedecinFiche(Medecin unMedecin) {
		super();
		this.remplirText(unMedecin);

	}

}
