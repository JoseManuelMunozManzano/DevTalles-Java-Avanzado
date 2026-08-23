package com.jmunoz.sec08;

import io.reactivex.rxjava3.subjects.PublishSubject;

import java.util.Scanner;

// Ejemplo de PublishSubject
public class Lec04ReactiveScanner {

    static void main() {
        // Es un observable, pero que  emite valores a medida que se van ingresando.
        PublishSubject<String> inputStream = PublishSubject.create();

        // Aquí el observer, el que se suscribe.
        inputStream.subscribe(
                item -> System.out.println("Recibido: " + item.toUpperCase()),
                error -> System.out.println(error.getMessage()),
                () -> System.out.println("Finalizado...")       // Este es el onComplete()
        );

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa un texto o 'salir' para terminar la app");

        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("salir")) {
                inputStream.onComplete();
                break;
            }

            inputStream.onNext(input);
        }

        scanner.close();
    }
}
