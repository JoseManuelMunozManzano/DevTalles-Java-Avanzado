package com.jmunoz.decorator.solucion;

public class Game {
    static void main() {
        Weapon sword = new Sword();
        sword.attack();

        System.out.println("----------------------------------");

        // Añadimos funcionalidades en tiempo de ejecución.
        Weapon fireSword = new FireDecorator(sword);
        fireSword.attack();

        System.out.println("----------------------------------");

        // Añadimos funcionalidades en tiempo de ejecución.
        Weapon deadlySword = new PoisonDecorator(fireSword);
        deadlySword.attack();
    }
}
