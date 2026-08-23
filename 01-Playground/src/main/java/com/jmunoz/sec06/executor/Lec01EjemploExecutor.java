package com.jmunoz.sec06.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec01EjemploExecutor {

    static void main() {
        // Vamos a gestionar 2 hilos.
        // Aquí creamos un pool de dos hilos.
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // El méto-do execute() recibe un Runnable y ejecuta un hilo.
        // Aquí ejecutamos tareas en alguno de los hilos del pool.
        executor.execute(() -> System.out.println("Tarea A " + Thread.currentThread().getName()));
        executor.execute(() -> System.out.println("Tarea B " + Thread.currentThread().getName()));
        executor.execute(() -> System.out.println("Tarea C " + Thread.currentThread().getName()));

        // Finalizamos la ejecución de tareas (espera que termine y cierra el recurso)
        // Después de esta instrucción ya no podemos ejecutar más tareas.
        executor.shutdown();
    }
}
