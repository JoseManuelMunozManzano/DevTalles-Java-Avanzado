package com.jmunoz.factorymethod.solucion;

// Desacoplamos con respecto a lo que teníamos en el paquete problema, clase Game.
public class Troll extends Enemy {

    public Troll() {
        // Aprovechamos el constructor para setear el nombre.
        this.name = "Troll";
    }

    @Override
    public void attack() {
        System.out.println(name + " golpea con su maza");
    }
}
