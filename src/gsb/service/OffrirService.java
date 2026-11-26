package gsb.service;

import gsb.modele.Offrir;
import gsb.modele.dao.OffrirDao;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class OffrirService {
	
	public static Offrir rechercherOffrir(String unCodeOffrir){
		Offrir unOffrir= null;
		try{
		if (unCodeOffrir==null) {
            throw new Exception("Donnee obligatoire : code");
        }
		unOffrir= OffrirDao.rechercher(unCodeOffrir);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unOffrir;
	}
	
}