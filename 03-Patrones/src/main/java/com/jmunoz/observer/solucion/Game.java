package com.jmunoz.observer.solucion;

public class Game {

    static void main() {
        // Creamos un observable.
        Player player = new Player();

        // Añadimos los observadores.
        player.addObserver(new HealthBar());
        player.addObserver(new GameLogger());
        player.addObserver(new AchievementTracker());

        player.takeDamage(20);
        player.takeDamage(40);
    }
}
