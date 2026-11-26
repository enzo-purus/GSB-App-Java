package modele.dao.test;

import gsb.modele.Medecin;
import gsb.modele.dao.MedecinDao;

public class MedecinDaoTest {

	public static void main(String[] args) {
		Medecin unMedecin= MedecinDao.rechercher("");
		System.out.println(unMedecin.getCodeMed());
		System.out.println(unMedecin.getNom());
		System.out.println(unMedecin.getPrenom());
		System.out.println(unMedecin.getAdresse());
		System.out.println(unMedecin.getLaLocalite());
		System.out.println(unMedecin.getTelephone());
		System.out.println(unMedecin.getPotentiel());
		System.out.println(unMedecin.getSpecialite());
		
		Medecin unNouveauMedecin = new Medecin("");
		System.out.println(MedecinDao.creer(unNouveauMedecin));
	}
}