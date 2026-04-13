package main;

import java.util.ArrayList;

public class Bebida extends Producto{

    public Bebida(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double precioSiEsBebida() { return precio(); }
}