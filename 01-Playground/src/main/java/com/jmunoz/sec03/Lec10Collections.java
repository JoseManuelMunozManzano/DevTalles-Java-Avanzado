package com.jmunoz.sec03;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Lec10Collections {

    static void main() {
        // Java ofrece muchas formas de manipular listas, pero desde la versión 8,
        // con las expresiones lambda e interfaces funcionales, tod-o se volvió más
        // expresivo, ya que aceptan funciones como parámetros.

        // Arrays.asList() nos da una lista de tamaño fijo, pero es mutable, es decir,
        // podemos cambiar sus elementos, y permite valores nulos.
        List<String> names = Arrays.asList("José", "Adriana", "Tania");

        // forEach es un consumer, es decir, le pasamos un parámetro y no devuelve nada.
        names.forEach(System.out::println);

        System.out.println();

        // Otra forma de hacer lo mismo usando expresiones lambda.
        // Lo que queremos decir con estas dos líneas de código es que en el forEach anterior
        // se recibe un Consumer.
        Consumer<String> name = System.out::println;
        names.forEach(name);

        System.out.println();

        // List.of da una lista inmutable.
        // No permite cambiar los elementos ni su tamaño, ni permite valores nulos.
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));

        // removeIf internamente usa un predicate, y elimina los elementos que satisfacen ese predicado.
        // No es una función pura, ya que se eliminaron elementos de la lista original.
        // No devuelve una lista nueva.
        // Por eso, para trabajar con colecciones es muy conveniente usar streams.
        numbers.removeIf(n -> n % 2 == 0);
        System.out.println(numbers);

        System.out.println();

        // replaceAll recibe un UnaryOperator.
        // Es un caso específico de Function. Es una interface funcional existente en Java
        // que admite un parámetro de un tipo y devuelve un valor del mismo tipo.
        // No es una función pura.
        List<String> words = new ArrayList<>(List.of("Java", "Stream", "Lambda"));
        words.replaceAll(String::toUpperCase);
        System.out.println(words);
    }
}
