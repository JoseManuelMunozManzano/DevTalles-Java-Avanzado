package com.jmunoz.sec03;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Lec07Consumer {

    static void main() {
        // Es una interface funcional que admite un parámetro y no devuelve nada.
        // El méto-do que utiliza consumer para ejecutar la función lambda es accept().
        Consumer<String> printUpper = s -> System.out.println(s.toUpperCase());
        printUpper.accept("Buenas tardes");

        // Existe una variable llamada BiConsumer.
        // Simplemente, en vez de pasarle un parámetro, se le pasan 2.
        BiConsumer<String, Integer> repeat = (word, times) -> {
            for (int i=0; i<times; i++) {
                System.out.println(word);
            }
        };
        repeat.accept("Hola", 3);
    }
}
