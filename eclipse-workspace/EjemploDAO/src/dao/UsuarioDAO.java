package dao;

import model.Usuario;
import service.PasswordService;
import utils.Logger;

import java.sql.*;

public class UsuarioDAO {

    // CREATE
    public void insertarUsuario(Usuario usuario) {

        String sql =
                "INSERT INTO usuarios(nombre, username, password, rol) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getUsername());
            ps.setString(3, PasswordService.generarHash(usuario.getPassword()));
            ps.setString(4, usuario.getRol());

            ps.executeUpdate();

            Logger.log("Usuario insertado");

        } catch (SQLException e) {

            Logger.log("Error insertando usuario");
        }
    }

    // LOGIN
    public Usuario autenticar(String username, String password) {

        String sql =
                "SELECT * FROM usuarios WHERE username=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                return null;
            }

            String passwordGuardado = rs.getString("password");

            if (!PasswordService.verificarPassword(password, passwordGuardado)) {
                return null;
            }

            Usuario usuario = new Usuario(
                    rs.getString("nombre"),
                    rs.getString("username"),
                    passwordGuardado,
                    rs.getString("rol")
            );

            usuario.setIdUsuario(rs.getInt("id_usuario"));

            if (!PasswordService.esHashSeguro(passwordGuardado)) {
                actualizarPasswordHash(usuario.getIdUsuario(), PasswordService.generarHash(password));
            }

            return usuario;

        } catch (SQLException e) {

            Logger.log("Error login");

            return null;
        }
    }

    public boolean login(String username, String password) {
        return autenticar(username, password) != null;
    }

    // READ
    public void listarUsuarios() {

        String sql = "SELECT * FROM usuarios";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_usuario") + " - " +
                        rs.getString("username") + " - " +
                        rs.getString("rol")
                );
            }

        } catch (SQLException e) {

            Logger.log("Error listando usuarios");
        }
    }

    public void actualizarUsuario(Usuario usuario) {

        String sql =
                "UPDATE usuarios SET nombre=?, username=?, password=?, rol=? " +
                "WHERE id_usuario=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getUsername());
            ps.setString(3, PasswordService.generarHash(usuario.getPassword()));
            ps.setString(4, usuario.getRol());
            ps.setInt(5, usuario.getIdUsuario());

            ps.executeUpdate();

            Logger.log("Usuario actualizado");

        } catch (SQLException e) {

            Logger.log("Error actualizando usuario");
        }
    }

    // DELETE
    public void eliminarUsuario(int id) {

        String sql =
                "DELETE FROM usuarios WHERE id_usuario=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            Logger.log("Usuario eliminado");

        } catch (SQLException e) {

            Logger.log("Error eliminando usuario");
        }
    }

    private void actualizarPasswordHash(int idUsuario, String passwordHash) {

        String sql = "UPDATE usuarios SET password=? WHERE id_usuario=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, passwordHash);
            ps.setInt(2, idUsuario);
            ps.executeUpdate();

            Logger.log("Password migrada a hash seguro");

        } catch (SQLException e) {

            Logger.log("Error migrando password a hash seguro");
        }
    }
}
