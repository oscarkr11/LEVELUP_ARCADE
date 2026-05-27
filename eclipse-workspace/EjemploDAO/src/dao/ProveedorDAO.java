package dao;

import model.Proveedor;
import utils.Logger;

import java.sql.*;

public class ProveedorDAO {

    // CREATE
    public void insertarProveedor(Proveedor proveedor) {

        String sql = "INSERT INTO proveedores " +
                "(nombre_empresa, contacto, telefono, email) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, proveedor.getNombreEmpresa());
            ps.setString(2, proveedor.getContacto());
            ps.setString(3, proveedor.getTelefono());
            ps.setString(4, proveedor.getEmail());

            ps.executeUpdate();

            Logger.log("Proveedor insertado");

        } catch (SQLException e) {

            Logger.log("Error insertando proveedor");
        }
    }

    // READ
    public void listarProveedores() {

        String sql = "SELECT * FROM proveedores";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_proveedor") + " - " +
                        rs.getString("nombre_empresa")
                );
            }

        } catch (SQLException e) {

            Logger.log("Error listando proveedores");
        }
    }

    // UPDATE
    public void actualizarProveedor(Proveedor proveedor) {

        String sql = "UPDATE proveedores SET " +
                "nombre_empresa=?, contacto=?, telefono=?, email=? " +
                "WHERE id_proveedor=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, proveedor.getNombreEmpresa());
            ps.setString(2, proveedor.getContacto());
            ps.setString(3, proveedor.getTelefono());
            ps.setString(4, proveedor.getEmail());
            ps.setInt(5, proveedor.getIdProveedor());

            ps.executeUpdate();

            Logger.log("Proveedor actualizado");

        } catch (SQLException e) {

            Logger.log("Error actualizando proveedor");
        }
    }

    // DELETE
    public void eliminarProveedor(int id) {

        String sql =
                "DELETE FROM proveedores WHERE id_proveedor=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            Logger.log("Proveedor eliminado");

        } catch (SQLException e) {

            Logger.log("Error eliminando proveedor");
        }
    }
}
