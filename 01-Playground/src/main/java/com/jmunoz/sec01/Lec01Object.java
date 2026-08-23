package com.jmunoz.sec01;

public class Lec01Object {

    // Vemos el uso de la superclase Object.
    static void main() {
        Object number = Integer.valueOf(10);
        number = "Hola!";       // Hemos cambiado el tipo!

        System.out.println(number);
    }
}
