package com.asumi.testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DescuentoTest {

    @Test
    void debeCalcularPrecioFinalDePrecio100YDescuento10() {
        Descuento descuento = new Descuento();
        double resultado = descuento.calcularPrecioFinal(100, 10);
        System.out.println("Precio: 100, Descuento: 10% → Esperado: 90");
        assertEquals(90.0, resultado);
    }

    @Test
    void debeCalcularPrecioFinalDePrecio200YDescuento20() {
        Descuento descuento = new Descuento();
        double resultado = descuento.calcularPrecioFinal(200, 20);
        System.out.println("Precio: 200, Descuento: 20% → Esperado: 160");
        assertEquals(160.0, resultado);
    }

    @Test
    void debeCalcularPrecioFinalDePrecio50YDescuento0() {
        Descuento descuento = new Descuento();
        double resultado = descuento.calcularPrecioFinal(50, 0);
        System.out.println("Precio: 50, Descuento: 0% → Esperado: 50");
        assertEquals(50.0, resultado);
    }

    @Test
    void debeCalcularPrecioFinalDePrecio500YDescuento50() {
        Descuento descuento = new Descuento();
        double resultado = descuento.calcularPrecioFinal(500, 50);
        System.out.println("Precio: 500, Descuento: 50% → Esperado: 250");
        assertEquals(250.0, resultado);
    }



   // RETO: Quinto caso de prueba.
   // Se aplica un descuento del 100%, por lo que el precio final debe ser 0.
  // Este caso permite comprobar un escenario extremo: el descuento total del producto.
  // Si el método calcularPrecioFinal() funciona correctamente, debe retornar 0.
  // En caso contrario, por ejemplo, si retornara 100, la prueba fallaría y JUnit
  // mostraría un mensaje indicando el valor esperado 0 y el valor obtenido (100.0).
    @Test
    void debeCalcularPrecioFinalDePrecio1000YDescuento100() {
        Descuento descuento = new Descuento();
        double resultado = descuento.calcularPrecioFinal(1000, 100);
        System.out.println("Precio: 1000, Descuento: 100% → Esperado: 0");
        assertEquals(0.0, resultado);
    }
}
