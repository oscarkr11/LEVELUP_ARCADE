package dao;

import model.Producto;
import utils.Logger;

import java.sql.*;

public class ProductoDAO {

    // CREATE
    public void insertarProducto(Producto producto) {

        String sql = "INSERT INTO productos " +
                "(nombre, descripcion, precio, stock, categoria_id, proveedor_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getCategoriaId());
            ps.setInt(6, producto.getProveedorId());

            ps.executeUpdate();

            Logger.log("Producto insertado");

        } catch (SQLException e) {

            Logger.log("Error insertando producto");
        }
    }

    // READ
    public void listarProductos() {

        String sql = "SELECT * FROM productos";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_producto") + " - " +
                        rs.getString("nombre") + " - " +
                        rs.getDouble("precio") + "€"
                );
            }

        } catch (SQLException e) {

            Logger.log("Error listando productos");
        }
    }

    // UPDATE
    public void actualizarProducto(Producto producto) {

        String sql = "UPDATE productos SET " +
                "nombre=?, descripcion=?, precio=?, stock=?, " +
                "categoria_id=?, proveedor_id=? " +
                "WHERE id_producto=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getCategoriaId());
            ps.setInt(6, producto.getProveedorId());
            ps.setInt(7, producto.getIdProducto());

            ps.executeUpdate();

            Logger.log("Producto actualizado");

        } catch (SQLException e) {

            Logger.log("Error actualizando producto");
        }
    }

    // DELETE
    public void eliminarProducto(int id) {

        String sql =
                "DELETE FROM productos WHERE id_producto=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            Logger.log("Producto eliminado");

        } catch (SQLException e) {

            Logger.log("Error eliminando producto");
        }
    }
}