package main;

public class Visa extends Tarjeta {

    public Visa(String numero, String nombre) {
        super(numero, nombre);
    }

    @Override
    public double aplicarDescuento(double costoBebidas, double costoPlatos) {
        return costoBebidas * 0.03;
    }
}
