package main;

public class Viedma extends Tarjeta{

    public Viedma(String numero, String nombre) {
        super(numero, nombre);
    }

    @Override
    public double aplicarDescuento(double costoBebidas, double costoPlatos) {
        return 0;
    }
}
