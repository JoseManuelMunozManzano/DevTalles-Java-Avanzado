package com.jmunoz.sec04;

import java.util.Optional;

// Vemos distintas formas de crear un Optional.
// Vemos el uso de ifPresent()
public class Lec01PrimerOptional {

    static void main() {
        // Usando el méto-do of(), donde se espera un valor.
        Optional<String> name = Optional.of("José Manuel");

        if (name.isPresent()) {
            System.out.println("El nombre está presente");
        }

        // ofNullable() crea un Optional a partir de un valor que puede ser null.
        // Si el valor es null, el Optional queda vacío (Optional.empty()).
        String value = null;
        Optional<String> nick = Optional.ofNullable(value);

        if (nick.isPresent()) {
            System.out.println("El nick está presente");
        } else {
            System.out.println("El nick es vacío");
        }

        // Usando el méto-do empty(), donde asignamos un objeto vacío.
        Optional<String> empty = Optional.empty();

        if (empty.isPresent()) {
            System.out.println("No está vacío");
        } else {
            System.out.println("Empty siempre está vacío");
        }

        // Vemos el uso de ifPresent() al que se le pasa un Consumer.
        Optional<String> greeting = Optional.of("Hola Mundo");
        greeting.ifPresent(message -> System.out.println("Soy José Manuel: " + message));
    }
}
