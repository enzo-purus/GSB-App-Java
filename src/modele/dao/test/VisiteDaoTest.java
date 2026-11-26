package modele.dao.test;

import gsb.modele.Visite;
import gsb.modele.dao.VisiteDao;

public class VisiteDaoTest {

	public static void main(String[] args) {
		Visite unVisite= VisiteDao.rechercher("");
		System.out.println(unVisite.getReference());
		System.out.println(unVisite.getDate());
		System.out.println(unVisite.getCommentaire());
		System.out.println(unVisite.getUnMedecin());
		System.out.println(unVisite.getUnVisiteur());
		System.out.println(unVisite.getAttribut_6());
		
		Visite uneNouvelleVisite= new Visite("");
		System.out.println(VisiteDao.creer(uneNouvelleVisite));
	}
}