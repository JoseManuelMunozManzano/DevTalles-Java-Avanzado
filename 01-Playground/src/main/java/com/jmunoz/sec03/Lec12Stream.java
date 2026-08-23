package com.jmunoz.sec03;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

// Vemos el uso de Stream
public class Lec12Stream {

    static void main() {
        // Creamos un Stream de datos usando el méto-do stream() de la lista.
        // Los Stream no son tipos de datos, no almacenan datos.
        // Un Stream es inmutable.
        // El Stream solo se consume UNA SOLA VEZ. Una vez se consumen NO SE PUEDEN VOLVER A USAR.
        // Esto es porque es como una tubería. Una vez pasa el agua por la tubería ya no vuelve a pasar.
        // Realmente si se puede volver a reutilizar el Stream, pero hay que hacerlo de una forma concreta.
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        Stream<Integer> streamNumbers = numbers.stream();
        streamNumbers.forEach(System.out::println);

        // Otra forma de generar Stream es con el méto-do stream.of()
        Stream<String> stream = Stream.of("A", "B", "C");
        stream.forEach(System.out::println);

        // Crear un Stream a partir de un array.
        String[] array = {"X", "Y", "Z"};
        Stream<String> streamArray = Arrays.stream(array);
        streamArray.forEach(System.out::println);

        // Uso de méto-do Stream.generate() al que se le pasa un Supplier.
        Stream<String> holaStream = Stream.generate(() -> "Hola Mundo!!").limit(3);
        holaStream.forEach(System.out::println);

        // Ejemplo de uso de distintos métodos aplicados a un stream.
        List<String> names = List.of("Adri", "Marina", "Faber", "José");
        names.stream().filter(name -> name.length() > 4)
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
