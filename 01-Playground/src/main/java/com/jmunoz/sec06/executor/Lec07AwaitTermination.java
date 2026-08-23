package com.jmunoz.sec06.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lec07AwaitTermination {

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
                    // Este tiempo de espera hace que awaitTermination() termine mal.
                    // Porque estamos diciendo que tarda 1 sg en hacer el shutdown de la tarea.
                    // Si este tiempo es igual o superior al indicado en awaitTermination(),
                    // como es el caso, falla el awaitTermination().
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException error) {
                        return;
                    }
                    return;
                }

                System.out.println("Tarea Finalizada");
            });
        }

        Thread.sleep(5000);

        boolean error = true;

        if (error) {
            System.out.println("Situación crítica");
            executor.shutdownNow();
        } else {
            System.out.println("Finalización ordenada");
            executor.shutdown();
        }

        // awaitTermination() espera un cierto tiempo límite a que terminen todas las tareas activas.
        //  Nos sirve para saber si, durante la terminación de esas tareas, ha ocurrido un error.
        if (executor.awaitTermination(1, TimeUnit.SECONDS)) {
            System.out.println("Tareas finalizadas correctamente");
        } else {
            System.out.println("Las tareas NO finalizaron correctamente");
        }
    }
}
