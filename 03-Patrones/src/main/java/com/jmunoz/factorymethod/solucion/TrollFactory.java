package com.jmunoz.factorymethod.solucion;

// Clase concreta que devuelve instancias de enemigos Troll.
public class TrollFactory extends EnemyFactory {

    @Override
    public Enemy createEnemy() {
        return new Troll();
    }
}
