package com.jmunoz.sec04;

import java.util.List;
import java.util.Optional;

public class Lec05OptionalWithCollections {

    static void main() {
        // 1. Mezcla lista con optional y stream.
        List<String> names = List.of("José", "Adriana", "Marina", "Faber", "Jaime");
        Optional<String> first = names.stream().findFirst();
        first.ifPresent(name -> System.out.println("El primero es: " + name));

        // 2. Mezcla lista vacía con optional y stream.
        List<String> emptyList = List.of();
        Optional<String> firstEmpty = emptyList.stream().findFirst();
        System.out.println("¿Esta presente? " + firstEmpty.isPresent());

        // 3. Mezcla lista de un tipo propio con optional y stream.
        record Product(String name, double price){}
        List<Product> products = List.of(
                new Product("TV", 200),
                new Product("Netbook", 400)
        );
        Optional<Product> maybeTV = products.stream()
                .filter(p -> p.name().equalsIgnoreCase("tv"))
                .findFirst();
        Product result = maybeTV.orElse(new Product("Genérico", 0));
        System.out.println("Resultado: " + result.name + " - $" + result.price);

        // 4. Ejemplo de uso de ifPresentOrElse()
        //    Se indica un Consumer si el valor está presente (no es empty)
        //    Y se puede indicar también, separado por coma, un Runnable en caso de que el valor sea empty.
        String maybeName = null;
        Optional.ofNullable(maybeName)
                .ifPresentOrElse(
                        name -> System.out.println("Nombre encontrado: " + name.toUpperCase()),
                        () -> System.out.println("No se encontró ningún nombre")
                );

        // 5. Ejemplo de una Lista de Optional de String mezclado con stream.
        List<Optional<String>> optionals = List.of(
                Optional.of("Hola"),
                Optional.empty(),
                Optional.of("Chau")
        );

        optionals.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .forEach(System.out::println);

    }
}
