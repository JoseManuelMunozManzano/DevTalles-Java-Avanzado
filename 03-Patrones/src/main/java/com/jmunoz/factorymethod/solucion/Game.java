package com.jmunoz.factorymethod.solucion;

public class Game {

    static void main() {
        // Notar que siempre trabajamos con clases abstractas, no con clases concretas.
        EnemyFactory goblinFactory = new GoblinFactory();
        EnemyFactory dragonFactory = new DragonFactory();

        // Usando las clases abstractas, creamos instancias.
        Enemy goblin = goblinFactory.createEnemy();
        Enemy dragon = dragonFactory.createEnemy();

        goblin.attack();
        dragon.attack();
    }
}
