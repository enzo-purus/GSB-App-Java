package gsb.modele;

/**
 * Stock d'échantillons d'un médicament pour un visiteur (table {@code STOCK}).
 * <p>
 * Chaque instance associe un visiteur, un médicament (identifié par son dépôt
 * légal, avec son nom commercial) et la quantité d'échantillons détenue.
 */
public class Stocker {

	/** Matricule du visiteur qui détient le stock. */
	private String matricule;
	/** Dépôt légal du médicament. */
	private String depotLegal;
	/** Nom commercial du médicament. */
	private String nomMedicament;
	/** Quantité d'échantillons en stock. */
	private int quantite;

	/**
	 * Construit une ligne de stock.
	 *
	 * @param matricule     matricule du visiteur
	 * @param depotLegal    dépôt légal du médicament
	 * @param nomMedicament nom commercial du médicament
	 * @param quantite      quantité d'échantillons en stock
	 */
	public Stocker(String matricule, String depotLegal, String nomMedicament, int quantite) {
		this.matricule = matricule;
		this.depotLegal = depotLegal;
		this.nomMedicament = nomMedicament;
		this.quantite = quantite;
	}

	/** @return le matricule du visiteur */
	public String getMatricule() { return matricule; }

	/** @return le dépôt légal du médicament */
	public String getDepotLegal() { return depotLegal; }

	/** @return le nom commercial du médicament */
	public String getNomMedicament() { return nomMedicament; }

	/** @return la quantité d'échantillons en stock */
	public int getQuantite() { return quantite; }
}