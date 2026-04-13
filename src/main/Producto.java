package main;

public abstract class Producto {

    private String nombre;
    private double precio;

    public Producto(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
    }

    public double precioSiEsBebida() { return 0; }
    public double precioSiEsPlato() { return 0; }

    public double precio() { return precio; }
}