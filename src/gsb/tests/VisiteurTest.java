package gsb.tests;

import gsb.modele.Visiteur;
import gsb.service.VisiteurService;

public class VisiteurTest {

	public static void main(String[] args) {
		Visiteur v = VisiteurService.rechercherVisiteur("f21");
		if (v == null) {
			System.out.println("Visiteur introuvable");
			return;
		}
		System.out.println(v.getMatricule());
		System.out.println(v.getNom());
		System.out.println(v.getPrenom());
		System.out.println(v.getAdresse());
		System.out.println(v.getTelephone());
		System.out.println(v.getDateEntree());
		System.out.println(v.getPrime());
		System.out.println(v.getCodeUnite());
		System.out.println(v.getNomUnite());
	}
}