package com.jmunoz.sec03;

import java.util.List;
import java.util.stream.Stream;

public class Lec13StreamNoReutilizable {

    static void main() {
        Stream<String> stream1 = Stream.of("José", "Adriana", "Ferney", "Maricarmen");

        // En este stream ya tengo una operación terminal. Ya lo he consumido y cerrado.
        stream1.forEach(System.out::println);

        // El stream NO es reutilizable. Ya no pasan los datos por este stream.
        // Esto genera una excepción IllegalStateException.
        List<String> strings = stream1.toList();
        System.out.println(strings);
    }
}
