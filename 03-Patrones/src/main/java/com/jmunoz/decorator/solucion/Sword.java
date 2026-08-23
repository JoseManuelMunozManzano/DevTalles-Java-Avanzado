package com.jmunoz.decorator.solucion;

public class Sword implements Weapon {

    @Override
    public void attack() {
        System.out.println("Ataque básico con espada");
    }
}
