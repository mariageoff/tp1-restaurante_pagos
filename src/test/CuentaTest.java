package test;

import main.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CuentaTest {

    @Test
    void testPagarCuentaConVisa() {
        Pedido p = new Pedido();
        p.agregarProducto(new Bebida("Agua", 1200));
        p.agregarProducto(new PlatoPrincipal("Pizza", 13000));
        p.confirmar();

        Tarjeta visa = new Visa("1234567812345678", "Maria Juana");
        Cuenta cuenta = new Cuenta(p, visa, 0.10); // 10% propina

        assertEquals(15584, cuenta.pagarCuenta(), 0.01);
    }

    @Test
    void testPagarCuentaConMastercard() {
        Pedido p = new Pedido();
        p.agregarProducto(new Bebida("Agua", 1200));
        p.agregarProducto(new PlatoPrincipal("Pizza", 13000));
        p.confirmar();

        Tarjeta mastercard = new Mastercard("1234567812345678", "Luis Miguel");
        Cuenta cuenta = new Cuenta(p, mastercard, 0.05); // 5% propina

        assertEquals(14650, cuenta.pagarCuenta(), 0.01);
    }

    @Test
    void testPagarCuentaConComarcaPlus() {
        Pedido p = new Pedido();
        p.agregarProducto(new Bebida("Agua", 1200));
        p.agregarProducto(new PlatoPrincipal("Pizza", 13000));
        p.confirmar();

        Tarjeta comarcaPlus = new ComarcaPlus("1234567812345678", "Gustavo Cera");
        Cuenta cuenta = new Cuenta(p, comarcaPlus, 0.02); // 2% propina

        assertEquals(14200, cuenta.pagarCuenta(), 0.01);
    }

    @Test
    void testPagarCuentaConViedma() {
        Pedido p = new Pedido();
        p.agregarProducto(new Bebida("Agua", 1200));
        p.agregarProducto(new PlatoPrincipal("Pizza", 13000));
        p.confirmar();

        Tarjeta viedma = new Viedma("1234567812345678", "Don Armando");
        Cuenta cuenta = new Cuenta(p, viedma, 0.03); // 3% propina

        assertEquals(14626, cuenta.pagarCuenta(), 0.01);
    }
}
