package gsb.modele;

/**
 * Visiteur médical de l'entreprise GSB (table {@code VISITEUR}).
 * <p>
 * Un visiteur est identifié par son matricule. Il possède un login et un mot
 * de passe qui servent à l'authentification, et il est rattaché à une unité
 * de travail (code et nom). Toutes les valeurs sont conservées sous forme de
 * chaînes, telles qu'elles sont lues en base.
 */
public class Visiteur {

	/** Matricule du visiteur (clé primaire, 4 caractères). */
	protected String matricule;
	/** Nom de famille. */
	protected String nom;
	/** Prénom. */
	protected String prenom;
	/** Identifiant de connexion à l'application. */
	protected String login;
	/** Mot de passe (stocké en clair dans la base actuelle). */
	protected String mdp;
	/** Adresse postale (rue). */
	protected String adresse;
	/** Code postal de la localité (peut être {@code null}). */
	protected String codePostal;
	/** Numéro de téléphone. */
	protected String telephone;
	/** Date d'entrée dans l'entreprise, au format aaaa-mm-jj. */
	protected String dateEntree;
	/** Prime, sous forme de nombre entier (vide si aucune). */
	protected String prime;
	/** Code de l'unité de rattachement. */
	protected String codeUnite;
	/** Nom de l'unité de rattachement. */
	protected String nomUnite;

	/**
	 * Construit un visiteur à partir de toutes ses données.
	 *
	 * @param matricule  matricule (4 caractères)
	 * @param nom        nom de famille
	 * @param prenom     prénom
	 * @param login      identifiant de connexion
	 * @param mdp        mot de passe
	 * @param adresse    adresse postale
	 * @param codePostal code postal de la localité, ou {@code null}
	 * @param telephone  numéro de téléphone
	 * @param dateEntree date d'entrée au format aaaa-mm-jj
	 * @param prime      prime (entier sous forme de texte, ou vide)
	 * @param codeUnite  code de l'unité
	 * @param nomUnite   nom de l'unité
	 */
	public Visiteur(String matricule, String nom, String prenom, String login, String mdp, String adresse,
			String codePostal, String telephone, String dateEntree, String prime, String codeUnite,
			String nomUnite) {
		this.matricule = matricule;
		this.nom = nom;
		this.prenom = prenom;
		this.login = login;
		this.mdp = mdp;
		this.adresse = adresse;
		this.codePostal = codePostal;
		this.telephone = telephone;
		this.dateEntree = dateEntree;
		this.prime = prime;
		this.codeUnite = codeUnite;
		this.nomUnite = nomUnite;
	}

	/** @return le matricule du visiteur */
	public String getMatricule() { return matricule; }
	/** @param matricule le nouveau matricule */
	public void setMatricule(String matricule) { this.matricule = matricule; }

	/** @return le nom de famille */
	public String getNom() { return nom; }
	/** @param nom le nouveau nom de famille */
	public void setNom(String nom) { this.nom = nom; }

	/** @return le prénom */
	public String getPrenom() { return prenom; }
	/** @param prenom le nouveau prénom */
	public void setPrenom(String prenom) { this.prenom = prenom; }

	/** @return le login de connexion */
	public String getLogin() { return login; }
	/** @param login le nouveau login */
	public void setLogin(String login) { this.login = login; }

	/** @return le mot de passe */
	public String getMdp() { return mdp; }
	/** @param mdp le nouveau mot de passe */
	public void setMdp(String mdp) { this.mdp = mdp; }

	/** @return l'adresse postale */
	public String getAdresse() { return adresse; }
	/** @param adresse la nouvelle adresse */
	public void setAdresse(String adresse) { this.adresse = adresse; }

	/** @return le code postal, ou {@code null} s'il n'est pas renseigné */
	public String getCodePostal() { return codePostal; }
	/** @param codePostal le nouveau code postal */
	public void setCodePostal(String codePostal) { this.codePostal = codePostal; }

	/** @return le numéro de téléphone */
	public String getTelephone() { return telephone; }
	/** @param telephone le nouveau numéro de téléphone */
	public void setTelephone(String telephone) { this.telephone = telephone; }

	/** @return la date d'entrée au format aaaa-mm-jj */
	public String getDateEntree() { return dateEntree; }
	/** @param dateEntree la nouvelle date d'entrée (aaaa-mm-jj) */
	public void setDateEntree(String dateEntree) { this.dateEntree = dateEntree; }

	/** @return la prime (texte numérique, éventuellement vide) */
	public String getPrime() { return prime; }
	/** @param prime la nouvelle prime */
	public void setPrime(String prime) { this.prime = prime; }

	/** @return le code de l'unité */
	public String getCodeUnite() { return codeUnite; }
	/** @param codeUnite le nouveau code d'unité */
	public void setCodeUnite(String codeUnite) { this.codeUnite = codeUnite; }

	/** @return le nom de l'unité */
	public String getNomUnite() { return nomUnite; }
	/** @param nomUnite le nouveau nom d'unité */
	public void setNomUnite(String nomUnite) { this.nomUnite = nomUnite; }
}