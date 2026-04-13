package main;

import java.util.ArrayList;

public class Pedido {

    private ArrayList<Producto> productos;
    private boolean confirmado;

    public Pedido(){
        this.productos = new ArrayList<>();
        this.confirmado = false;
    }

    public void confirmar() {
        this.confirmado = true;
    }

    public void agregarProducto(Producto producto) {
        if (confirmado) throw new IllegalStateException("Pedido cerrado");
        productos.add(producto);
    }

    public double costoBebidas() {
        return productos.stream().mapToDouble(Producto::precioSiEsBebida).sum();
    }

    public double costoPlatos() {
        return productos.stream().mapToDouble(Producto::precioSiEsPlato).sum();
    }

    public double costoTotal() {
        return productos.stream().mapToDouble(Producto::precio).sum();
    }
}