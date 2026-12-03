package gsb.utils;

import java.text.SimpleDateFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class ValidationUtils {
	/**
	 * Méthodes utilitaires de contrôle du format des saisies : e-mail, téléphone,
	 * code postal, date et entier. La classe ne peut pas être instanciée.
	 */

    private ValidationUtils() {

    }
    
    /**
     * Vérifie le format d'une adresse e-mail.
     *
     * @param email adresse à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un numéro de téléphone français : 10 chiffres commençant par 0,
     * séparés ou non par un espace, un point ou un tiret.
     *
     * @param telephone numéro à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un code postal (5 chiffres).
     *
     * @param codePostal code à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie qu'une chaîne est une vraie date au format jj/mm/aaaa (le
     * 31/02/2026 est refusé).
     *
     * @param uneDate date à contrôler
     * @return {@code true} si la date est valide
     */
    /**
     * Vérifie qu'une chaîne représente un entier.
     *
     * @param email adresse à contrôler
     * @return {@code true} si le texte est un entier
     */

    public static boolean isEmailValide(String email) {
    	Pattern p = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,4}$");
    	Matcher m = p.matcher(email.toUpperCase());
    	return m.matches();
    }
    
    /**
     * Vérifie le format d'une adresse e-mail.
     *
     * @param email adresse à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un numéro de téléphone français : 10 chiffres commençant par 0,
     * séparés ou non par un espace, un point ou un tiret.
     *
     * @param telephone numéro à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un code postal (5 chiffres).
     *
     * @param codePostal code à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie qu'une chaîne est une vraie date au format jj/mm/aaaa (le
     * 31/02/2026 est refusé).
     *
     * @param uneDate date à contrôler
     * @return {@code true} si la date est valide
     */
    /**
     * Vérifie qu'une chaîne représente un entier.
     *
     * @param telephone numéro à contrôler
     * @return {@code true} si le texte est un entier
     */

    public static boolean isTelephoneValide(String telephone) {
    	// num�ro de telephone sous la forme XXXXXXXXXX ou XX XX XX XX XX ou XX-XX-XX-XX-XX ou XX.XX.XX.XX.XX
    	Pattern p = Pattern.compile("^0[1-9]([-. ]?[0-9]{2}){4}$");
    	Matcher m = p.matcher(telephone.toUpperCase());
    	return m.matches();
    }
    
    /**
     * Vérifie le format d'une adresse e-mail.
     *
     * @param email adresse à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un numéro de téléphone français : 10 chiffres commençant par 0,
     * séparés ou non par un espace, un point ou un tiret.
     *
     * @param telephone numéro à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un code postal (5 chiffres).
     *
     * @param codePostal code à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie qu'une chaîne est une vraie date au format jj/mm/aaaa (le
     * 31/02/2026 est refusé).
     *
     * @param uneDate date à contrôler
     * @return {@code true} si la date est valide
     */
    /**
     * Vérifie qu'une chaîne représente un entier.
     *
     * @param codePostal code à contrôler
     * @return {@code true} si le texte est un entier
     */
    
    public static boolean isCodePostalValide(String codePostal) {
    	Pattern p = Pattern.compile("^([0-9]{5})$");
    	Matcher m = p.matcher(codePostal.toUpperCase());
    	return m.matches();
    }
    
    /**
     * Vérifie le format d'une adresse e-mail.
     *
     * @param email adresse à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un numéro de téléphone français : 10 chiffres commençant par 0,
     * séparés ou non par un espace, un point ou un tiret.
     *
     * @param telephone numéro à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un code postal (5 chiffres).
     *
     * @param codePostal code à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie qu'une chaîne est une vraie date au format jj/mm/aaaa (le
     * 31/02/2026 est refusé).
     *
     * @param uneDate date à contrôler
     * @return {@code true} si la date est valide
     */
    /**
     * Vérifie qu'une chaîne représente un entier.
     *
     * @param uneDate date à contrôler
     * @return {@code true} si le texte est un entier
     */
    
    public static boolean isDateValide(String uneDate) {
    	boolean resultat = false;
    	 try {
    		 SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    		 sdf.setLenient(false);
    		 sdf.parse(uneDate);
    		 resultat = true;
    		 } catch (Exception e) {
    			 resultat = false;
    		 }
    	return resultat;
    }
    
    /**
     * Vérifie le format d'une adresse e-mail.
     *
     * @param email adresse à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un numéro de téléphone français : 10 chiffres commençant par 0,
     * séparés ou non par un espace, un point ou un tiret.
     *
     * @param telephone numéro à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie un code postal (5 chiffres).
     *
     * @param codePostal code à contrôler
     * @return {@code true} si le format est valide
     */
    /**
     * Vérifie qu'une chaîne est une vraie date au format jj/mm/aaaa (le
     * 31/02/2026 est refusé).
     *
     * @param uneDate date à contrôler
     * @return {@code true} si la date est valide
     */
    /**
     * Vérifie qu'une chaîne représente un entier.
     *
     * @param chaine texte à contrôler
     * @return {@code true} si le texte est un entier
     */
    
    public boolean estUnEntier(String chaine) {
		try {
			Integer.parseInt(chaine);
		} catch (NumberFormatException e){
			return false;
		}
 
		return true;
	}
    
}
