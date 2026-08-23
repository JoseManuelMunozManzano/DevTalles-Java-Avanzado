package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

// Uso de schedulers teniendo dos fuentes de datos (dos observables)
// Cada fuente de datos se ejecuta en un hilo distinto.
// El merge() al final también se ejecuta en un hilo distinto.
// NOTA: algunos operadores (delay, interval, timer, etc.) tienen sus propios Schedulers internos
//      y pueden “mover” el flujo a otro hilo automáticamente.
public class Lec13SchedulersDosFuentes {
    static void main() throws InterruptedException {
        List<String> students = Arrays.asList("Ana", "Luís", "Carlos", "Sofia");
        List<String> teachers = Arrays.asList("Prof. Gómez", "Prof. Díaz", "Prof. Luís");

        String searchQuery = "Luís";

        Observable<String> studentSearch = Observable.fromIterable(students)
                .filter(name -> name.contains(searchQuery))
                .delay(500, TimeUnit.MILLISECONDS)  // simula búsqueda lenta
                .subscribeOn(Schedulers.io())   // hilo para tareas IO
                .doOnNext(s -> System.out.println("Estudiante encontrado: " + s +
                        " en hilo: " + Thread.currentThread().getName()));

        Observable<String> teacherSearch = Observable.fromIterable(teachers)
                .filter(name -> name.contains(searchQuery))
                .delay(700, TimeUnit.MILLISECONDS)  // simula búsqueda un poco más lenta
                .subscribeOn(Schedulers.computation())   // hilo para tareas computacionales
                .doOnNext(s -> System.out.println("Profesor encontrado: " + s +
                        " en hilo: " + Thread.currentThread().getName()));

        Observable.merge(studentSearch, teacherSearch)
                .observeOn(Schedulers.single())         // Mostrar resultados ordenados
                .subscribe(result -> System.out.println("Resultado final: " + result +
                        " en hilo: " + Thread.currentThread().getName()));

        // Esperamos a que terminen los procesos
        Thread.sleep(2000);
    }
}
