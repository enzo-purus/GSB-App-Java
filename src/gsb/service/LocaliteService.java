package gsb.service;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class LocaliteService {
	
	public static Localite rechercherLocalite(String unCodeLocalite){
		Localite unLocalite= null;
		try{
		if (unCodeLocalite==null) {
            throw new Exception("Donnee obligatoire : code");
        }
		unLocalite= LocaliteDao.rechercher(unCodeLocalite);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unLocalite;
	}
	
}