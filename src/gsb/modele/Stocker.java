package gsb.modele;

/**
 * Stock d'un médicament (échantillons) pour un visiteur.
 */
public class Stocker {
	private String matricule;
	private String depotLegal;
	private String nomMedicament;
	private int quantite;

	public Stocker(String matricule, String depotLegal, String nomMedicament, int quantite) {
		this.matricule = matricule;
		this.depotLegal = depotLegal;
		this.nomMedicament = nomMedicament;
		this.quantite = quantite;
	}

	public String getMatricule() { return matricule; }
	public String getDepotLegal() { return depotLegal; }
	public String getNomMedicament() { return nomMedicament; }
	public int getQuantite() { return quantite; }
}