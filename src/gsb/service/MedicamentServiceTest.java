package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MedicamentServiceTest {

	@Test
	void rechercheDepotLegalNullRenvoieNull() {
		assertNull(MedicamentService.rechercherMedicament(null));
	}
}