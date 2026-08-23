package com.jmunoz.sec01;

import com.jmunoz.sec01.queue.Queue;

public class Lec08Queue {

    static void main() {
        Queue<Integer> numbers = new Queue<>();
        numbers.enqueue(10);
        numbers.enqueue(20);
        numbers.enqueue(30);

        numbers.print();

        System.out.println("Ver primero de la fila " + numbers.peek());
        System.out.println("Eliminar el primero de la fila " + numbers.dequeue());

        numbers.print();

        Queue<String> names = new Queue<>();
        names.enqueue("Adriana");
        names.enqueue("Faber");
        names.enqueue("Ferney");

        names.print();
    }
}
