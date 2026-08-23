package com.jmunoz.sec03;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

// Vemos el uso de streams como medio para mantener una función pura
// que devuelva una colección nueva en vez de modificar una existente.
// También vemos el uso de filter() y map()
public class Lec11StreamsWithCollections {

    static void main() {
        List<String> fruits = Arrays.asList("Manzana", "Banana", "Kiwi");

        // Uso de filter()
        // Uso de stream() devuelve una colección nueva.
        // Tenemos que terminar las operaciones con una operación terminal que modifique el
        // tipo Stream a un tipo lista o set, etc.
        // Cuando se pasa de tipo Stream a tipo Lista es cuando se genera la nueva colección.
        List<String> filterFruits = fruits.stream()
                .filter(f -> f.length() > 5)
                .toList();  // Operación terminal.

        System.out.println(fruits);
        System.out.println(filterFruits);

        // Uso de map()
        // También vemos como trabajar con un tipo Stream.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

        // Usar el tipo Stream como tipo intermedio será necesario muchas veces.
        Stream<Integer> integerStream = numbers.stream()
                .map(n -> n * n);
        List<Integer> numbersSquare = integerStream.toList();
        System.out.println(numbersSquare);
    }
}
