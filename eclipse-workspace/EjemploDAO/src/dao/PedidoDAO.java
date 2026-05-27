package dao;

import model.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PedidoDAO {

    public void insertarPedido(Pedido pedido) {

        String sql =
                "INSERT INTO pedidos(cliente_id, fecha, total) " +
                        "VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, pedido.getClienteId());

            ps.setDate(2,
                    java.sql.Date.valueOf(
                            pedido.getFecha()));

            ps.setDouble(3, pedido.getTotal());

            ps.executeUpdate();

            System.out.println("Pedido insertado");

        } catch (SQLException e) {

            System.out.println("Error insertando pedido");
        }
    }
}
