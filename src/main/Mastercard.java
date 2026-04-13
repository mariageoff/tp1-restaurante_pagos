package main;

public class Mastercard extends Tarjeta {

    public Mastercard(String numero, String nombre) {
        super(numero, nombre);
    }

    @Override
    public double aplicarDescuento(double costoBebidas, double costoPlatos) {
        return costoPlatos * 0.02;
    }
}
