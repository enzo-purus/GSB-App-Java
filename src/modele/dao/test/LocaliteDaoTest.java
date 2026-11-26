package modele.dao.test;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;

public class LocaliteDaoTest {

	public static void main(String[] args) {
		Localite unLocalite = LocaliteDao.rechercher("");
		System.out.println(unLocalite.getCodePostal());
		System.out.println(unLocalite.getVille());
		
		Localite uneNouvelleLocalite = new Localite("");
		System.out.println(LocaliteDao.creer(uneNouvelleLocalite));
	}
}