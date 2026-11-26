package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Offrir;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;



/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class OffrirDao {
	
	public static Offrir rechercher(String codeOffrir){
		Offrir unOffrir=null;
		Localite uneLocalite= null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from OFFRIR where CODEMED ='"+codeOffrir+"'");
		try {
			if (reqSelection.next()) {
				uneLocalite = LocaliteDao.rechercher(reqSelection.getString(5));
				unOffrir= new Offrir(reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3), reqSelection.getString(4), uneLocalite, reqSelection.getString(6), reqSelection.getString(7), reqSelection.getString(8) );	
			};
			}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from OFFRIR where CODEMED ='"+codeOffrir+"'");
			e.printStackTrace();
			}
		ConnexionMySql.fermerConnexionBd();
		return unOffrir;
	}
	
	public static ArrayList<Offrir> retournerCollectionDesOffrir(){
		ArrayList<Offrir> collectionDesOffrir= new ArrayList<Offrir>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from OFFRIR");
		try{
		while (reqSelection.next()) {
			String codeOffrir= reqSelection.getString(1);
		    collectionDesOffrir.add(OffrirDao.rechercher(codeOffrir));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesOffrir()");
		}
		return collectionDesOffrir;
	}
	
	public static HashMap<String,Offrir> retournerDictionnaireDesOffrir(){
		HashMap<String, Offrir> diccoDesOffrir= new HashMap<String, Offrir>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from OFFRIR");
		try{
		while (reqSelection.next()) {
			String codeOffrir= reqSelection.getString(1);
		    diccoDesOffrir.put(codeOffrir, OffrirDao.rechercher(codeOffrir));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDiccoDesOffrir()");
		}
		return diccoDesOffrir;
	}

	public static char[] creer(Offrir uneNouvelleOffre) {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

}
