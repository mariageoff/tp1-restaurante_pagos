package test;

import main.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoTest {

    @Test
    void testCostoPorCategoria() {
        Pedido p = new Pedido();
        p.agregarProducto(new PlatoPrincipal("Pizza", 1000));
        p.agregarProducto(new Bebida("Agua", 500));

        assertAll(
                () -> assertEquals(1000, p.costoPlatos()),
                () -> assertEquals(500, p.costoBebidas()),
                () -> assertEquals(1500, p.costoTotal())
        );
    }

    @Test
    void testNoSePuedeModificarPedidoConfirmado() {
        Pedido p = new Pedido();
        p.confirmar();
        assertThrows(IllegalStateException.class, () -> p.agregarProducto(new Bebida("Soda", 100)));
    }
}