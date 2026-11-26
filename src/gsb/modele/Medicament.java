package gsb.modele;

public class Medicament {
	protected String DepotLegal;
	protected String NomCommercial;
	protected String Composition;
	protected String Effets;
	protected String ContreIndication;
	protected String PrixEchantillon;
	protected String codeFamille;
	protected String libellefamille;
	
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
	
	public Medicament(String string, String string2, String string3, String string4, Localite uneLocalite,
			String string5, String string6, String string7) {
		// TODO Stub du constructeur généré automatiquement
	}

	public Medicament(String string) {
		// TODO Stub du constructeur généré automatiquement
	}

	public Medicament(String depotLegal2, String nomCommercial2, String composition2, String effets2,
			String contreIndication2, String codeFamille2, String libelleFamille2) {
		// TODO Stub du constructeur généré automatiquement
	}

	//Getters & Setters
	public String getDepotLegal() {
		return DepotLegal;
	}
	
	public void setDepotLegal(String depotLegal) {
		this.DepotLegal = depotLegal;
	}
	
	//NomCommercial
	public String getNomCommercial() {
		return DepotLegal;
	}
	
	public void setNomCommercial(String nomCommercial) {
		this.NomCommercial= nomCommercial;
	}
	
	//Composition
	public String getComposition() {
		return Composition;
	}
	
	public void setComposition(String composition) {
		this.Composition= composition;
	}
	
	//EffetS
	public String getEffets() {
		return Effets;
	}
	
	public void setEffets(String effets) {
		this.Effets = effets;
	}
	
	//ContreIndication
	public String getContreIndication() {
		return ContreIndication;
	}
	
	public void setContreIndication(String contreIndication) {
		this.ContreIndication = contreIndication;
	}
	
	//PrixEchantillon
	public String getPrixEchantillon() {
		return PrixEchantillon;
	}
	
	public void setPrixEchantillon(String prixEchantillon) {
		this.PrixEchantillon = prixEchantillon;
	}
	
	//codeFamille
	public String getCodeFamille() {
		return codeFamille;
	}
	
	public void setCodeFamille(String codeFamille) {
		this.codeFamille = codeFamille;
	}
	
	//libelleFamille
	public String getLibellefamille() {
		return libellefamille;
	}
	
	public void setLibellefamille(String libellefamille) {
		this.libellefamille = libellefamille;
	}

	
	
	public String getNom() {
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

	public char[] getCodePostal() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

	public char[] getVille() {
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

	public static Medicament get(int indiceEnCours) {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

	public String getCode() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

	public String getFamille() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}
}
