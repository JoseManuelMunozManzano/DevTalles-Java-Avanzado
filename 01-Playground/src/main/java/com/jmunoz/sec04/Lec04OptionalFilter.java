package com.jmunoz.sec04;

import java.util.Optional;

public class Lec04OptionalFilter {

    static void main() {
        // filter
        Optional<String> dni = Optional.of("1234567");

        Optional<String> result = dni.filter(d -> d.startsWith("1"));

        System.out.println("DNI: " + result.orElse("No válido"));

        // Uso de map(), filter() e ifPresent()
        Optional<String> email = Optional.ofNullable("   jomuma@email.com   ");
        email
                .map(String::trim)
                .filter(e -> e.contains("@"))
                .ifPresent(message -> System.out.println("Enviando correo a: " + message));

    }
}
