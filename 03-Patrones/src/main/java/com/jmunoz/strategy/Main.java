package com.jmunoz.strategy;

import com.jmunoz.strategy.solucion.*;

public class Main {

    static void main() {
        GameCharacter archer = new Archer("Robin");
        GameCharacter mage = new Mage("Gandalf");
        GameCharacter warrior = new Warrior("Conan");

        archer.attack();
        mage.attack();
        warrior.attack();

        // Damos un nuevo comportamiento al arquero en tiempo de ejecución, que ahora puede usar magia.
        archer.setAttackStrategy(new MagicAttack());
        archer.attack();
    }
}
