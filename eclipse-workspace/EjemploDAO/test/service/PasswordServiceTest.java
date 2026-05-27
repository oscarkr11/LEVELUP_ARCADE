package service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordServiceTest {

    @Test
    void generarHashNoGuardaPasswordEnTextoPlano() {
        String hash = PasswordService.generarHash("admin123");

        assertNotEquals("admin123", hash);
        assertTrue(PasswordService.esHashSeguro(hash));
    }

    @Test
    void verificarPasswordCorrectaDevuelveTrue() {
        String hash = PasswordService.generarHash("admin123");

        assertTrue(PasswordService.verificarPassword("admin123", hash));
    }

    @Test
    void verificarPasswordIncorrectaDevuelveFalse() {
        String hash = PasswordService.generarHash("admin123");

        assertFalse(PasswordService.verificarPassword("otraPassword", hash));
    }

    @Test
    void verificarPasswordAntiguaEnTextoPlanoPermiteMigracion() {
        assertTrue(PasswordService.verificarPassword("empleado123", "empleado123"));
    }
}
