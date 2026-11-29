package gsb.modele.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Connexion à la base MySQL/MariaDB {@code GSBApp} par JDBC et exécution des
 * requêtes. Toutes les méthodes sont statiques : il n'est pas nécessaire
 * d'instancier la classe.
 * <p>
 * Chaque requête ouvre une connexion, qu'il faut fermer avec
 * {@link #fermerConnexionBd()} une fois le résultat lu.
 */
public class ConnexionMySql { // DAO = Data Access Object
	
	static Connection cnx;
	
	public ConnexionMySql(){
		cnx = null;
	}
	
	/**
	 * Ouvre la connexion à la base {@code GSBApp} avec le compte
	 * {@code gsb_app}. En cas d'échec, un message est affiché dans la console
	 * et la connexion reste fermée.
	 */
	/**
	 * Exécute une requête de lecture.
	 *
	 * @param laRequete requête SQL de type SELECT
	 * @return un curseur contenant les lignes obtenues, ou {@code null} si la
	 *         requête échoue
	 */
	/**
	 * Exécute une requête de modification.
	 *
	 * @param laRequete requête SQL de type INSERT, UPDATE ou DELETE
	 * @return le nombre de lignes modifiées (0 si la requête échoue)
	 */
	/**
	 * Ferme la connexion à la base. Une erreur de fermeture est seulement
	 * signalée dans la console.
	 */
	public static void connecterBd(){
		// connexion a la base de donnees a partir de jdbc
		String url = "jdbc:mysql://192.168.56.102:3306/GSBApp"; // url : chaine de connexion
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cnx = DriverManager.getConnection(url, "gsb_app", "password");
		}
		// si la connexion echoue un message d'erreur est affiche
		catch(Exception e) {
			System.out.println("Echec lors de la connexion");
			e.printStackTrace();
		}
	}
	
	/**
	 * @param laRequete requète SQL de type SELECT
	 * @return un curseur qui contient les lignes obtenues lors de l'execution de la requete, null sinon
	 * pour utiliser cette methode ecrire : ConnexionMySql.execReqSelection(uneRequete) ou uneRequete est de type String
	 */
	public static ResultSet execReqSelection(String laRequete){ 
		connecterBd();
		ResultSet resultatReq = null;
		try {
				Statement requete = cnx.createStatement(); 
				resultatReq =requete.executeQuery(laRequete); 
		} 
		catch(Exception e) {  System.out.println("Erreur requete : "+laRequete);  }
		return resultatReq;	
	}
	
	/**
	 * @param laRequete requete SQL de type INSERT, UPDATE ou DELETE
	 * @return 1 si la MAJ s'est bien deroulee, 0 sinon
	 * pour utiliser cette methode ecrire : ConnexionMySql.execReqMaj(uneRequete) ou uneRequete est de type String
	 */
	public static int execReqMaj(String laRequete){
		connecterBd();
		int nbMaj =0;
		try {
		Statement s = cnx.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
        nbMaj = s.executeUpdate(laRequete);
        s.close();}
		catch (Exception er) {
			er.printStackTrace(); 
			System.out.println("echec requete : "+laRequete); }
		return nbMaj;       
	}
	
	/**
	 * attention : tant que la connexion n'est pas fermee, 
	 * les MAJ ne sont pas effectives, on reste en mode deconnecte
	 * pour utiliser cette methode ecrire : ConnexionMySql.fermerConnexionBd()
	 */
	public static void fermerConnexionBd(){
		try{cnx.close();}
		catch(Exception e) {  System.out.println("Erreur sur fermeture connexion");  } 
	}

}
