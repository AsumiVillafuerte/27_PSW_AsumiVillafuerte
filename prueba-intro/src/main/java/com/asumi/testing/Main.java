package com.asumi.testing;

public class Main {
    public static void main(String[] args) {
        Calificacion calificacion = new Calificacion();
        double promedio = calificacion.calcularPromedio(15, 14, 16);

        System.out.println("Promedio: " + promedio);

        if (calificacion.estaAprobado(promedio)) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Desaprobado");
        }
    }
}
