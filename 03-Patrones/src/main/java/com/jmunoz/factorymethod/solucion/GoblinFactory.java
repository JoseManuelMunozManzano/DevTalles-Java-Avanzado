package com.jmunoz.factorymethod.solucion;

// Clase concreta que devuelve instancias de enemigos Goblin.
public class GoblinFactory extends EnemyFactory {

    @Override
    public Enemy createEnemy() {
        return new Goblin();
    }
}
