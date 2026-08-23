package com.jmunoz.decorator.problema;

public class PoisonSword extends Sword {
    @Override
    public void attack() {
        super.attack();
        System.out.println("Daño de veneno adicional");
    }
}