package gsb.service;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

/**
 * Authentification des utilisateurs de l'application : contrôle la saisie du
 * login et du mot de passe, puis vérifie le couple dans la table
 * {@code VISITEUR}.
 */
public class AuthService {

	/**
	 * Authentifie un utilisateur.
	 *
	 * @param login identifiant saisi (les espaces autour sont ignorés)
	 * @param mdp   mot de passe saisi
	 * @return le visiteur connecté
	 * @throws Exception avec un message clair si le login ou le mot de passe est
	 *                   vide, ou si le couple est incorrect (ou la base
	 *                   inaccessible)
	 */
	public static Visiteur authentifier(String login, String mdp) throws Exception {
		if (login == null || login.trim().isEmpty()) {
			throw new Exception("Le login est obligatoire.");
		}
		if (mdp == null || mdp.isEmpty()) {
			throw new Exception("Le mot de passe est obligatoire.");
		}
		Visiteur v = VisiteurDao.authentifier(login.trim(), mdp);
		if (v == null) {
			throw new Exception("Login ou mot de passe incorrect.");
		}
		return v;
	}
}