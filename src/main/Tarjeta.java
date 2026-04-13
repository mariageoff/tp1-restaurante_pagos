package main;

public abstract class Tarjeta {

    private String numero;
    private String nombre;

    public Tarjeta(String numero, String nombre) {
        validarNumero(numero);

        this.numero = numero;
        this.nombre = nombre;
    }

    public abstract double aplicarDescuento(double costoBebidas, double costoPlatos);

    private void validarNumero(String numero) {
        if (numero == null || numero.length() != 16) {
            throw new IllegalArgumentException("El número de tarjeta debe tener 16 dígitos.");
        }
    }
}
