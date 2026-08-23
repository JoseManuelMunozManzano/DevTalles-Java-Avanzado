package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class Lec05SensorTemperatura {

    static void main() throws InterruptedException {
        // Vamos a repetir una emisión de temperaturas a lo largo del tiempo, en intervalos de 1sg de forma infinita.
        // Esto emula recibir de un sensor de temperaturas, cada sg, una lectura.
        Observable<Long> interval = Observable.interval(1, TimeUnit.SECONDS);

        Observable<Double> temperatureStream = interval.map(
                _ -> {
                    // Math.random() devuelve un número entre 0 y 1.
                    // Al final, lo que queremos es crear una temperatura entre 20 y 35.
                    double temp = 20 + (Math.random() * 15);
                    System.out.println("Temperatura actual: " + temp);
                    return temp;
                }
        );

        // El observer que se suscribe al observable.
        temperatureStream
                .filter(temp -> temp > 30)
                .subscribe(
                        item -> System.out.println("Alerta. Temperatura alta: " + item),
                        throwable -> System.out.println(throwable.getMessage())
                );

        // Dormimos el hilo main.
        // Cuando pasen los 10sg termina el programa.
        // Si no dormimos el hilo principal, el programa termina automáticamente.
        Thread.sleep(10000);
    }
}
