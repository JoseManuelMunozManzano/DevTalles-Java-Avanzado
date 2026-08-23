package com.jmunoz.sec06.executor;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Lec11EjemploTareaRecurrente {

    static void main() {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(1);

        Runnable task = new Runnable() {
            int counter = 0;

            @Override
            public void run() {
                System.out.println("Enviando recordatorio...");
                counter++;
                if (counter > 3) {
                    System.out.println("Se enviaron todos los recordatorios");
                    executorService.shutdown();
                }
            }
        };

        // Con el méto-do scheduleAtFixedRate podemos ejecutar tareas de manera recurrente.
        // Se le puede pasar un Runnable o un Callable.
        // Indicamos desde el momento que se ejecute, cada x unidad de tiempo se volverá a ejecutar.
        // En nuestro ejemplo sería, ejecutar en el momento 0 que se lance la aplicación, esperar 3sg
        // y volver a ejecutar.
        // Así estará infinitamente si queremos, aunque, como en este ejemplo, podemos aplicar lógica
        // para que termine.
        executorService.scheduleAtFixedRate(task, 0, 3, TimeUnit.SECONDS);
    }
}
