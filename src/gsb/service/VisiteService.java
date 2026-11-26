package gsb.service;

import gsb.modele.Visite;
import gsb.modele.dao.VisiteDao;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class VisiteService {
	
	public static Visite rechercherVisite(String unCodeVisite){
		Visite unVisite= null;
		try{
		if (unCodeVisite==null) {
            throw new Exception("Donnee obligatoire : code");
        }
		unVisite= VisiteDao.rechercher(unCodeVisite);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unVisite;
	}
	
}