package com.jmunoz.sec01;

public class Lec04GenericoEnClaseNoGenerica {

    static void main() {
        printItem("José Manuel");
        printItem(10);

        printItem("José Manuel", "nombre");
        printItem(48, "edad");
    }

    // Así es como, en una clase no genérica, podemos tener un méto-do genérico.
    // Si la clase fuera genérica no haría falta el <T> entre el static y el void.
    public static <T> void printItem(T value) {
        System.out.println(value);
    }

    public static <T, K> void printItem(T value, K key) {
        System.out.println(key + ": " + value);
    }
}
