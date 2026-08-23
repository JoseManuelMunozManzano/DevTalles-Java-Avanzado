package com.jmunoz.singleton.problema;

public class Main {

    static void main() {
        IdGenerator gen1 = new IdGenerator();
        IdGenerator gen2 = new IdGenerator();

        // Como tenemos dos instancias de IdGenerator(), nos repite el ID
        // Queremos que no los repita.
        // Vamos a solucionarlo usando el patrón Singleton, pero la forma
        // más fácil es simplemente usar solo una instancia e inyectarla
        // también en Enemy, es decir, usar new Enemy(gen1);
        Player player = new Player(gen1);       // ID 1
        Enemy enemy = new Enemy(gen2);          // ID 1 (repetido!!!)

        player.showId();
        enemy.showId();
    }
}
