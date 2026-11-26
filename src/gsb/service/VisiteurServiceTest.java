package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VisiteurServiceTest {

	private void ajouter(String matricule, String mdp, String date, String prime, String codeUnite)
			throws Exception {
		VisiteurService.ajouterVisiteur(matricule, "Dupont", "Jean", "jdupont", mdp, "0600000000",
				"1 rue A", date, prime, codeUnite, "SWISS");
	}

	@Test
	void matriculeObligatoire() {
		Exception e = assertThrows(Exception.class, () -> ajouter("", "motdepasse", "01/01/2020", "", "SW"));
		assertEquals("Le matricule est obligatoire.", e.getMessage());
	}

	@Test
	void matriculeTropLong() {
		assertThrows(Exception.class, () -> ajouter("abcde", "motdepasse", "01/01/2020", "", "SW"));
	}

	@Test
	void motDePasseTropCourt() {
		Exception e = assertThrows(Exception.class, () -> ajouter("z99", "court", "01/01/2020", "", "SW"));
		assertEquals("Le mot de passe doit contenir au moins 8 caractères.", e.getMessage());
	}

	@Test
	void dateInvalide() {
		Exception e = assertThrows(Exception.class, () -> ajouter("z99", "motdepasse", "31/02/2020", "", "SW"));
		assertEquals("La date d'entrée doit être au format jj/mm/aaaa.", e.getMessage());
	}

	@Test
	void primeInvalide() {
		Exception e = assertThrows(Exception.class, () -> ajouter("z99", "motdepasse", "01/01/2020", "abc", "SW"));
		assertEquals("La prime doit être un nombre positif.", e.getMessage());
	}

	@Test
	void codeUniteObligatoire() {
		assertThrows(Exception.class, () -> ajouter("z99", "motdepasse", "01/01/2020", "", ""));
	}
}