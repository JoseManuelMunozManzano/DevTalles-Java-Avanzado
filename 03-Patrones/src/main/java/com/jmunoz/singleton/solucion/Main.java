package com.jmunoz.singleton.solucion;

public class Main {

    static void main() {

        // No creamos ninguna instancia de IdGenerator() porque esto
        // ya lo gestiona tanto Player como Enemy.
        // IdGenerator es una clase que implementa el patrón Singleton.
        Player player1 = new Player();
        Player player2 = new Player();
        Player player3 = new Player();
        Enemy enemy1 = new Enemy();
        Enemy enemy2 = new Enemy();
        Enemy enemy3 = new Enemy();

        player1.showId();
        player2.showId();
        player3.showId();
        enemy1.showId();
        enemy2.showId();
        enemy3.showId();
    }
}
