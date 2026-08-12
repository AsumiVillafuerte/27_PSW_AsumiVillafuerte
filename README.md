# 27_PSW_AsumiVillafuerte

## Proyecto de pruebas unitarias con JUnit

### Reto 05 del descuento (quinto caso de prueba)

El reto final consiste en un quinto caso de prueba para el método `calcularPrecioFinal`. Los primeros 4 casos los dio la profesora y el quinto lo agregué yo: **precio 1000 con descuento 100%, resultado esperado 0**.

#### Por qué se realizó

Lo creé para probar el **caso extremo del descuento total**: si un producto tiene 100% de descuento, el precio final debe ser 0 (producto gratis). Además verifica que la fórmula no devuelve valores negativos ni errores.

#### Cómo funciona

El método calcula el precio final restando el descuento:

```java
public double calcularPrecioFinal(double precio, double descuento) {
    return precio - (precio * descuento / 100);
}
```

Con precio = 1000 y descuento = 100:

```
precio * descuento / 100 = 1000 * 100 / 100 = 1000
precio final = 1000 - 1000 = 0
```

El test compara ese resultado:

```java
@Test
void debeCalcularPrecioFinalDePrecio1000YDescuento100() {
    Descuento descuento = new Descuento();
    double resultado = descuento.calcularPrecioFinal(1000, 100);
    System.out.println("Precio: 1000, Descuento: 100% → Esperado: 0");
    assertEquals(0.0, resultado);
}
```

#### Cómo fallaría

Si `calcularPrecioFinal` estuviera mal implementado (por ejemplo, si devolviera un valor distinto a 0), la comparación de JUnit fallaría y se mostraría un error en la consola:

```
expected: <0.0> but was: <100.0>
BUILD FAILURE
```

El error `expected: <0.0> but was: <...>` indica que el resultado no coincide con lo esperado, demostrando que el test detecta cuando el método no calcula bien el precio final.
