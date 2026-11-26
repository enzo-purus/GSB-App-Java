package gsb.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AuthServiceTest {

	@Test
	void loginObligatoire() {
		Exception e = assertThrows(Exception.class, () -> AuthService.authentifier("", "motdepasse"));
		assertEquals("Le login est obligatoire.", e.getMessage());
	}

	@Test
	void loginNull() {
		assertThrows(Exception.class, () -> AuthService.authentifier(null, "motdepasse"));
	}

	@Test
	void motDePasseObligatoire() {
		Exception e = assertThrows(Exception.class, () -> AuthService.authentifier("jdupont", ""));
		assertEquals("Le mot de passe est obligatoire.", e.getMessage());
	}
}