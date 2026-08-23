package com.jmunoz.sec03;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class Lec06Predicate {

    static void main() {
        // La implementación de una interface funcional Predicate devuelve un booleano.
        // El méto-do que utiliza predicate para ejecutar la función lambda es test().
        Predicate<Integer> isEven = x -> x % 2 == 0;
        boolean result = isEven.test(7);
        System.out.println("¿Es par?: " + result);

        // Existe una variable llamada BiPredicate.
        // Simplemente, en vez de pasarle un parámetro, se le pasan 2.
        BiPredicate<String, Integer> checkLength = (str, len) -> str.length() == len;
        result = checkLength.test("hola", 4);
        System.out.println("¿Es igual?: " + result);
    }
}
