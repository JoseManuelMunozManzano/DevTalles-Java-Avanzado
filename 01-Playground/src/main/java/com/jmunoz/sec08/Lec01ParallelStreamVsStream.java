package com.jmunoz.sec08;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class Lec01ParallelStreamVsStream {

    static void main() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        long start = System.currentTimeMillis();

        // Solo activar uno de los dos para ver las diferencias.
//        withStream(numbers);
        withParallelStream(numbers);

        long end = System.currentTimeMillis();
        System.out.println("Tiempo total (secuencial): " + (end - start) + " ms");
    }

    // Se ejecuta ordenado y cada elemento de la lista tarda 1sg, así que el total son 5sg.
    static void withStream(List<Integer> numbers) {
        numbers.stream().map(n -> {
            try {
                // Thread.sleep(1000);
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
            }
            System.out.println("Procesando número: " + n);
            return n * 2;
        }).forEach(System.out::println);
    }

    // Se ejecuta desordenado (en paralelo en diferentes hilos) y en apenas 1 sg.
    static void withParallelStream(List<Integer> numbers) {
        numbers.parallelStream().map(n -> {
            try {
                // Thread.sleep(1000);
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
            }
            System.out.println("Procesando número: " + n);
            return n * 2;
        }).forEach(System.out::println);
    }
}
