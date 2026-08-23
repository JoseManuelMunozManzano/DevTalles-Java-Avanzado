package com.jmunoz.sec13;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;

// Seguimos profundizando con el uso de horas y de formatos, pero usando LocalDateTime.
public class Lec09EjemploLocalDateTime {
    static void main() {
        LocalDateTime localDateTime = LocalDateTime.now();

        // Obtengo este resultado: 2026-08-22T10:06:15.922753677
        // Donde la T es un separador.
        // Ese separador se puede quitar si aplicamos un formato.
        System.out.println(localDateTime);

        // Aplicamos un formato
        // HH indica horas entre 0 y 23
        // hh indica horas entre 1 y 12
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss a");
        System.out.println(localDateTime.format(formatter));

        // Uso del méto-do of()
        localDateTime = LocalDateTime.of(2026, Month.APRIL, 24, 20, 45, 59);
        System.out.println(localDateTime);

        // Uso del méto-do parse() para transformar un String a un LocalDateTime.
        localDateTime = LocalDateTime.parse("2020-12-23T06:23:59");
        System.out.println(localDateTime);

        // Uso de métodos concatenados para sumar/restar tiempos.
        System.out.println(LocalDateTime.now().plusDays(1).plusHours(4));

        // Vemos más formateos, uno ya configurado en la API (hay muchos) y un formateo propio.
        String format1 = localDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        System.out.println("Format 1: " + format1);

        String format2 = localDateTime.format(DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm:ss a"));
        System.out.println("Format 2: " + format2);
    }
}
