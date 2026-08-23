package com.jmunoz.sec06.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec03TiposDeExecutor {

    static void main() {

        // Creamos una tarea.
        Runnable task = () -> {
            System.out.println("Ejecutando la tarea " + Thread.currentThread().getName());
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("Tarea completada en el hilo " + Thread.currentThread().getName());
        };

        // 1
        // Número fijo de hilos que se reutilizan. Si están todos ocupados, se espera.
        System.out.println("Ejecutando newFixedThreadPool");
        ExecutorService fixedPool = Executors.newFixedThreadPool(2);
        for (int i = 1; i <= 5; i++) {
            fixedPool.execute(task);
        }
        fixedPool.shutdown();

        // 2
        // Creamos tantos hilos como sean necesarios. Si tenemos los hilos ocupados y llega una nueva
        // tarea, se crea un nuevo hilo. La idea es no esperar.
        System.out.println("Ejecutando newCachedThreadPool");
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        for (int i = 1; i <= 5; i++) {
            cachedPool.execute(task);
        }
        cachedPool.shutdown();

        // 3
        // Solo creamos un hilo y se reutiliza.
        System.out.println("Ejecutando newSingleThreadPool");
        ExecutorService single = Executors.newSingleThreadExecutor();
        for (int i = 1; i <= 5; i++) {
            single.execute(task);
        }
        single.shutdown();
    }
}
