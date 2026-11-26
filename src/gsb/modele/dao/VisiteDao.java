package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Visite;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class VisiteDao {
	
	public static Visite rechercher(String codeVisite){
		Visite unVisite=null;
		Localite uneLocalite= null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from Visite where CODEMED ='"+codeVisite+"'");
		try {
			if (reqSelection.next()) {
				uneLocalite = LocaliteDao.rechercher(reqSelection.getString(5));
				unVisite = new Visite(reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3), reqSelection.getString(4), uneLocalite, reqSelection.getString(6), reqSelection.getString(7), reqSelection.getString(8) );	
			};
			}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from VISITE where CODEMED ='"+codeVisite+"'");
			e.printStackTrace();
			}
		ConnexionMySql.fermerConnexionBd();
		return unVisite;
	}
	
	public static ArrayList<Visite> retournerCollectionDesVisite(){
		ArrayList<Visite> collectionDesVisite= new ArrayList<Visite>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from Visite");
		try{
		while (reqSelection.next()) {
			String codeVisite= reqSelection.getString(1);
		    collectionDesVisite.add(VisiteDao.rechercher(codeVisite));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesVisite()");
		}
		return collectionDesVisite;
	}
	
	public static HashMap<String,Visite> retournerDictionnaireDesVisite(){
		HashMap<String, Visite> diccoDesVisite= new HashMap<String, Visite>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from Visite");
		try{
		while (reqSelection.next()) {
			String codeVisite= reqSelection.getString(1);
		    diccoDesVisite.put(codeVisite, VisiteDao.rechercher(codeVisite));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDiccoDesVisite()");
		}
		return diccoDesVisite;
	}

	public static char[] creer(Visite uneNouvelleVisite) {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

}
