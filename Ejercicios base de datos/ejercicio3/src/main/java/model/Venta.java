
package model;

import java.time.LocalDate;

public class Venta {

    private int id;
    private int idVideojuego;
    private int idCliente;
    private int cantidad;
    private LocalDate fecha;
    private double total;

  
    public Venta(int idVideojuego, int idCliente,
                 int cantidad, LocalDate fecha, double total) {

        this.idVideojuego = idVideojuego;
        this.idCliente = idCliente;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.total = total;
    }

  
    public Venta(int id, int idVideojuego, int idCliente,
                 int cantidad, LocalDate fecha, double total) {

        this.id = id;
        this.idVideojuego = idVideojuego;
        this.idCliente = idCliente;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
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

    @Override
    public String toString() {
        return "ID: " + id +
                " | Videojuego: " + idVideojuego +
                " | Cliente: " + idCliente +
                " | Cantidad: " + cantidad +
                " | Fecha: " + fecha +
                " | Total: " + total;
    }
}
