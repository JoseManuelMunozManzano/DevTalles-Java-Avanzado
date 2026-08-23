package com.jmunoz.sec01.queue;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public class Queue<T> {
    // Lista doblemente enlazada.
    private final LinkedList<T> elements = new LinkedList<>();

    public void enqueue(T element) {
        elements.addLast(element);
        System.out.println("Elemento agregado: " + element);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public T peek() {
        if (isEmpty()) {
            // Excepción que se lanza cuando queremos acceder a un elemento
            // de una colección que está vacía.
            throw new NoSuchElementException("La cola está vacía");
        }
        return elements.getFirst();
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("La cola está vacía");
        }
        return elements.removeFirst();
    }

    public void print() {
        for (T element: elements) {
            System.out.println(element);
        }
    }
}
