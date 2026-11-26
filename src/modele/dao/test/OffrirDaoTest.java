package modele.dao.test;

import gsb.modele.Offrir;
import gsb.modele.dao.OffrirDao;

public class OffrirDaoTest {

	public static void main(String[] args) {
		Offrir unOffrir = OffrirDao.rechercher("");
		System.out.println(unOffrir.getQteOferte());
		
		Offrir uneNouvelleOffre= new Offrir("");
		System.out.println(OffrirDao.creer(uneNouvelleOffre));
	}
}