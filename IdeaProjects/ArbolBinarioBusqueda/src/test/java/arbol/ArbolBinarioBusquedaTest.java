package arbol;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArbolBinarioBusquedaTest {

    private ArbolBinarioBusqueda arbol;

    @BeforeEach
    void setUp() {
        arbol = new ArbolBinarioBusqueda();
    }

    @Test
    void testInsertar() {

        arbol.insertar(50);

        assertTrue(arbol.buscar(50));
    }

    @Test
    void testBuscarElementoExistente() {

        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);

        assertTrue(arbol.buscar(30));
        assertTrue(arbol.buscar(70));
    }

    @Test
    void testBuscarElementoNoExistente() {

        arbol.insertar(50);

        assertFalse(arbol.buscar(100));
    }

    @Test
    void testRecorridoInOrden() {

        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);

        String esperado = "20 30 40 50 70";

        assertEquals(esperado, arbol.recorridoInOrden());
    }

    @Test
    void testArbolVacio() {

        assertTrue(arbol.estaVacio());
    }
}