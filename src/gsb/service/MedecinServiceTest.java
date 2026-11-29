package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MedecinServiceTest {

	@Test
	void rechercheCodeNullRenvoieNull() {
		assertNull(MedecinService.rechercherMedecin(null));
	}
}