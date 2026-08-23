package com.jmunoz.singleton.problema;

public class Player {
    private int id;

    public Player(IdGenerator generator) {
        this.id = generator.generateId();
    }

    public void showId() {
        System.out.println("Jugador con ID: " + id);
    }
}
