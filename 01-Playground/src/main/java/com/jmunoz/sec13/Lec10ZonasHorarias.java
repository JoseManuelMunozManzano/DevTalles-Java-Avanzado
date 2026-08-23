package com.jmunoz.sec13;

import java.time.ZoneId;
import java.time.ZonedDateTime;

// Vemos el uso de las clases ZoneId y ZonedDateTime para gestionar zonas horarias.
public class Lec10ZonasHorarias {
    static void main() {
        // Como obtener las zonas horarias.
        obtenerZoneId();

        // Dada una zona, obtener su horario.
        obtenerHorario();

    }

    private static void obtenerHorario() {
        // Dada una zona, obtener su horario.
        ZoneId madrid = ZoneId.of("Europe/Madrid");
        ZonedDateTime nowMadrid = ZonedDateTime.now(madrid);
        System.out.println(nowMadrid);

        // Construimos una fecha/hora específica para una zona horaria y queremos saber
        // qué hora sería, partiendo de esta fecha, en otra zona horaria, por ejemplo en Bogotá.
        // Para eso usamos el méto-do withZoneSameInstant()
        nowMadrid = ZonedDateTime.of(2025, 6, 23, 15, 30, 0, 0, madrid);
        System.out.println(nowMadrid);
        ZonedDateTime nowBogota = nowMadrid.withZoneSameInstant(ZoneId.of("America/Bogota"));
        System.out.println(nowBogota);
    }

    private static void obtenerZoneId() {
        // Conocer nuestra zona horaria.
        // La mía es: Europe/Madrid
        ZoneId.getAvailableZoneIds().stream()
                .sorted()
                .forEach(System.out::println);

        // Hacer un filtro cuando conocemos alguna parte de nuestra zona horaria.
        ZoneId.getAvailableZoneIds().stream()
                .filter(id -> id.toLowerCase().contains("madrid"))
                .sorted()
                .forEach(System.out::println);

        // Otra forma de conocer las zonas horarias es usando Wikipedia
        // https://en.wikipedia.org/wiki/List_of_tz_database_time_zones
    }
}
