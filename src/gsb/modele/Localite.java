package gsb.modele;

/**
 * Localité (table {@code LOCALITE}) : un code postal et sa ville.
 */
public class Localite {

	/** Code postal (clé primaire, 5 chiffres). */
	protected String codePostal;
	/** Nom de la ville. */
	protected String ville;

	/**
	 * Construit une localité.
	 *
	 * @param codePostal code postal
	 * @param ville      nom de la ville
	 */
	public Localite(String codePostal, String ville) {
		this.codePostal = codePostal;
		this.ville = ville;
	}

	/**
	 * Constructeur vide généré automatiquement : il ne renseigne rien.
	 *
	 * @param string non utilisé
	 * @deprecated stub, à ne pas utiliser
	 */
	@Deprecated
	public Localite(String string) {
	}

	/**
	 * Retourne le code postal.
	 *
	 * @return le code postal
	 */
	public String getCodePostal() {
		return codePostal;
	}

	/** @param codePostal le nouveau code postal */
	public void setCodePostal(String codePostal) {
		this.codePostal = codePostal;
	}

	/** @return le nom de la ville */
	public String getVille() {
		return ville;
	}

	/** @param ville le nouveau nom de ville */
	public void setVille(String ville) {
		this.ville = ville;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public char[] getNom() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public char[] getPrenom() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public char[] getAdresse() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public Localite getLaLocalite() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public char[] getTelephone() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public char[] getPotentiel() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public char[] getSpecialite() {
		return null;
	}
}