package model;

import java.time.LocalDate;

public class Pedido {

    private int idPedido;
    private int clienteId;
    private LocalDate fecha;
    private double total;

    public Pedido() {
    }

    public Pedido(int clienteId,
                  LocalDate fecha,
                  double total) {

        this.clienteId = clienteId;
        this.fecha = fecha;
        this.total = total;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
