package com.jmunoz.sec13;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

// Vemos ejemplos de uso de horas y de formatos de la clase LocalTime.
public class Lec08EjemploLocalTime {

    static void main() {
        LocalTime now = LocalTime.now();

        System.out.println("Hora: " + now.getHour());
        System.out.println("Minutos: " + now.getMinute());
        System.out.println("Seg: " + now.getSecond());

        LocalTime coffeeBreak = LocalTime.of(16, 30);

        System.out.println("CoffeeBreak: " + coffeeBreak);

        // Suma de tiempos usando el méto-do plus()
        // Indicamos la cantidad a sumar y que es lo que se suma (horas, minutos, meses...)
        System.out.println("Suma: " + coffeeBreak.plus(1, ChronoUnit.MINUTES));

        // Suma/Resta de minutos usando los métodos plusMinutes() y minusMinutes()
        System.out.println("Suma: " + coffeeBreak.plusMinutes(5));
        System.out.println("Suma: " + coffeeBreak.minusMinutes(5));

        // Comparando horas
        // Comparamos con una hora que es un parseo de un String.
        System.out.println(LocalTime.of(7, 40).isBefore(LocalTime.parse("06:30")));
        System.out.println(LocalTime.of(7, 40).isAfter(LocalTime.parse("06:30")));

        // Formateos
        // La "a" es para indicar si es a. m. o p. m.
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
        String time = coffeeBreak.format(dateTimeFormatter);
        System.out.println(time);

        // Obtener datos fijos de la hora.
        // Hora máxima, mínima y medianoche de un día.
        LocalTime max = LocalTime.MAX;
        LocalTime min = LocalTime.MIN;
        LocalTime midnight = LocalTime.MIDNIGHT;

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Midnight: " + midnight);
    }
}
