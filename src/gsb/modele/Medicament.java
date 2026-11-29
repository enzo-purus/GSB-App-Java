package gsb.modele;

/**
 * Médicament (table {@code MEDICAMENT}) avec sa famille.
 * Les valeurs sont conservées sous forme de chaînes, telles que lues en base.
 */
public class Medicament {

	/** Dépôt légal (clé primaire). */
	protected String DepotLegal;
	/** Nom commercial. */
	protected String NomCommercial;
	/** Composition. */
	protected String Composition;
	/** Effets. */
	protected String Effets;
	/** Contre-indications. */
	protected String ContreIndication;
	/** Prix d'un échantillon. */
	protected String PrixEchantillon;
	/** Code de la famille. */
	protected String codeFamille;
	/** Libellé de la famille. */
	protected String libellefamille;

	/**
	 * Construit un médicament à partir de toutes ses données.
	 *
	 * @param depotLegal       dépôt légal
	 * @param nomCommercial    nom commercial
	 * @param composition      composition
	 * @param effets           effets
	 * @param contreIndication contre-indications
	 * @param prixEchantillon  prix d'un échantillon
	 * @param codeFamille      code de la famille
	 * @param libellefamille   libellé de la famille
	 */
	public Medicament(String depotLegal, String nomCommercial, String composition, String effets,
			String contreIndication, String prixEchantillon, String codeFamille, String libellefamille) {
		this.DepotLegal = depotLegal;
		this.NomCommercial = nomCommercial;
		this.Composition = composition;
		this.Effets = effets;
		this.ContreIndication = contreIndication;
		this.PrixEchantillon = prixEchantillon;
		this.codeFamille = codeFamille;
		this.libellefamille = libellefamille;
	}

	/**
	 * Constructeur vide généré automatiquement.
	 *
	 * @param string  non utilisé
	 * @param string2 non utilisé
	 * @param string3 non utilisé
	 * @param string4 non utilisé
	 * @param uneLocalite non utilisé
	 * @param string5 non utilisé
	 * @param string6 non utilisé
	 * @param string7 non utilisé
	 * @deprecated stub, à ne pas utiliser
	 */
	@Deprecated
	public Medicament(String string, String string2, String string3, String string4, Localite uneLocalite,
			String string5, String string6, String string7) {
	}

	/**
	 * Constructeur vide généré automatiquement.
	 *
	 * @param string non utilisé
	 * @deprecated stub, à ne pas utiliser
	 */
	@Deprecated
	public Medicament(String string) {
	}

	/**
	 * Constructeur vide généré automatiquement.
	 *
	 * @param depotLegal2       non utilisé
	 * @param nomCommercial2    non utilisé
	 * @param composition2      non utilisé
	 * @param effets2           non utilisé
	 * @param contreIndication2 non utilisé
	 * @param codeFamille2      non utilisé
	 * @param libelleFamille2   non utilisé
	 * @deprecated stub, à ne pas utiliser
	 */
	@Deprecated
	public Medicament(String depotLegal2, String nomCommercial2, String composition2, String effets2,
			String contreIndication2, String codeFamille2, String libelleFamille2) {
	}

	/** @return le dépôt légal */
	public String getDepotLegal() {
		return DepotLegal;
	}

	/** @param depotLegal le nouveau dépôt légal */
	public void setDepotLegal(String depotLegal) {
		this.DepotLegal = depotLegal;
	}

	/** @return le nom commercial */
	public String getNomCommercial() {
		return NomCommercial;
	}

	/** @param nomCommercial le nouveau nom commercial */
	public void setNomCommercial(String nomCommercial) {
		this.NomCommercial = nomCommercial;
	}

	/** @return la composition */
	public String getComposition() {
		return Composition;
	}

	/** @param composition la nouvelle composition */
	public void setComposition(String composition) {
		this.Composition = composition;
	}

	/** @return les effets */
	public String getEffets() {
		return Effets;
	}

	/** @param effets les nouveaux effets */
	public void setEffets(String effets) {
		this.Effets = effets;
	}

	/** @return les contre-indications */
	public String getContreIndication() {
		return ContreIndication;
	}

	/** @param contreIndication les nouvelles contre-indications */
	public void setContreIndication(String contreIndication) {
		this.ContreIndication = contreIndication;
	}

	/** @return le prix d'un échantillon */
	public String getPrixEchantillon() {
		return PrixEchantillon;
	}

	/** @param prixEchantillon le nouveau prix d'échantillon */
	public void setPrixEchantillon(String prixEchantillon) {
		this.PrixEchantillon = prixEchantillon;
	}

	/** @return le code de la famille */
	public String getCodeFamille() {
		return codeFamille;
	}

	/** @param codeFamille le nouveau code de famille */
	public void setCodeFamille(String codeFamille) {
		this.codeFamille = codeFamille;
	}

	/** @return le libellé de la famille */
	public String getLibellefamille() {
		return libellefamille;
	}

	/** @param libellefamille le nouveau libellé de famille */
	public void setLibellefamille(String libellefamille) {
		this.libellefamille = libellefamille;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public String getNom() {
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
	public char[] getCodePostal() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public char[] getVille() {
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

	/**
	 * @param indiceEnCours non utilisé
	 * @return toujours {@code null}
	 * @deprecated stub
	 */
	@Deprecated
	public static Medicament get(int indiceEnCours) {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public String getCode() {
		return null;
	}

	/** @return toujours {@code null} @deprecated stub */
	@Deprecated
	public String getFamille() {
		return null;
	}
}