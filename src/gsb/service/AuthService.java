package gsb.service;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

/**
 * Authentification des utilisateurs de l'application.
 */
public class AuthService {

	/**
	 * @return le visiteur connecté
	 * @throws Exception message clair si la saisie est incomplète ou les identifiants faux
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