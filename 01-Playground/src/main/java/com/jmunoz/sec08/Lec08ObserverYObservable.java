package com.jmunoz.sec08;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;

import java.util.Arrays;

// Vemos la relación entre la interface Observer y Observable.
public class Lec08ObserverYObservable {

    static void main() {
        Observable<String> courseStream = Observable.fromIterable(Arrays.asList("HTML", "CSS", "JAVA", "C"));

        // Creamos una clase anónima haciendo new de una interface.
        // Vemos que los métodos a implementar es básicamente lo mismo que hacemos
        // cuando ejecutamos el méto-do subscribe() sobre un Observable.
        Observer<String> observer = new Observer<>() {

            // Podemos tener atributos
            private Disposable disposable;

            // Notar que onSubscribe() recibe un paraḿetro Disposable que NO puede ser null.
            // Con esto, se evitan errores en tiempo de ejecución del tipo NullPointerException.
            // Y también, viendo el código, sabemos que se espera algo que no puede ser null.
            @Override
            public void onSubscribe(@NonNull Disposable d) {
                // Ahora podemos usar nuestra variable local en toda la clase.
                this.disposable = d;
                System.out.println("Estoy suscrito al curso!!");
            }

            @Override
            public void onNext(String s) {
                // Ahora, gracias a mi variable local, puedo cancelar la suscripción cuando quiera.
                // Al cancelar la suscripción no se ejecuta onComplete().
                if (s.equalsIgnoreCase("C")) {
                    disposable.dispose();
                } else {
                    System.out.println("Recibí: " + s);
                }
            }

            @Override
            public void onError(@NonNull Throwable e) {
                System.out.println("Error: " + e.getMessage());
            }

            @Override
            public void onComplete() {
                System.out.println("Fin del Stream");
            }
        };

        // Podemos tener más observadores para el mismo observable.
        Observer<String> observer2 = new Observer2();

        // Ahora, cuando nos suscribimos al observable, ya podemos usar la implementación
        // de la interface Observer.
        courseStream.subscribe(observer);

        // Aquí nos suscribimos utilizando el segundo observer.
        courseStream.subscribe(observer2);
    }

    static class Observer2 implements Observer<String> {
        @Override
        public void onSubscribe(@NonNull Disposable d) {
            System.out.println("Observer2. Estoy suscrito al curso!!");
        }

        @Override
        public void onNext(String s) {
            System.out.println("Observer2. Recibí: " + s);
        }

        @Override
        public void onError(@NonNull Throwable e) {
            System.out.println("Observer2. Error: " + e.getMessage());
        }

        @Override
        public void onComplete() {
            System.out.println("Observer2. Fin del Stream");
        }
    }
}
