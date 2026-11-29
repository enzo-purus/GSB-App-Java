package gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import gsb.modele.Visiteur;

/**
 * Accès à la table {@code VISITEUR} : recherche, liste, création et
 * authentification.
 * <p>
 * Cette classe ne contient aucune règle métier : les contrôles de saisie sont
 * faits par {@link gsb.service.VisiteurService}. Les requêtes passent par
 * {@link ConnexionMySql}.
 */
public class VisiteurDao {

	/**
	 * Double les apostrophes d'une saisie pour qu'un texte comme « D'Arc » ne
	 * casse pas la requête SQL.
	 *
	 * @param s texte à protéger (peut être {@code null})
	 * @return le texte protégé, ou une chaîne vide si {@code s} est {@code null}
	 */
	private static String esc(String s) {
		return s == null ? "" : s.replace("\\", "\\\\").replace("'", "''");
	}

	/**
	 * Recherche un visiteur par son matricule.
	 *
	 * @param matricule le matricule (4 caractères)
	 * @return le visiteur, ou {@code null} s'il n'existe pas ou si la requête
	 *         échoue
	 */
	public static Visiteur rechercher(String matricule) {
		Visiteur unVisiteur = null;
		ResultSet rs = ConnexionMySql.execReqSelection(
				"select * from VISITEUR where MATRICULE ='" + esc(matricule) + "'");
		if (rs == null) {
			return null;
		}
		try {
			if (rs.next()) {
				unVisiteur = new Visiteur(
						rs.getString(1),   // MATRICULE
						rs.getString(2),   // NOM
						rs.getString(3),   // PRENOM
						rs.getString(4),   // LOGIN
						rs.getString(5),   // MDP
						rs.getString(6),   // ADRESSE
						rs.getString(7),   // CODEPOSTAL
						rs.getString(8),   // TELEPHONE
						rs.getString(9),   // DATEENTREE
						rs.getString(10),  // PRIME
						rs.getString(11),  // CODEUNIT
						rs.getString(12)); // NOMUNIT
			}
		} catch (Exception e) {
			System.out.println("erreur rechercher() pour le matricule " + matricule);
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unVisiteur;
	}

	/**
	 * Retourne tous les visiteurs sous forme de liste.
	 *
	 * @return la liste des visiteurs (vide si la requête échoue)
	 */
	public static ArrayList<Visiteur> retournerCollectionDesVisiteur() {
		ArrayList<Visiteur> collection = new ArrayList<Visiteur>();
		ResultSet rs = ConnexionMySql.execReqSelection("select MATRICULE from VISITEUR");
		if (rs == null) {
			return collection;
		}
		try {
			while (rs.next()) {
				collection.add(VisiteurDao.rechercher(rs.getString(1)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesVisiteur()");
		}
		return collection;
	}

	/**
	 * Retourne tous les visiteurs sous forme de dictionnaire.
	 *
	 * @return une table associant chaque matricule à son visiteur (vide si la
	 *         requête échoue)
	 */
	public static HashMap<String, Visiteur> retournerDictionnaireDesVisiteur() {
		HashMap<String, Visiteur> dico = new HashMap<String, Visiteur>();
		ResultSet rs = ConnexionMySql.execReqSelection("select MATRICULE from VISITEUR");
		if (rs == null) {
			return dico;
		}
		try {
			while (rs.next()) {
				String matricule = rs.getString(1);
				dico.put(matricule, VisiteurDao.rechercher(matricule));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDictionnaireDesVisiteur()");
		}
		return dico;
	}

	/**
	 * Insère un nouveau visiteur. La date doit déjà être au format
	 * aaaa-mm-jj (le service s'en charge) et la prime vide ou numérique. Le
	 * code postal n'est pas saisi dans le formulaire : il reste {@code NULL}.
	 *
	 * @param v le visiteur à enregistrer
	 * @return 1 si l'insertion a réussi, 0 sinon
	 */
	public static int creer(Visiteur v) {
		String prime = (v.getPrime() == null || v.getPrime().isEmpty()) ? "NULL" : v.getPrime();
		int nb = ConnexionMySql.execReqMaj(
				"insert into VISITEUR (MATRICULE, NOM, PRENOM, LOGIN, MDP, ADRESSE, TELEPHONE, DATEENTREE, PRIME, CODEUNIT, NOMUNIT) values ('"
				+ esc(v.getMatricule()) + "', '" + esc(v.getNom()) + "', '" + esc(v.getPrenom()) + "', '"
				+ esc(v.getLogin()) + "', '" + esc(v.getMdp()) + "', '" + esc(v.getAdresse()) + "', '"
				+ esc(v.getTelephone()) + "', '" + esc(v.getDateEntree()) + "', " + prime + ", '"
				+ esc(v.getCodeUnite()) + "', '" + esc(v.getNomUnite()) + "')");
		ConnexionMySql.fermerConnexionBd();
		return nb;
	}

	/**
	 * Vérifie un couple login / mot de passe (la casse est respectée).
	 *
	 * @param login identifiant saisi
	 * @param mdp   mot de passe saisi
	 * @return le visiteur correspondant, ou {@code null} si les identifiants
	 *         sont faux ou si la base est inaccessible
	 */
	public static Visiteur authentifier(String login, String mdp) {
		String matricule = null;
		ResultSet rs = ConnexionMySql.execReqSelection("select MATRICULE from VISITEUR where binary LOGIN = '"
				+ esc(login) + "' and binary MDP = '" + esc(mdp) + "'");
		if (rs == null) {
			return null;
		}
		try {
			if (rs.next()) {
				matricule = rs.getString(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return matricule == null ? null : rechercher(matricule);
	}
}