package com.jmunoz.sec01.stack;

import java.util.ArrayList;
import java.util.List;

public class Stack<T> {
    private final List<T> elements = new ArrayList<>();

    public void push(T element) {
        elements.add(element);
        System.out.println("Elemento agregado: " + element);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    // Devuelve el último elemento, pero sin quitarlo.
    // Sirve para saber cuál es el último elemento.
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return elements.getLast();
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return elements.removeLast();
    }

    public void print() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }

        for (T element: elements) {
            System.out.println(element);
        }
    }
}
