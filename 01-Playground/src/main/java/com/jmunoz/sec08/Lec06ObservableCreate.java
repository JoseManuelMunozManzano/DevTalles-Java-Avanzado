package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.ObservableOnSubscribe;

import java.util.Scanner;

public class Lec06ObservableCreate {

    static void main() {

        ObservableOnSubscribe<String> subscribe = emitter -> {
            Scanner scanner = new Scanner(System.in);
            String input;
            while (true) {
                System.out.println("Ingrese un nombre... o 'salir' para dejar la app");
                input = scanner.nextLine();
                if (input.equalsIgnoreCase("salir")) {
                    scanner.close();
                    break;
                }
                emitter.onNext(input);
            }
        };

        // Este méto-do estático recibe un ObservableOnSubscribe de tipo genérico.
        // Se puede hacer como lambda directamente en el méto-do create(), pero hemos
        // decidido hacerlo aparte.
        Observable<String> names = Observable.create(subscribe);

        // Nos suscribimos.
        names.subscribe(
                item -> System.out.println("Name: " + item)
        );
    }
}
