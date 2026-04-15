package test;

import main.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TarjetaTest {

    @Test
    void testValidarNumero(){
        // numero invalido
        assertThrows(IllegalArgumentException.class,
                () -> new Visa("1234", "María"));

        // numero valido
        assertDoesNotThrow(
                () -> new Visa("1234567812345678", "María"));
    }

    @Test
    void testAplicarDescuentoVisa() {
        Pedido p = new Pedido();
        p.agregarProducto(new Bebida("Agua", 500));
        p.agregarProducto(new PlatoPrincipal("Pizza", 1000));
        p.confirmar();

        Tarjeta visa = new Visa("1234567812345678", "María");

        double descuento = visa.aplicarDescuento(p.costoBebidas(), p.costoPlatos());

        // Visa: 3% sobre total por la propina
        assertEquals(15, descuento, 0.01);
    }

    @Test
    void testAplicarDescuentoMastercard() {
        Pedido p = new Pedido();
        p.agregarProducto(new Bebida("Agua", 500));
        p.agregarProducto(new PlatoPrincipal("Pizza", 1000));
        p.confirmar();

        Tarjeta mastercard = new Mastercard("8765432187654321", "María");

        double descuento = mastercard.aplicarDescuento(p.costoBebidas(), p.costoPlatos());

        // Mastercard: 2% sobre total por la propina
        assertEquals(20, descuento, 0.01);
    }

    @Test
    void testAplicarDescuentoComarcaPlus() {
        Pedido p = new Pedido();
        p.agregarProducto(new Bebida("Agua", 500));
        p.agregarProducto(new PlatoPrincipal("Pizza", 1000));
        p.confirmar();

        Tarjeta comarca = new ComarcaPlus("1111222233334444", "María");

        double descuento = comarca.aplicarDescuento(p.costoBebidas(), p.costoPlatos());

        // Comarca Plus: 2% sobre total por la propina
        assertEquals(30, descuento, 0.01);
    }
}