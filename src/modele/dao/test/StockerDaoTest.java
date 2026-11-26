package modele.dao.test;

import gsb.modele.dao.StockerDao;

public class StockerDaoTest {
	public static void main(String[] args) {
		System.out.println(StockerDao.retournerStock("a131"));
		System.out.println(StockerDao.rechercherQuantite("a131", "3MYC7"));
	}
}