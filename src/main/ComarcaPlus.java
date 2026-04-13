package main;

public class ComarcaPlus extends Tarjeta {

    public ComarcaPlus(String numero, String nombre) {
        super(numero, nombre);
    }

    @Override
    public double aplicarDescuento(double costoBebidas, double costoPlatos) {
        return (costoBebidas + costoPlatos) * 0.02;
    }
}
