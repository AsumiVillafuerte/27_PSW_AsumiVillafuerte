package com.asumi.testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalificacionTest {

    private final Calificacion calificacion = new Calificacion();

    @Test
    void debeCalcularPromedioDeNotas15_14_16() {
        assertEquals(15, calificacion.calcularPromedio(15, 14, 16));
    }

    @Test
    void debeCalcularPromedioDeNotas10_12_14() {
        assertEquals(12, calificacion.calcularPromedio(10, 12, 14));
    }

    @Test
    void debeCalcularPromedioDeNotas20_18_16() {
        assertEquals(18, calificacion.calcularPromedio(20, 18, 16));
    }

    @Test
    void debeAprobarConPromedio15() {
        assertTrue(calificacion.estaAprobado(15));
    }

    @Test
    void debeAprobarConPromedio13() {
        assertTrue(calificacion.estaAprobado(13));
    }

    @Test
    void debeDesaprobarConPromedio12() {
        assertFalse(calificacion.estaAprobado(12));
    }

    @Test
    void debeDesaprobarConPromedio5() {
        assertFalse(calificacion.estaAprobado(5));
    }
}
