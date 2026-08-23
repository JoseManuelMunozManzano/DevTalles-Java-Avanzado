package com.jmunoz.sec03;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Lec08Function {

    static void main() {
        // Es una interface funcional que admite un parámetro y devuelve otro.
        // El méto-do que utiliza function para ejecutar la función lambda es apply().
        Function<String, Integer> stringLength = String::length;
        int length = stringLength.apply("Programación");
        System.out.println("La longitud es: " + length);

        // Existe una variable llamada BiFunction.
        // Simplemente, en vez de pasarle un parámetro, se le pasan 2 y devuelve algo.
        BiFunction<Integer, Integer, String> sumToString = (a, b) -> "Resultado: " + (a + b);
        String result =sumToString.apply(7, 5);
        System.out.println(result);
    }
}
