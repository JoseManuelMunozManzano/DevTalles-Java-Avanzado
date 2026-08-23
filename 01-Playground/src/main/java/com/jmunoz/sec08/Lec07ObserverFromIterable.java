package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

// Vamos a ponernos del lado de los observers, y vamos a trabajar con el méto-do fromIterable(), para listas.
public class Lec07ObserverFromIterable {

    static void main() {
        // Si indicamos just(), al suscribirnos recibimos un solo dato con to-do el array:
        //     Recibí: [HTML, CSS, JAVA, C]
        //     Fin
        Observable<List<String>> courseStreamJust = Observable.just(Arrays.asList("HTML", "CSS", "JAVA", "C"));

        subscriber(courseStreamJust);

        // Si lo que queremos es iterar sobre los elementos de la lista, usaremos fromIterable() y el tipo
        // de Observable ya no es una List<String>>, sino solo String
        // Ahora el resultado es:
        //     Recibí: HTML
        //     Recibí: CSS
        //     Recibí: JAVA
        //     Recibí: C
        //     Fin
        Observable<String> courseStreamFromIterable = Observable.fromIterable(Arrays.asList("HTML", "CSS", "JAVA", "C"));

        subscriber(courseStreamFromIterable);

        // null no está permitido como valor emitido por un Observable.
        // El resultado es:
        //     Recibí: HTML
        //     Recibí: CSS
        //     The iterator returned a null value
        // Notar que no se ejecuta el onComplete() ni tampoco se genera un error, solo termina abruptamente.
        Observable<String> courseStreamWithNull = Observable.fromIterable(Arrays.asList("HTML", "CSS", null, "C"));

        subscriber(courseStreamWithNull);

        // Para corregir el null, podemos trabajar con un stream y hacer un filter
        // El resultado es:
        //     Recibí: HTML
        //     Recibí: CSS
        //     Recibí: C
        //     Fin
        Observable<String> courseStreamWithNullAndStream = Observable.fromIterable(Arrays.asList("HTML", "CSS", null, "C")
                .stream().filter(Objects::nonNull).toList()
        );

        subscriber(courseStreamWithNullAndStream);
    }

    private static void subscriber(Observable<?> observable) {
        observable.subscribe(
                item -> System.out.println("Recibí: " + item),
                error -> System.out.println(error.getMessage()),
                () -> System.out.println("Fin")
        );
    }
}
