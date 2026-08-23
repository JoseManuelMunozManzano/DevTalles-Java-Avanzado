package com.jmunoz.sec06.executor;

import java.util.Timer;
import java.util.TimerTask;

public class Lec10EjemploTimer {

    // Timer es un enfoque más antiguo que ScheduledExecutorService, y vale para lo mismo,
    // para programar tareas. Pero es menos flexible.
    static void main() {
        Timer timer = new Timer();

        // No acepta Runnable ni Callable, sino que hay que pasarle una clase TimerTask()
        // en la que tenemos que sobreescribir el méto-do run().
        // Tenemos que indicar el tiempo que hay que esperar a que se ejecute en milisegundos.
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Tarea de dos segundos");
                // Tenemos que cerrar el timer aquí dentro (no vale fuera), usando el méto-do cancel().
                timer.cancel();
            }
        }, 2000);

        // Si se ejecuta el cancel() aquí, la tarea se va a cancelar antes de que se ejecute.
//        timer.cancel();
    }
}
