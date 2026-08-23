package com.jmunoz.factorymethod.solucion;

// Desacoplamos con respecto a lo que teníamos en el paquete problema, clase Game.
public class Goblin extends Enemy {

    public Goblin() {
        // Aprovechamos el constructor para setear el nombre.
        this.name = "Goblin";
    }

    @Override
    public void attack() {
        System.out.println(name + " lanza un ataque rápido");
    }
}
