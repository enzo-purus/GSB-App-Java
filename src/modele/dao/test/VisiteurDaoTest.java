package modele.dao.test;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

public class VisiteurDaoTest {

	public static void main(String[] args) {
		Visiteur unVisiteur= VisiteurDao.rechercher("");
		System.out.println(unVisiteur.getMatricule());
		System.out.println(unVisiteur.getNom());
		System.out.println(unVisiteur.getPrenom());
		System.out.println(unVisiteur.getLogin());
		System.out.println(unVisiteur.getMdp());
		System.out.println(unVisiteur.getAdresse());
		System.out.println(unVisiteur.getUneLocalite());
		System.out.println(unVisiteur.getTelephone());
		System.out.println(unVisiteur.getDateEntree());
		System.out.println(unVisiteur.getPrime());
		System.out.println(unVisiteur.getCodeUnite());
		System.out.println(unVisiteur.getNomUnite());
		
		Visiteur unNouveauVisiteur= new Visiteur("");
		System.out.println(VisiteurDao.creer(unNouveauVisiteur));
	}
}