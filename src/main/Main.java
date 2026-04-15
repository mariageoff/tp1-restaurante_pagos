package main;

public class Main {
    public static void main(String[] args) {

        Producto pizza = new PlatoPrincipal("Pizza Fugazzeta", 12000.0);
        Producto pasta = new PlatoPrincipal("Sorrentinos", 15000.0);
        Producto agua = new Bebida("Agua Mineral", 3000.0);
        Producto vino = new Bebida("Vino Tinto", 8000.0);
        Producto gaseosa = new Bebida("Gaseosa", 4000.0);

        Mesa mesa1 = new Mesa("Mesa 1", 4);
        Pedido pedidoMesa1 = new Pedido();

        mesa1.asignarPedido(pedidoMesa1);

        pedidoMesa1.agregarProducto(pizza);
        pedidoMesa1.agregarProducto(pasta);
        pedidoMesa1.agregarProducto(agua);
        pedidoMesa1.agregarProducto(vino);
        pedidoMesa1.agregarProducto(gaseosa);

        pedidoMesa1.confirmar();

        // Tarjeta VISA (3% desc. en bebidas)
        Tarjeta visa = new Visa("1234567812345678", "Gladis Lila");
        Cuenta cuentaVisa = new Cuenta(pedidoMesa1, visa, 0.05); // 5% propina
        System.out.println("Pago con VISA: $" + cuentaVisa.pagarCuenta());

        // Tarjeta Mastercard (2% desc. en platos)
        Tarjeta master = new Mastercard("8765432187654321", "Mable Azul");
        Cuenta cuentaMaster = new Cuenta(pedidoMesa1, master, 0.03); // 3% propina
        System.out.println("Pago con Mastercard: $" + cuentaMaster.pagarCuenta());

        // Tarjeta Comarca Plus (2% desc. total)
        Tarjeta comarca = new ComarcaPlus("1111222233334444", "Elda Rojo");
        Cuenta cuentaComarca = new Cuenta(pedidoMesa1, comarca, 0.02); // 2% propina
        System.out.println("Pago con Comarca Plus: $" + cuentaComarca.pagarCuenta());

        // Tarjeta Viedma (Sin descuento)
        Tarjeta viedma = new Viedma("0000000000000000", "Monica Blanco");
        Cuenta cuentaViedma = new Cuenta(pedidoMesa1, viedma, 0.05); // 5% propina
        System.out.println("Pago con Viedma: $" + cuentaViedma.pagarCuenta());
    }
}