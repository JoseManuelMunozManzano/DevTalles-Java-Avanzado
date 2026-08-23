package com.jmunoz.sec06.executor;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Lec09EjemploTareaProgramada {

    static void main() {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(2);

        // Este méto-do acepta un Runnable, que ya sabemos que no devuelve nada porque es de tipo void,
        // o un Callable, que si puede devolver información.
        // Tenemos que pasar a schedule() el tiempo y la unidad de medida de ese tiempo.
        // En este ejemplo la tarea se ejecuta cuando pasan 4 segundos, pero tras ejecutarse, el programa
        // sigue ejecutándose. No olvidar usar shutdown() para cerrar la aplicación.
        // La idea es cerrar cuando tengamos claro que el recurso no se va a utilizar más.
        executorService.schedule(() -> {
            System.out.println("Tarea después de 4 segundos");
            // El cierre podemos ponerlo aquí...
//            executorService.shutdown();
        }, 4, TimeUnit.SECONDS);

        // Se ejecuta cuando pasan 5 sg en total, no los 4 anteriores más unos nuevos 5 segundos (eso serían 9 sg)
        executorService.schedule(() -> {
            System.out.println("Tarea después de 5 segundos");
        }, 5, TimeUnit.SECONDS);

        // ...o aquí fuera. En función de si queremos ejecutar más tareas o no, irá en un sitio u otro.
        // En este caso, sería aquí.
        executorService.shutdown();
    }
}
