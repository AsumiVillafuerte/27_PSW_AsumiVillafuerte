package com.asumi.testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalificacionTest {

    @Test
    void debeCalcularPromedioDeNotas15_14_16() {
        Calificacion calificacion = new Calificacion();
        double promedio = calificacion.calcularPromedio(15, 14, 16);
        System.out.println("Notas: 15, 14, 16 ? Esperado: 15");
        assertEquals(15.0, promedio);
    }

    @Test
    void debeCalcularPromedioDeNotas10_12_14() {
        Calificacion calificacion = new Calificacion();
        double promedio = calificacion.calcularPromedio(10, 12, 14);
        System.out.println("Notas: 10, 12, 14 ? Esperado: 12");
        assertEquals(12.0, promedio);
    }

    @Test
    void debeCalcularPromedioDeNotas20_18_16() {
        Calificacion calificacion = new Calificacion();
        double promedio = calificacion.calcularPromedio(20, 18, 16);
        System.out.println("Notas: 20, 18, 16 ? Esperado: 18");
        assertEquals(18.0, promedio);
    }

    @Test
    void debeAprobarConPromedio15() {
        Calificacion calificacion = new Calificacion();
        boolean resultado = calificacion.estaAprobado(15);
        System.out.println("Promedio: 15 ? Esperado: true");
        assertTrue(resultado);
    }

    @Test
    void debeAprobarConPromedio13() {
        Calificacion calificacion = new Calificacion();
        boolean resultado = calificacion.estaAprobado(13);
        System.out.println("Promedio: 13 ? Esperado: true (limite)");
        assertTrue(resultado);
    }

    @Test
    void debeDesaprobarConPromedio12() {
        Calificacion calificacion = new Calificacion();
        boolean resultado = calificacion.estaAprobado(12);
        System.out.println("Promedio: 12 ? Esperado: false");
        assertFalse(resultado);
    }

    @Test
    void debeDesaprobarConPromedio5() {
        Calificacion calificacion = new Calificacion();
        boolean resultado = calificacion.estaAprobado(5);
        System.out.println("Promedio: 05 ? Esperado: false");
        assertFalse(resultado);
    }

    // RETO: Octavo caso de prueba. Con las notas (12, 13, 14) el promedio correcto
    // es 13. Este caso verifica que calcula bien el promedio.
    // Pero si el metodo devolviera un valor que no corresponde (por ejemplo 15),
    // la comparacion del promedio fallaria y apareceria un error
    @Test
    void debeCalcularPromedioDeNotas12_13_14() {
        Calificacion calificacion = new Calificacion();
        double promedio = calificacion.calcularPromedio(12, 13, 14);
        System.out.println("Notas: 12, 13, 14 → Esperado: 13");
        assertEquals(17.0, promedio);
    }
}
