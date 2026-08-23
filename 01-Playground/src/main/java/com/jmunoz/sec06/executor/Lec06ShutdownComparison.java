package com.jmunoz.sec06.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec06ShutdownComparison {

    static void main() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i < 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Tarea Iniciando con Executor " + taskId
                        + " " + Thread.currentThread().getName());
                try {
                    // Simulación de tiempo en espera API
                    Thread.sleep(4000);
                } catch (InterruptedException e) {
                    System.out.println("Tarea " + taskId + " fue interrumpida");
                    return;
                }

                System.out.println("Tarea Finalizada");
            });
        }

        Thread.sleep(5000);

        // Supongamos que en vez de true hay una llamada a una función que devuelve true.
        boolean error = true;

        if (error) {
            System.out.println("Situación crítica");
            // Se finalizan inmediatamente todas las tareas en ejecución, enviando la excepción
            // InterruptedException, y devuelve una lista con aquellas tareas que no se iniciaron.
            executor.shutdownNow();
        } else {
            System.out.println("Finalización ordenada");
            // No finaliza ningún hilo que esté en ejecución, sino que deja que terminen.
            // Las tareas no empezadas, no se inician.
            executor.shutdown();
        }
    }
}
