package com.jmunoz.observer.solucion;

public class AchievementTracker implements Observer {

    @Override
    public void update(int health) {
        if (health < 50) {
            System.out.println("Logro desbloqueado: ¡Estás herido, pero sigues en pie!");
        }
    }
}
