
package edu.laboratorio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactorialServiceTest {

    private final FactorialService servicio = new FactorialService();

    @Test
    void debeCalcularCincoConLosTresMetodos() {
        var resultado = servicio.calcular(5);

        assertEquals(120, resultado.iterativo());
        assertEquals(120, resultado.recursivo());
        assertEquals(120, resultado.funcional());
    }

    @Test
    void debeCalcularFactorialDeCero() {
        var resultado = servicio.calcular(0);

        assertEquals(1, resultado.iterativo());
        assertEquals(1, resultado.recursivo());
        assertEquals(1, resultado.funcional());
    }

    @Test
    void debeCalcularFactorialDeVeinte() {
        var resultado = servicio.calcular(20);

        long esperado = 2432902008176640000L;

        assertEquals(esperado, resultado.iterativo());
        assertEquals(esperado, resultado.recursivo());
        assertEquals(esperado, resultado.funcional());
    }

    @Test
    void debeRechazarNumerosNegativos() {
        assertThrows(
                IllegalArgumentException.class,
                () -> servicio.calcular(-1)
        );
    }

    @Test
    void debeRechazarNumerosMayoresAveinte() {
        assertThrows(
                IllegalArgumentException.class,
                () -> servicio.calcular(21)
        );
    }
}
