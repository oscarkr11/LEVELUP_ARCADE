package service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProductoValidatorTest {

    @Test
    void productoConDatosCorrectosEsValido() {
        assertTrue(ProductoValidator.esProductoValido("Pinball", 1200, 2, 1, 1));
    }

    @Test
    void productoConPrecioCeroEsValido() {
        assertTrue(ProductoValidator.esProductoValido("Promocion", 0, 1, 1, 1));
    }

    @Test
    void productoConStockCeroEsValido() {
        assertTrue(ProductoValidator.esProductoValido("Ultima unidad", 20, 0, 1, 1));
    }

    @Test
    void productoConNombreVacioNoEsValido() {
        assertFalse(ProductoValidator.esProductoValido("", 20, 5, 1, 1));
    }

    @Test
    void productoConCategoriaCeroNoEsValido() {
        assertFalse(ProductoValidator.esProductoValido("Joystick", 20, 5, 0, 1));
    }

    @Test
    void productoConProveedorCeroNoEsValido() {
        assertFalse(ProductoValidator.esProductoValido("Joystick", 20, 5, 1, 0));
    }
}
