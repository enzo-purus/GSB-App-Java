package gsb.tests;

import gsb.modele.Visite;
import gsb.service.VisiteService;

public class VisiteTest {

	public static void main(String[] args) {
		Visite unVisite= VisiteService.rechercherVisite("m002");
		System.out.println(unVisite.getNom());
		System.out.println(unVisite.getPrenom());
		System.out.println(unVisite.getAdresse());
		System.out.println(unVisite.getCodePostal());
		System.out.println(unVisite.getVille());
		System.out.println(unVisite.getTelephone());
		System.out.println(unVisite.getPotentiel());
		System.out.println(unVisite.getSpecialite());
	}

}