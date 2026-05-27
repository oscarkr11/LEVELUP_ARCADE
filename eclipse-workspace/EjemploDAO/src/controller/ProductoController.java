package controller;

import dao.ProductoDAO;
import model.Producto;
import service.ProductoValidator;

public class ProductoController {

    private final ProductoDAO productoDAO;

    public ProductoController() {
        this(new ProductoDAO());
    }

    public ProductoController(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
    }

    public boolean crearProducto(String nombre,
                                 String descripcion,
                                 double precio,
                                 int stock,
                                 int categoriaId,
                                 int proveedorId) {

        if (!ProductoValidator.esProductoValido(nombre, precio, stock, categoriaId, proveedorId)) {
            System.out.println("Datos de producto invalidos");
            return false;
        }

        Producto producto = new Producto(
                nombre,
                descripcion,
                precio,
                stock,
                categoriaId,
                proveedorId
        );

        productoDAO.insertarProducto(producto);
        return true;
    }

    public boolean actualizarProducto(int idProducto,
                                      String nombre,
                                      String descripcion,
                                      double precio,
                                      int stock,
                                      int categoriaId,
                                      int proveedorId) {

        if (!ProductoValidator.esIdValido(idProducto)
                || !ProductoValidator.esProductoValido(nombre, precio, stock, categoriaId, proveedorId)) {
            System.out.println("Datos de producto invalidos");
            return false;
        }

        Producto producto = new Producto(
                nombre,
                descripcion,
                precio,
                stock,
                categoriaId,
                proveedorId
        );

        producto.setIdProducto(idProducto);
        productoDAO.actualizarProducto(producto);
        return true;
    }

    public boolean eliminarProducto(int idProducto) {

        if (!ProductoValidator.esIdValido(idProducto)) {
            System.out.println("ID de producto invalido");
            return false;
        }

        productoDAO.eliminarProducto(idProducto);
        return true;
    }
}
