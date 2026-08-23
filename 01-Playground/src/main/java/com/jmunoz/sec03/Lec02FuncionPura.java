package com.jmunoz.sec03;

import java.util.function.Function;

// Las funciones puras no modifican el mundo exterior y, dada una entrada, siempre devuelve la misma salida.
public class Lec02FuncionPura {

    static void main() {
        // En Function<Integer, Integer> el primer Integer es el parámetro y el segundo
        // Integer es lo que se va a devolver.
        // Esto es una función pura, porque si siempre paso un 4, siempre obtendremos un 8.
        Function<Integer, Integer> multiply = (num) -> num * 2;

        // El méto-do apply() es el métdo-do abstracto que tiene la clase Function (igual que en
        // Lec01PrimeraLambda teníamos la clase Operation con el méto-do operate()
        var result = multiply.apply(4);
        System.out.println(result);
    }
}
