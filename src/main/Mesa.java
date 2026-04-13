package main;

public class Mesa {

    private String numero;
    private int capacidad;
    private Pedido pedido;

    public Mesa(String numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
    }

    public void asignarPedido(Pedido pedido){
        this.pedido = pedido;
    }
}