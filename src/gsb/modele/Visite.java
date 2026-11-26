package gsb.modele;

import javax.xml.crypto.Data;

public class Visite {
	protected String Reference;
	protected Data Date;
	protected String Commentaire;
	protected Medecin unMedecin;
	protected Visiteur unVisiteur;
	private int Attribut_6;

	public Visite(String Reference, Data Date, String Commentaire, Medecin unMedecin, Visiteur unVisiteur, int Attribut_6) {
		this.Reference = Reference;
		this.Date = Date;
		this.Commentaire = Commentaire;
		this.unMedecin = unMedecin;
		this.unVisiteur = unVisiteur;
		this.Attribut_6 = Attribut_6;
	}
	
	public Visite(String string, String string2, String string3, String string4, Localite uneLocalite, String string5,
			String string6, String string7) {
		// TODO Stub du constructeur généré automatiquement
	}

	public Visite(String string) {
		// TODO Stub du constructeur généré automatiquement
	}

	//Getters & Setters 
	public String getReference() {
		return Reference;
	}
	
	public void setReference(String reference) {
		this.Reference = reference;
	}
	
	public Data getDate() {
		return Date;
	}
	
	public void setDate(Data date) {
		this.Date = date;
	}
	
	public String getCommentaire() {
		return Commentaire;
	}
	
	public void setCommentaire(String commentaire) {
		this.Commentaire = commentaire;
	}
	
	public Medecin getUnMedecin() {
		return unMedecin;
	}
	
	public void setUnMedecin(Medecin unMedecin) {
		this.unMedecin = unMedecin;
	}
	
	public Visiteur getUnVisiteur() {
		return unVisiteur;
	}
	
	public void setUnVisiteur(Visiteur unVisiteur) {
		this.unVisiteur = unVisiteur;
	}
	
	public int getAttribut_6() {
		return Attribut_6;
	}
	
	public void setAttribut_6(int Attribut_6) {
		this.Attribut_6 = Attribut_6;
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

	public Object getLaLocalite() {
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
}
