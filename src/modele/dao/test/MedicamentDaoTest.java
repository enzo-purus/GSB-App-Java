package modele.dao.test;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

public class MedicamentDaoTest {

	public static void main(String[] args) {
		Medicament unMedicament = MedicamentDao.rechercher("");
		System.out.println(unMedicament.getDepotLegal());
		System.out.println(unMedicament.getNomCommercial());
		System.out.println(unMedicament.getComposition());
		System.out.println(unMedicament.getEffets());
		System.out.println(unMedicament.getContreIndication());
		System.out.println(unMedicament.getPrixEchantillon());
		System.out.println(unMedicament.getCodeFamille());
		System.out.println(unMedicament.getLibellefamille());
		
		Medicament unNouveauMedicament = new Medicament("");
		System.out.println(MedicamentDao.creer(unNouveauMedicament));
	}
}