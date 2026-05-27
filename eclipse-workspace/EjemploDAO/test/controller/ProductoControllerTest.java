package controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import dao.ProductoDAO;
import model.Producto;

class ProductoControllerTest {

    private ProductoDAOFake productoDAO;
    private ProductoController productoController;

    @BeforeEach
    void preparar() {
        productoDAO = new ProductoDAOFake();
        productoController = new ProductoController(productoDAO);
    }

    @Test
    void crearProductoValidoInsertaProducto() {
        boolean resultado = productoController.crearProducto(
                "Arcade Stick",
                "Mando arcade compatible con PC",
                59.99,
                10,
                1,
                2
        );

        assertTrue(resultado);
        assertEquals(1, productoDAO.insertados);
        assertEquals("Arcade Stick", productoDAO.ultimoProducto.getNombre());
        assertEquals(59.99, productoDAO.ultimoProducto.getPrecio());
    }

    @Test
    void crearProductoConPrecioNegativoNoInsertaProducto() {
        boolean resultado = productoController.crearProducto(
                "Arcade Stick",
                "Mando arcade compatible con PC",
                -1,
                10,
                1,
                2
        );

        assertFalse(resultado);
        assertEquals(0, productoDAO.insertados);
    }

    @Test
    void crearProductoConStockNegativoNoInsertaProducto() {
        boolean resultado = productoController.crearProducto(
                "Arcade Stick",
                "Mando arcade compatible con PC",
                59.99,
                -1,
                1,
                2
        );

        assertFalse(resultado);
        assertEquals(0, productoDAO.insertados);
    }

    @Test
    void crearProductoSinNombreNoInsertaProducto() {
        boolean resultado = productoController.crearProducto(
                " ",
                "Mando arcade compatible con PC",
                59.99,
                10,
                1,
                2
        );

        assertFalse(resultado);
        assertEquals(0, productoDAO.insertados);
    }

    @Test
    void actualizarProductoValidoActualizaProducto() {
        boolean resultado = productoController.actualizarProducto(
                5,
                "Maquina Arcade",
                "Mueble arcade completo",
                799.99,
                3,
                1,
                2
        );

        assertTrue(resultado);
        assertEquals(1, productoDAO.actualizados);
        assertEquals(5, productoDAO.ultimoProducto.getIdProducto());
        assertEquals("Maquina Arcade", productoDAO.ultimoProducto.getNombre());
    }

    @Test
    void actualizarProductoConIdCeroNoActualizaProducto() {
        boolean resultado = productoController.actualizarProducto(
                0,
                "Maquina Arcade",
                "Mueble arcade completo",
                799.99,
                3,
                1,
                2
        );

        assertFalse(resultado);
        assertEquals(0, productoDAO.actualizados);
    }

    @Test
    void eliminarProductoValidoEliminaProducto() {
        boolean resultado = productoController.eliminarProducto(8);

        assertTrue(resultado);
        assertEquals(1, productoDAO.eliminados);
        assertEquals(8, productoDAO.ultimoIdEliminado);
    }

    @Test
    void eliminarProductoConIdNegativoNoEliminaProducto() {
        boolean resultado = productoController.eliminarProducto(-8);

        assertFalse(resultado);
        assertEquals(0, productoDAO.eliminados);
    }

    private static class ProductoDAOFake extends ProductoDAO {

        private int insertados;
        private int actualizados;
        private int eliminados;
        private int ultimoIdEliminado;
        private Producto ultimoProducto;

        @Override
        public void insertarProducto(Producto producto) {
            insertados++;
            ultimoProducto = producto;
        }

        @Override
        public void actualizarProducto(Producto producto) {
            actualizados++;
            ultimoProducto = producto;
        }

        @Override
        public void eliminarProducto(int id) {
            eliminados++;
            ultimoIdEliminado = id;
        }
    }
}
