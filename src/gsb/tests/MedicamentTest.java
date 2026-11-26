package gsb.tests;

import gsb.modele.Medicament;
import gsb.service.MedicamentService;

public class MedicamentTest {

	public static void main(String[] args) {
		Medicament unMedicament= MedicamentService.rechercherMedicament("m002");
		System.out.println(unMedicament.getNom());
		System.out.println(unMedicament.getPrenom());
		System.out.println(unMedicament.getAdresse());
		System.out.println(unMedicament.getCodePostal());
		System.out.println(unMedicament.getVille());
		System.out.println(unMedicament.getTelephone());
		System.out.println(unMedicament.getPotentiel());
		System.out.println(unMedicament.getSpecialite());
	}

}