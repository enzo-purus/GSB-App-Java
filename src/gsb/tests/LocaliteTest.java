package gsb.tests;

import gsb.modele.Localite;
import gsb.service.LocaliteService;

public class LocaliteTest {

	public static void main(String[] args) {
		Localite unLocalite = LocaliteService.rechercherLocalite("m002");
		System.out.println(unLocalite.getNom());
		System.out.println(unLocalite.getPrenom());
		System.out.println(unLocalite.getAdresse());
		System.out.println(unLocalite.getLaLocalite().getCodePostal());
		System.out.println(unLocalite.getLaLocalite().getVille());
		System.out.println(unLocalite.getTelephone());
		System.out.println(unLocalite.getPotentiel());
		System.out.println(unLocalite.getSpecialite());
	}

}