package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LocaliteServiceTest {

	@Test
	void rechercheCodePostalNullRenvoieNull() {
		assertNull(LocaliteService.rechercherLocalite(null));
	}
}