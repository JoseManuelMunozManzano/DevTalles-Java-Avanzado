package com.jmunoz.factorymethod.solucion;

public class Dragon extends Enemy {

    public Dragon() {
        // Aprovechamos el constructor para setear el nombre.
        this.name = "Dragón";
    }

    @Override
    public void attack() {
        System.out.println(name + " escupe fuego desde lo alto");
    }
}
