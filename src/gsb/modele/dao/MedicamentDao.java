package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Medicament;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class MedicamentDao {
	
	public static Medicament rechercher(String codeMedicament){
	    Medicament unMedicament = null;
	    ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT where MED_DEPOTLEGAL ='"+codeMedicament+"'");
	    try {
	        if (reqSelection != null && reqSelection.next()) {
	            // Un médicament n'a pas de localité, on récupère directement les champs textuels de la table :
	            unMedicament = new Medicament(
	                reqSelection.getString(1), // Depot Légal
	                reqSelection.getString(2), // Nom Commercial
	                reqSelection.getString(3), // Composition
	                reqSelection.getString(4), // Effets
	                reqSelection.getString(5), // Contre Indication (au lieu de Localite)
	                reqSelection.getString(6), // Prix Echantillon
	                reqSelection.getString(7), // Code Famille
	                reqSelection.getString(8)  // Libellé famille (selon votre constructeur)
	            );	
	        }
	    }
	    catch(Exception e) {
	        System.out.println("erreur reqSelection.next() pour la requete medicament");
	        e.printStackTrace();
	    }
	    ConnexionMySql.fermerConnexionBd();
	    return unMedicament;
	}
	
	public static ArrayList<Medicament> retournerCollectionDesMedicament(){
	    ArrayList<Medicament> collectionDesMedicaments = new ArrayList<Medicament>();
	    
	    // CORRECTION ICI : on interroge la bonne colonne de la table MEDICAMENT
	    ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT");
	    
	    try{
	        if (reqSelection != null) {
	            while (reqSelection.next()) {
	                String codeMedicament = reqSelection.getString(1);
	                collectionDesMedicaments.add(MedicamentDao.rechercher(codeMedicament));
	            }
	        }
	    }
	    catch (SQLException e) {
	        e.printStackTrace();
	        System.out.println("erreur retournerCollectionDesMedicament()");
	    }
	    return collectionDesMedicaments;
	}
	
	public static HashMap<String,Medicament> retournerDictionnaireDesMedicament(){
		HashMap<String, Medicament> diccoDesMedicaments= new HashMap<String, Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from MEDICAMENT");
		try{
		while (reqSelection.next()) {
			String codeMedicament= reqSelection.getString(1);
		    diccoDesMedicaments.put(codeMedicament, MedicamentDao.rechercher(codeMedicament));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDiccoDesMedicaments()");
		}
		return diccoDesMedicaments;
	}

	public static char[] creer(Medicament unNouveauMedicament) {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

	public static ArrayList<Medicament> retournerCollectionDesMedicaments() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
	

}
