
package gsb.modele;

/**
 * TODO Pour changer le modèele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class Localite {
	protected String codePostal;
	protected String ville;
	/**
	 * @param codePostal
	 * @param ville
	 */
	public Localite(String codePostal, String ville) {
		this.codePostal = codePostal;
		this.ville = ville;
	}
	public Localite(String string) {
		// TODO Stub du constructeur généré automatiquement
	}
	/**
	 * @return Renvoie codePostal.
	 */
	public String getCodePostal() {
		return codePostal;
	}
	/**
	 * @param codePostal codePostal à définir.
	 */
	public void setCodePostal(String codePostal) {
		this.codePostal = codePostal;
	}
	/**
	 * @return Renvoie ville.
	 */
	public String getVille() {
		return ville;
	}
	/**
	 * @param ville ville à définir.
	 */
	public void setVille(String ville) {
		this.ville = ville;
	}
	public char[] getNom() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
	public char[] getPrenom() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
	public char[] getAdresse() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
	public Localite getLaLocalite() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
	public char[] getTelephone() {
		// TODO Stub de la méthode généré automatiquement
		return null;

}
	public char[] getPotentiel() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
	public char[] getSpecialite() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
}
