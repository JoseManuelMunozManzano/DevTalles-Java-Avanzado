package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;

// Ejemplo con Observable
public class Lec03ReactiveIntro {

    static void main() {
        // Observable es la clase principal que tiene RxJava. Representa un flujo de datos.
        // El méto-do just() es estático que crea un Observable y emite secuencialmente los elementos que tiene.
        Observable<String> courseStream = Observable.just("HTML", "CSS", "JAVA", "C");

        // El observer, que es el que se suscribe al observable.
        // Gestionamos tanto el recibir correctamente el elemento, como un error.
        // También podemos indicar un mensaje final cuando se ha completado la emisión del flujo.
        courseStream.subscribe(
                item -> System.out.println("Recibido: " + item),
                error -> System.out.println(error.getMessage()),
                () -> System.out.println("Finalizado...")
        );
    }
}
