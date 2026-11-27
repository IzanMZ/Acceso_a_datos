package model;

public class Videojuego {

    private int id;
    private String nombre;
    private String genero;
    private double precio;
    private int stock;

    public Videojuego(String nombre, String genero,
                      double precio, int stock) {
        this.nombre = nombre;
        this.genero = genero;
        this.precio = precio;
        this.stock = stock;
    }


     public Videojuego(int id, String nombre, String genero,
                      double precio, int stock) {
        this.id =id;
        this.nombre = nombre;
        this.genero = genero;
        this.precio = precio;
        this.stock = stock;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nombre: " + nombre +
                " | Género: " + genero +
                " | Precio: " + precio +
                " | Stock: " + stock;
    }
}