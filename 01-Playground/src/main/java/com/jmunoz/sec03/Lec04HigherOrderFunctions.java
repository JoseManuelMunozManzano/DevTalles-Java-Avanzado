package com.jmunoz.sec03;

// Ejemplo de funciones superiores.
public class Lec04HigherOrderFunctions {

    static void main() {
        // Notar como pasamos como parámetro la función lambda que realiza una multiplicación.
        // Esa función es la implementación del méto-do abstracto operate() de la interface Operation.
        applyOperation(6, 2, (x, y) -> x * y);
    }

    static void applyOperation(int x, int y, Operation op) {
        // Utilizamos la función que se pasa por parámetro.
        int result = op.operate(x, y);
        // NOTA: En teoría esto no sería una función pura al utilizar System.out,
        // ya que se supone que esto es un efecto colateral.
        System.out.println("El resultado de la operación es: " + result);
    }
}
