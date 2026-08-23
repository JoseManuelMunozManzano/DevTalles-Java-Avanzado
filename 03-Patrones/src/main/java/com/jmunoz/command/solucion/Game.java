package com.jmunoz.command.solucion;

import java.util.Scanner;

public class Game {

    static void main() {
        // Esta parte corresponde a la gestión del patrón Command.
        Player player = new Player("José Manuel");

        Command attack = new AttackCommand(player);
        Command defend = new DefendCommand(player);
        Command useItem = new UseItemCommand(player);
        Command run = new RunCommand(player);

        InputHandler inputHandler = new InputHandler();

        inputHandler.bind("A", attack);
        inputHandler.bind("D", defend);
        inputHandler.bind("I", useItem);
        inputHandler.bind("R", run);

        // Esta parte es la entrada del usuario
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- DEMOSTRACIÓN DEL PATRÓN COMMAND CON UNDO ---");
        System.out.println("Comandos: A (Atacar), D (Defender), I (Item), R (Correr)");
        System.out.println("Escribe 'U' para deshacer la última acción");
        System.out.println("Escribe 'SALIR' para terminar");

        while (true) {
            System.out.print("Ingresa una acción: ");
            String input = scanner.nextLine().toUpperCase();

            if (input.equals("SALIR")) {
                break;
            } else if (input.equals("U")) {
                inputHandler.undoLastCommand();
            } else {
                inputHandler.handleInput(input);
            }

            System.out.println("---------------------------------------");
        }
        scanner.close();
    }
}
