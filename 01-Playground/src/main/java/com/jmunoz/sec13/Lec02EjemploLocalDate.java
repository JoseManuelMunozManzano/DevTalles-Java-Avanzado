package com.jmunoz.sec13;

import java.time.LocalDate;

// A partir de aquí solo usamos la API java.time
// Vemos un primer uso de LocalDate.
public class Lec02EjemploLocalDate {
    static void main() {
        LocalDate date = LocalDate.of(2026, 8, 10);
        System.out.println("Fecha original: " + date);

        // La suma de días devuelve un objeto nuevo.
        LocalDate updateDate = date.plusDays(5);
        System.out.println("Fecha actualizada: " + updateDate);

        // Vemos como date no ha modificado su valor. Es inmutable.
        System.out.println("Fecha original: " + date);
    }
}
