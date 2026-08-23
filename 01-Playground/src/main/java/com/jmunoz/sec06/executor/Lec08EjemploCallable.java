package com.jmunoz.sec06.executor;

import java.util.concurrent.*;

// En un Callable tenemos que indicar qué se devuelve.
public class Lec08EjemploCallable implements Callable<Integer> {

    private int number1;
    private int number2;

    public Lec08EjemploCallable(int number1, int number2) {
        this.number1 = number1;
        this.number2 = number2;
    }

    // Y vemos como ahora el méto-do call() a implementar, ya devuelve un Integer.
    @Override
    public Integer call() throws Exception {
        System.out.println("Tarea: Iniciando suma...");
        Thread.sleep(1500);

        int sum = number1 + number2;

        System.out.println("Name: " + Thread.currentThread().getName());
        System.out.println("Tarea: Suma completada");

        return sum;
    }

    static void main() throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        Callable<Integer> sumTask = new Lec08EjemploCallable(5, 60);

        // El méto-do submit() puede ejecutarse con un Runnable o un Callable.
        // El resultado lo obtenemos usando un Future<T>, que sirve para eso, para
        // obtener resultados que se ejecutan en otro hilo.
        Future<Integer> result = executor.submit(sumTask);

        // isDone() verifica si la tarea ya terminó.
        // Podríamos poner una especie de spinner, para manejar tiempos de espera.
        while (!result.isDone()) {
            System.out.println("Procesando...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }

        // Con el méto-do get() obtenemos el resultado.
        System.out.println("Resultado = " + result.get());

        executor.shutdown();
    }
}
