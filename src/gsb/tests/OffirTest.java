package gsb.tests;

import gsb.modele.Offrir;
import gsb.service.OffrirService;

public class OffirTest {

	public static void main(String[] args) {
		Offrir unOffrir= OffrirService.rechercherOffrir("m002");
		System.out.println(unOffrir.getNom());
		System.out.println(unOffrir.getPrenom());
		System.out.println(unOffrir.getAdresse());
		System.out.println(unOffrir.getCodePostal());
		System.out.println(unOffrir.getVille());
		System.out.println(unOffrir.getTelephone());
		System.out.println(unOffrir.getPotentiel());
		System.out.println(unOffrir.getSpecialite());
	}

}