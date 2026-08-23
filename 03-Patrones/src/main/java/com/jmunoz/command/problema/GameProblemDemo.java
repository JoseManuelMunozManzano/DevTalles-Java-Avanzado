package com.jmunoz.command.problema;

import java.util.Scanner;

public class GameProblemDemo {

    static void main() {
        Player player = new Player("Carlos el Inmortal");
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- DEMOSTRACIÓN DEL PROBLEMA (Acoplamiento Directo) ---");
        System.out.println("Comandos: A (Atacar), D (Defender), I (Item), R (Correr). Escribe 'salir' para terminar");

        while (true) {
            System.out.print("Ingresa una acción: ");
            String input = scanner.nextLine().toUpperCase();

            if (input.equals("SALIR")) {
                break;
            }

            // Problemas:
            // - Estamos mezclando el manejo de entradas (input) con la lógica de la ejecución.
            // - Si queremos añadir otra acción, tenemos que modificar la estructura condicional.
            //      Esto rompe con SOLID, en concreto con Open/Close
            if (input.equals("A")) {
                player.attack();
            } else if (input.equals("D")) {
                player.defend();
            } else if (input.equals("I")) {
                player.useItem();
            } else if (input.equals("R")) {
                player.run();
            } else {
                System.out.println("Acción no existente: " + input);
            }
            System.out.println("---------------------------------------");
        }
        scanner.close();
    }
}
