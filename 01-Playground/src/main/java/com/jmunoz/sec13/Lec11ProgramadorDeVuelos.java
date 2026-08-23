package com.jmunoz.sec13;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Lec11ProgramadorDeVuelos {
    static void main() {
        // Crear dos zonas horarias de dos continentes diferentes.
        ZoneId departureZone = ZoneId.of("Europe/Madrid");
        ZoneId arrivalZone = ZoneId.of("US/Hawaii");

        // Partimos 5 horas a partir de la fecha y la hora actual.
        ZonedDateTime departureTime = ZonedDateTime.now(departureZone).plusHours(5);
        System.out.println("Hora de salida en Madrid: " + departureTime);

        // El vuelo dura 10 horas. ¿A qué hora llegamos a Hawaii?
        ZonedDateTime arrivalTime = departureTime.plusHours(10).withZoneSameInstant(arrivalZone);
        System.out.println("Hora de llegada a Hawaii: " + arrivalTime);

        // Dado este patrón: yyyy-MM-dd HH:mm:ss z
        // La z indica zonas horarias abreviadas.
        // Formatear la hora de salida y la de llegada.
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
        System.out.println("Hora de salida en Madrid con hora formateada: " + departureTime.format(formatter));
        System.out.println("Hora de llegada a Hawaii con hora formateada: " + arrivalTime.format(formatter));
    }
}
