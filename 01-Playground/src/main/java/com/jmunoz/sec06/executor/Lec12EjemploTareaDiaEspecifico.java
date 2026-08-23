package com.jmunoz.sec06.executor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

// Para poder ejecutar una tarea un día específico, necesitamos calcular matemáticamente
// ese día.
public class Lec12EjemploTareaDiaEspecifico {

    static void main() {
        // El día/hora que queremos que se ejecute nuestra tarea.
        LocalDateTime dateTime = LocalDateTime.of(2026, 8, 7, 17, 55, 20);
        // El día/hora actual.
        LocalDateTime now = LocalDateTime.now();

        // Calculamos la diferencia en milisegundos.
        long delay = Duration.between(now, dateTime).toMillis();
        if (delay < 0) {
            System.out.println("La fecha ya pasó...");
            return;
        }

        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(1);

        executorService.schedule(() -> {
            System.out.println("Tarea ejecutada");
            executorService.shutdown();
        }, delay, TimeUnit.MILLISECONDS);   // Y aquí también milisegundos, igual que arriba.
    }
}
