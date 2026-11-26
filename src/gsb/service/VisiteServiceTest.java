package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VisiteServiceTest {

	@Test
	void referenceObligatoire() {
		Exception e = assertThrows(Exception.class, () -> VisiteService.creerVisite("", "01/01/2026", "f21", "m001"));
		assertEquals("La référence est obligatoire.", e.getMessage());
	}

	@Test
	void referenceTropLongue() {
		assertThrows(Exception.class, () -> VisiteService.creerVisite("v00001", "01/01/2026", "f21", "m001"));
	}

	@Test
	void dateInvalide() {
		Exception e = assertThrows(Exception.class, () -> VisiteService.creerVisite("v9999", "31/02/2026", "f21", "m001"));
		assertEquals("La date doit être au format jj/mm/aaaa.", e.getMessage());
	}

	@Test
	void conversionDate() throws Exception {
		assertEquals("2026-11-25", VisiteService.convertirDate("25/11/2026"));
	}

	@Test
	void quantiteInvalide() {
		Exception e = assertThrows(Exception.class, () -> VisiteService.mettreAJourVisite("v0001", "ok", "3MYC7", "abc", "", ""));
		assertEquals("La quantité du médicament 1 doit être un entier supérieur à 0.", e.getMessage());
	}

	@Test
	void quantiteNegative() {
		assertThrows(Exception.class, () -> VisiteService.mettreAJourVisite("v0001", "ok", "3MYC7", "-2", "", ""));
	}

	@Test
	void memeMedicamentRefuse() {
		Exception e = assertThrows(Exception.class, () -> VisiteService.mettreAJourVisite("v0001", "ok", "3MYC7", "1", "3MYC7", "1"));
		assertEquals("Les deux médicaments doivent être différents.", e.getMessage());
	}

	@Test
	void commentaireTropLong() {
		String trop = "x".repeat(101);
		assertThrows(Exception.class, () -> VisiteService.mettreAJourVisite("v0001", trop, "", "", "", ""));
	}
}