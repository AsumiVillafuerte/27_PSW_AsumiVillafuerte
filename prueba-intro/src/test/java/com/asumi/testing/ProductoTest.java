package  com.asumi.testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductoTest {

    @Test
    void debeCalcularTotalCorrectamente() {

        // Arrange - Preparamos el producto
        Producto producto = new Producto("Laptop", 50);

        // Act - Ejecutamos calcularTotal()
        double resultado = producto.calcularTotal(3);

        // Assert - Verificamos el resultado
        assertEquals(150, resultado);
    }
}