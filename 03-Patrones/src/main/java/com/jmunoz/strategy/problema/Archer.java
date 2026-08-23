package com.jmunoz.strategy.problema;

public class Archer {
    private String name;

    public Archer(String name) {
        this.name = name;
    }

    public void attack() {
        System.out.println(name + " dispara una flecha");
    }

    // El problema es que quiero que el arquero también pueda usar magia.
    // Aquí el ataque está totalmente acoplado, dependiente del arquero.
}
