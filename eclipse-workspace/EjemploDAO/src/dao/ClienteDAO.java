package dao;

import model.Cliente;
import utils.Logger;

import java.sql.*;

public class ClienteDAO {

    // CREATE
    public void insertarCliente(Cliente cliente) {

        String sql = "INSERT INTO clientes " +
                "(nombre, email, telefono, direccion) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getDireccion());

            ps.executeUpdate();

            Logger.log("Cliente insertado");

        } catch (SQLException e) {

            Logger.log("Error insertando cliente");
        }
    }

    // READ
    public void listarClientes() {

        String sql = "SELECT * FROM clientes";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_cliente") + " - " +
                        rs.getString("nombre")
                );
            }

        } catch (SQLException e) {

            Logger.log("Error listando clientes");
        }
    }

    // UPDATE
    public void actualizarCliente(Cliente cliente) {

        String sql = "UPDATE clientes SET " +
                "nombre=?, email=?, telefono=?, direccion=? " +
                "WHERE id_cliente=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getDireccion());
            ps.setInt(5, cliente.getIdCliente());

            ps.executeUpdate();

            Logger.log("Cliente actualizado");

        } catch (SQLException e) {

            Logger.log("Error actualizando cliente");
        }
    }

    // DELETE
    public void eliminarCliente(int id) {

        String sql =
                "DELETE FROM clientes WHERE id_cliente=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            Logger.log("Cliente eliminado");

        } catch (SQLException e) {

            Logger.log("Error eliminando cliente");
        }
    }
}
