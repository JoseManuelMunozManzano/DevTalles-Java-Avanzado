package com.jmunoz.sec06.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec02ThreadVsExecutor {

    static void main() {

        // Creación de hilos usando Thread.
        // Cada pasada del bucle genera un hilo.
        System.out.println("Con Thread--------------");
        for (int i = 1; i < 4; i++) {
            new Thread(
                    () -> System.out.println("Tarea A Thread " + Thread.currentThread().getName())
            ).start();
        }

        // Creación de hilos usando ExecutorService.
        // Controlamos y reutilizamos hilos (solo tenemos 2 para un bucle de 3 pasadas)
        System.out.println("Con Executor--------------");
        ExecutorService executor = Executors.newFixedThreadPool(2);
        for (int i = 1; i < 4; i++) {
            executor.execute( () -> System.out.println("Tarea B Executor " + Thread.currentThread().getName()));
        }
        executor.shutdown();
    }
}
