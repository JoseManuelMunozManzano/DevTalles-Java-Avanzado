package com.jmunoz.observer.solucion;

import java.util.ArrayList;
import java.util.List;

public class Player implements Subject{

    private int health;
    private List<Observer> observers = new ArrayList<>();

    public void takeDamage(int damage) {
        this.health -= damage;
        System.out.println("El jugador recibió " + damage + " de daño. Salud actual: " + health);
        notifyObservers();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    // Este es el méto-do que notifica a todos los observadores el estado de la salud.
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            // Los observadores tienen que tener este méto-do update()
            observer.update(health);
        }
    }
}
