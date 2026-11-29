package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MedicamentServiceTest {

	@Test
	void rechercheDepotLegalNullRenvoieNull() {
		assertNull(MedicamentService.rechercherMedicament(null));
	}
	
	@Test
	void depotLegalObligatoire() {
		Exception e = assertThrows(Exception.class,
				() -> MedicamentService.ajouterMedicament("", "Nom", "", "", "", "", ""));
		assertEquals("Le dépôt légal est obligatoire.", e.getMessage());
	}

	@Test
	void nomCommercialTropLong() {
		assertThrows(Exception.class,
				() -> MedicamentService.ajouterMedicament("ABC1", "x".repeat(26), "", "", "", "", ""));
	}
}