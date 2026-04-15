package test;

import main.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void testCostoSiEsBebida(){
        Producto agua = new Bebida("Agua", 1200);

        assertEquals(1200, agua.precioSiEsBebida());
        assertEquals(0, agua.precioSiEsPlato());
        assertEquals(1200, agua.precio());
    }

    @Test
    void testCostoSiEsPlatoPrincipal(){
        Producto pizza = new PlatoPrincipal("Pizza", 13000);

        assertEquals(0, pizza.precioSiEsBebida());
        assertEquals(13000, pizza.precioSiEsPlato());
        assertEquals(13000, pizza.precio());
    }
}