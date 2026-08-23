package com.jmunoz.factorymethod.solucion;

// Clase concreta que devuelve instancias de enemigos Dragon.
public class DragonFactory extends EnemyFactory {

    @Override
    public Enemy createEnemy() {
        return new Dragon();
    }
}
