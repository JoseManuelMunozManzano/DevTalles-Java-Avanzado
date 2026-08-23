package com.jmunoz.decorator.solucion;

public class FireDecorator extends WeaponDecorator{

    public FireDecorator(Weapon decoratedWeapon) {
        super(decoratedWeapon);
    }

    public void attack() {
        super.attack();
        System.out.println("Daño de fuego adicional");
    }
}
