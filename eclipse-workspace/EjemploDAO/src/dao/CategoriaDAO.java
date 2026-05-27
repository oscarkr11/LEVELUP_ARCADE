package dao;

import model.Categoria;
import utils.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    // CREATE
    public void insertarCategoria(Categoria categoria) {

        String sql =
                "INSERT INTO categorias(nombre) VALUES (?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, categoria.getNombre());

            ps.executeUpdate();

            Logger.log("Categoría insertada");

        } catch (SQLException e) {

            Logger.log("Error insertando categoría");
        }
    }

    // READ
    public void listarCategorias() {

        String sql = "SELECT * FROM categorias";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_categoria") + " - " +
                        rs.getString("nombre")
                );
            }

        } catch (SQLException e) {

            Logger.log("Error listando categorías");
        }
    }

    public List<Categoria> obtenerCategorias() {

        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT * FROM categorias";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Categoria categoria = new Categoria(rs.getString("nombre"));
                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categorias.add(categoria);
            }

        } catch (SQLException e) {

            Logger.log("Error obteniendo categorias");
        }

        return categorias;
    }

    // UPDATE
    public void actualizarCategoria(Categoria categoria) {

        String sql =
                "UPDATE categorias SET nombre=? " +
                "WHERE id_categoria=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, categoria.getNombre());
            ps.setInt(2, categoria.getIdCategoria());

            ps.executeUpdate();

            Logger.log("Categoría actualizada");

        } catch (SQLException e) {

            Logger.log("Error actualizando categoría");
        }
    }

    // DELETE
    public void eliminarCategoria(int id) {

        String sql =
                "DELETE FROM categorias WHERE id_categoria=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            Logger.log("Categoría eliminada");

        } catch (SQLException e) {

            Logger.log("Error eliminando categoría");
        }
    }
}
