package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class StockerServiceTest {

	@Test
	void quantiteNonNumeriqueRefusee() {
		Exception e = assertThrows(Exception.class,
				() -> StockerService.ajouterEchantillons("a131", "3MYC7", "abc"));
		assertEquals("La quantité doit être un nombre entier.", e.getMessage());
	}

	@Test
	void quantiteNegativeRefusee() {
		Exception e = assertThrows(Exception.class,
				() -> StockerService.ajouterEchantillons("a131", "3MYC7", "-3"));
		assertEquals("La quantité doit être supérieure à 0.", e.getMessage());
	}

	@Test
	void visiteurObligatoire() {
		assertThrows(Exception.class,
				() -> StockerService.ajouterEchantillons("", "3MYC7", "5"));
	}
}