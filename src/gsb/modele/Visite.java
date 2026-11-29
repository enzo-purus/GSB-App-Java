package gsb.modele;

/**
 * Visite d'un visiteur médical chez un médecin (table {@code VISITE}).
 * <p>
 * Une visite est d'abord planifiée (référence, date, visiteur, médecin), puis
 * complétée une fois effectuée avec un commentaire et jusqu'à deux
 * médicaments offerts.
 */
public class Visite {

	/** Référence de la visite (clé primaire, 5 caractères, ex. v0001). */
	private String reference;
	/** Date de la visite, au format aaaa-mm-jj (comme en base). */
	private String dateVisite;
	/** Commentaire du visiteur ({@code null} tant que la visite n'est pas faite). */
	private String commentaire;
	/** Matricule du visiteur qui effectue la visite. */
	private String matricule;
	/** Code du médecin visité. */
	private String codeMed;
	/** Dépôt légal du premier médicament offert ({@code null} si aucun). */
	private String medOffert1;
	/** Quantité offerte du premier médicament. */
	private int quantiteMed1;
	/** Dépôt légal du second médicament offert ({@code null} si aucun). */
	private String medOffert2;
	/** Quantité offerte du second médicament. */
	private int quantiteMed2;

	/**
	 * Construit une visite.
	 *
	 * @param reference    référence de la visite
	 * @param dateVisite   date au format aaaa-mm-jj
	 * @param commentaire  commentaire, ou {@code null}
	 * @param matricule    matricule du visiteur
	 * @param codeMed      code du médecin
	 * @param medOffert1   dépôt légal du 1er médicament offert, ou {@code null}
	 * @param quantiteMed1 quantité offerte du 1er médicament
	 * @param medOffert2   dépôt légal du 2e médicament offert, ou {@code null}
	 * @param quantiteMed2 quantité offerte du 2e médicament
	 */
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

	/** @return la référence de la visite */
	public String getReference() { return reference; }

	/** @return la date de la visite (aaaa-mm-jj) */
	public String getDateVisite() { return dateVisite; }

	/** @return le commentaire, ou {@code null} si la visite n'est pas faite */
	public String getCommentaire() { return commentaire; }

	/** @return le matricule du visiteur */
	public String getMatricule() { return matricule; }

	/** @return le code du médecin visité */
	public String getCodeMed() { return codeMed; }

	/** @return le dépôt légal du 1er médicament offert, ou {@code null} */
	public String getMedOffert1() { return medOffert1; }

	/** @return la quantité offerte du 1er médicament */
	public int getQuantiteMed1() { return quantiteMed1; }

	/** @return le dépôt légal du 2e médicament offert, ou {@code null} */
	public String getMedOffert2() { return medOffert2; }

	/** @return la quantité offerte du 2e médicament */
	public int getQuantiteMed2() { return quantiteMed2; }
}