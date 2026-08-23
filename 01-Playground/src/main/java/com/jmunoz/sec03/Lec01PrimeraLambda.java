package com.jmunoz.sec03;

public class Lec01PrimeraLambda {

    static void main() {
        // Implementamos una clase anónima de la interface, asignándola a una variable.
        Operation operation = new Operation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };

        // Usamos la función a partir de la variable.
        System.out.println(operation.operate(10, 20));

        // Lo mismo que hicimos con la variable operation, pero usando
        // la forma que provee Java para crear lambdas.
        // Lo que hacemos es utilizar una interface para generar diferentes implementaciones del
        // méto-do operate().
        //
        // ¿Se entiende ya por qué solo puede existir un méto-do abstracto en la interface Operation?
        // Con un méto-do abstracto, la lambda hace referencia a operate()
        // Pero si hubiera más de un méto-do abstracto, ¿a cuál de ellos haría referencia la lambda?
        Operation multiply = (a, b) -> a * b;
        System.out.println(multiply.operate(10, 20));

        Operation subtract = (a, b) -> a - b;
        System.out.println(subtract.operate(20, 2));

        // Ejemplo de lambda con cuerpo.
        Operation divide = (a, b) -> {
            if (b == 0) return 0;
            return a / b;
        };
        System.out.println(divide.operate(20, 0));
        System.out.println(divide.operate(20, 2));
    }
}