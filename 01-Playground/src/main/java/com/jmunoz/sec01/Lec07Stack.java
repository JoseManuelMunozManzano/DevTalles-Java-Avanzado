package com.jmunoz.sec01;

import com.jmunoz.sec01.stack.Stack;

public class Lec07Stack {

    static void main() {
        Stack<Integer> integerStack = new Stack<>();

        integerStack.push(1);
        integerStack.push(2);

        integerStack.print();
        System.out.println("Elemento en la cima " + integerStack.peek());

        System.out.println();

        Stack<String> names = new Stack<>();
        names.push("José");
        names.push("Adriana");
        names.push("Maricarmen");

        System.out.println("Eliminar un elemento: " + names.pop());
        names.print();

    }
}
