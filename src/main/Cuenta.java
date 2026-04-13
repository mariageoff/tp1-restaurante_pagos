package main;

public class Cuenta {

    private Pedido pedido;
    private Tarjeta tarjeta;
    private double propinaPorcentaje;

    public Cuenta(Pedido pedido, Tarjeta tarjeta, double propinaPorcentaje){
        this.pedido = pedido;
        this.tarjeta = tarjeta;
        this.propinaPorcentaje = propinaPorcentaje;
    }

    public double pagarCuenta() {
        double subBebidas = pedido.costoBebidas();
        double subPlatos = pedido.costoPlatos();
        double subtotalGeneral = pedido.costoTotal();

        double descuento = tarjeta.aplicarDescuento(subBebidas, subPlatos);
        double totalConDescuento = subtotalGeneral - descuento;

        double montoPropina = subtotalGeneral * propinaPorcentaje;

        return totalConDescuento + montoPropina;
    }
}
