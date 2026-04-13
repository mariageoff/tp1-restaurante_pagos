package main;

public class PlatoPrincipal extends Producto{

    public PlatoPrincipal(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double precioSiEsPlato() { return precio(); }
}
