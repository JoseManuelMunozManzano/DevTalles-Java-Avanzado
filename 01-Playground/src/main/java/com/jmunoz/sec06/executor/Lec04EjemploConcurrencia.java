package com.jmunoz.sec06.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lec04EjemploConcurrencia {

    static void main() throws InterruptedException {

        System.out.println("Ejecutando newSingleThreadExecutor");
        ExecutorService single = Executors.newSingleThreadExecutor();

        long start = System.currentTimeMillis();

        single.submit(() -> task("Tarea A"));
        single.submit(() -> task("Tarea B"));
        single.submit(() -> task("Tarea C"));

        single.shutdown();

        // Espera, un máximo de un minuto, hasta que se termine de completar la ejecución de las tareas.
        // Si pasa del minuto, las tareas se siguen ejecutando en un segundo plano.
        if (single.awaitTermination(1, TimeUnit.MINUTES)) {
            System.out.println("Tareas demoradas, forzando salida");
            single.shutdown();
        }

        long end = System.currentTimeMillis();

        System.out.println("Tiempo total: " + (end - start) + "ms");
    }

    // Creación de la tarea
    public static void task(String name) {
        System.out.println("Iniciando la tarea " + Thread.currentThread().getName());
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Tarea completada en el hilo " + Thread.currentThread().getName());
    }
}
