package gsb.modele;

/**
 * Médecin visité par les visiteurs médicaux (table {@code MEDECIN}).
 */
public class Medecin {

	/** Code du médecin (clé primaire, ex. m001). */
	protected String codeMed;
	/** Nom de famille. */
	protected String nom;
	/** Prénom. */
	protected String prenom;
	/** Adresse postale (rue). */
	protected String adresse;
	/** Localité d'exercice (code postal et ville). */
	protected Localite laLocalite;
	/** Numéro de téléphone. */
	protected String telephone;
	/** Potentiel du médecin. */
	protected String potentiel;
	/** Spécialité complémentaire. */
	protected String specialite;

	/**
	 * Construit un médecin à partir de toutes ses données.
	 *
	 * @param codeMed    code du médecin
	 * @param nom        nom de famille
	 * @param prenom     prénom
	 * @param adresse    adresse postale
	 * @param laLocalite localité d'exercice
	 * @param telephone  numéro de téléphone
	 * @param potentiel  potentiel
	 * @param specialite spécialité
	 */
	public Medecin(String codeMed, String nom, String prenom, String adresse, Localite laLocalite,
			String telephone, String potentiel, String specialite) {
		this.codeMed = codeMed;
		this.nom = nom;
		this.prenom = prenom;
		this.adresse = adresse;
		this.laLocalite = laLocalite;
		this.telephone = telephone;
		this.potentiel = potentiel;
		this.specialite = specialite;
	}

	/**
	 * Constructeur vide généré automatiquement : il ne renseigne rien.
	 *
	 * @param string non utilisé
	 * @deprecated stub, à ne pas utiliser
	 */
	@Deprecated
	public Medecin(String string) {
	}

	/** @return le code du médecin */
	public String getCodeMed() {
		return codeMed;
	}

	/** @param codeMed le nouveau code */
	public void setCodeMed(String codeMed) {
		this.codeMed = codeMed;
	}

	/** @return le nom de famille */
	public String getNom() {
		return nom;
	}

	/** @param nom le nouveau nom */
	public void setNom(String nom) {
		this.nom = nom;
	}

	/** @return le prénom */
	public String getPrenom() {
		return prenom;
	}

	/** @param prenom le nouveau prénom */
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	/** @return l'adresse postale */
	public String getAdresse() {
		return adresse;
	}

	/** @param adresse la nouvelle adresse */
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	/** @return la localité d'exercice */
	public Localite getLaLocalite() {
		return laLocalite;
	}

	/** @param laLocalite la nouvelle localité */
	public void setLaLocalite(Localite laLocalite) {
		this.laLocalite = laLocalite;
	}

	/** @return le numéro de téléphone */
	public String getTelephone() {
		return telephone;
	}

	/** @param telephone le nouveau numéro de téléphone */
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	/** @return le potentiel */
	public String getPotentiel() {
		return potentiel;
	}

	/** @param potentiel le nouveau potentiel */
	public void setPotentiel(String potentiel) {
		this.potentiel = potentiel;
	}

	/** @return la spécialité */
	public String getSpecialite() {
		return specialite;
	}

	/** @param specialite la nouvelle spécialité */
	public void setSpecialite(String specialite) {
		this.specialite = specialite;
	}
}