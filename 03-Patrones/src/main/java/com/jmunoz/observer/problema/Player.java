package com.jmunoz.observer.problema;

public class Player {
    private int health;

    public Player(int health) {
        this.health = health;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        System.out.println("El jugador recibió " + damage + " de daño. Salud actual: " + health);

        // Notificar directamente a cada componente.
        updateHealthBar();
        logDamage();
        checkAchievements();
    }

    private void updateHealthBar() {
        System.out.println("Barra de salud actualizada: " + health);
    }

    private void logDamage() {
        System.out.println("Registro: salud del jugador =  " + health);
    }

    private void checkAchievements() {
        if (health < 50) {
            System.out.println("Logro desbloqueado: ¡Estás herido, pero sigues en pie!");
        }
    }
}
