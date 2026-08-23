package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class Lec09CombinarObservables {

    static void main() throws InterruptedException {

        Observable<String> students = Observable.just("Mario", "Ana", "Juana", "Fernando")
                .delay(1, TimeUnit.SECONDS);
        Observable<String> teachers = Observable.just("Prof. Carlos", "Prof. Ana", "Prof. Juan", "Prof. Ricardo");

        // Combinar mismo tipo de Observables. Ejecución asíncrona
//        withMerge(students, teachers);

        // Combinar mismo tipo de Observables. Ejecución secuencial
//        withConcat(students, teachers);

        // Combinar diferentes tipos de observables
        Observable<Integer> ages = Observable.just(20, 30, 40, 50);
        withZip(students, ages);

        // Para que de tiempo a procesarse la información antes de que termine el hilo principal.
        Thread.sleep(2000);
    }

    private static void withZip(Observable<String> students, Observable<Integer> ages) {

        record Student (String name, int age) {}

        // Combinamos distintos tipos de flujos de datos (observables) usando el méto-do zip()
        // y nos suscribimos.
        // Indicamos como los queremos combinar, en este caso creando un objeto del record Student.
        // El resultado es una combinación de los valores de los distintos observables:
        //      Student[name=Mario, age=20]
        //      Student[name=Ana, age=30]
        //      Student[name=Juana, age=40]
        //      Student[name=Fernando, age=50]
        // Vemos que se respeta la secuencia.
        Observable.zip(students, ages, (name, age) -> new Student(name, age))
                .subscribe(student -> System.out.println(student));
    }

    private static void withConcat(Observable<String> students, Observable<String> teachers) {
        // Combinamos flujos de datos (observables) usando el méto-do concat() y nos suscribimos.
        // Es secuencial, es decir, que va a esperar que pase el delay del primer observable para emitir
        // sus datos y, luego, emitirá los datos del segundo observable.
        Observable.concat(students, teachers).subscribe(System.out::println);
    }

    private static void withMerge(Observable<String> students, Observable<String> teachers) throws InterruptedException {
        // Combinamos flujos de datos (observables) usando el méto-do merge() y nos suscribimos.
        // Es asíncrono, es decir, emite los valores en el orden en el que los va recibiendo.
        // Como el primer observable tiene el delay, primero mostrará los datos emitidos del segundo observable.
        // Pero no se bloquea.
        Observable.merge(students, teachers).subscribe(System.out::println);
    }
}
