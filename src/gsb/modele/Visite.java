package gsb.modele;

/**
 * Visite d'un visiteur médical chez un médecin (table VISITE).
 */
public class Visite {
	private String reference;
	private String dateVisite; // format aaaa-mm-jj (comme en base)
	private String commentaire;
	private String matricule;
	private String codeMed;
	private String medOffert1;
	private int quantiteMed1;
	private String medOffert2;
	private int quantiteMed2;

	public Visite(String reference, String dateVisite, String commentaire, String matricule, String codeMed,
			String medOffert1, int quantiteMed1, String medOffert2, int quantiteMed2) {
		this.reference = reference;
		this.dateVisite = dateVisite;
		this.commentaire = commentaire;
		this.matricule = matricule;
		this.codeMed = codeMed;
		this.medOffert1 = medOffert1;
		this.quantiteMed1 = quantiteMed1;
		this.medOffert2 = medOffert2;
		this.quantiteMed2 = quantiteMed2;
	}

	public String getReference() { return reference; }
	public String getDateVisite() { return dateVisite; }
	public String getCommentaire() { return commentaire; }
	public String getMatricule() { return matricule; }
	public String getCodeMed() { return codeMed; }
	public String getMedOffert1() { return medOffert1; }
	public int getQuantiteMed1() { return quantiteMed1; }
	public String getMedOffert2() { return medOffert2; }
	public int getQuantiteMed2() { return quantiteMed2; }
}