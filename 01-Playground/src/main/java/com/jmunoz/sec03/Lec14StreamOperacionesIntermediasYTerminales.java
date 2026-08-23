package com.jmunoz.sec03;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Lec14StreamOperacionesIntermediasYTerminales {

    static void main() {

        // Operaciones intermedias

        // filter
        List<String> names = List.of("Adriana", "José", "Tania", "Faber", "Faber");
        List<String> longNames = names.stream()
                .filter(name -> name.length() > 4)  // Filtra nombres de más de 4 letras
                .toList();
        System.out.println(longNames);

        // map
        List<Integer> lengthNames = names.stream()
                .map(String::length)    // Convierte cada nombre a su longitud
                .toList();
        System.out.println(lengthNames);

        // flatMap
        List<List<Integer>> list = List.of(List.of(1, 2, 3), List.of(4, 5, 6), List.of(7, 8, 9));
        List<Integer> flatNames = list.stream()
                .flatMap(List::stream)      // "Aplana" las listas anidadas
                .toList();
        System.out.println(flatNames);

        // distinct y sorted
        List<Integer> numbers = List.of(3, 1, 3, 5, 2);
        List<Integer> uniqueOrdered = numbers.stream()
                .distinct()     // Elimina duplicados
                .sorted()       // Ordena
                .toList();
        System.out.println(uniqueOrdered);

        // Operaciones terminales

        // Convertir una Lista a Set (recordar que el Set elimina automáticamente los duplicados)
        Set<String> setNames = names.stream()
                .filter(n -> n.length() > 4)
                .collect(Collectors.toSet());   // Convierte a Set
        System.out.println(setNames);

        // count
        long count = names.stream()
                .filter(n -> n.contains("a"))
                .count();       // Cuenta elementos
        System.out.println(count);

        // reduce
        // identity: El número inicial con el que empezamos a sumar (en multiplicación será un 1)
        // acumulador: Donde se acumula el total (la variable result)
        // number es el número que se va recorriendo (y en este caso se suma) de la lista de números.
        int sum = numbers.stream()
                .reduce(0, (result, number) -> result + number);
        System.out.println(sum);

        // forEach
        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
