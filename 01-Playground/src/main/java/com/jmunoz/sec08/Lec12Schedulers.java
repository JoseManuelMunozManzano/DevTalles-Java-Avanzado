package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class Lec12Schedulers {

    static void main() throws InterruptedException {
        // Con un Scheduler, puedo decidir en qué hilo ejecutar cada
        // uno de los operadores (en este caso el map() y subscribe()).
        // doOnNext es una función auxiliar que se usa para ejecutar una acción secundaria, cada vez que
        //    se emite un valor. Sirve para depurar nuestro código.
        //
        // En este ejemplo, la emisión y el mapeo se ejecutan en hilos diferentes.
        // Como solo tenemos una fuente de datos, solo puede haber un subscribeOn()
        // Sí que puede haber varios observeOn()
        Observable.just("Hola")
                // Cambiamos de hilo
                .subscribeOn(Schedulers.io())
                .doOnNext(string -> System.out.println(string + " Just: " + Thread.currentThread().getName()))
                // Cambiamos de hilo
                .observeOn(Schedulers.computation())
                .map(s -> s + " mundo")
                .doOnNext(string -> System.out.println("Map: " + Thread.currentThread().getName()))
                .subscribe(s -> System.out.println("Resultado: " + s + " " + Thread.currentThread().getName()));

        // Espero en el hilo principal hasta que terminen los otros hilos.
        Thread.sleep(1000);
    }
}
