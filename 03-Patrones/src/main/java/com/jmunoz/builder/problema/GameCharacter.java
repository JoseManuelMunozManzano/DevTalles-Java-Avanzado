package com.jmunoz.builder.problema;

public class GameCharacter {
    private String name;
    private String type;
    private int level;
    private int strength;
    private int defense;
    private int magic;
    private int speed;
    private int agility;
    private int experience;

    public GameCharacter(String name, String type, int level, int strength, int defense, int magic, int speed, int agility, int experience) {
        this.name = name;
        this.type = type;
        this.level = level;
        this.strength = strength;
        this.defense = defense;
        this.magic = magic;
        this.speed = speed;
        this.agility = agility;
        this.experience = experience;
    }

    public void showStats() {
        System.out.println("Personaje: " + name);
        System.out.println("Clase: " + type);
        System.out.println("Nivel: " + level);
        System.out.println("Fuerza: " + strength);
        System.out.println("Defensa: " + defense);
        System.out.println("Magia: " + magic);
        System.out.println("Velocidad: " + speed);
        System.out.println("Agilidad: " + agility);
        System.out.println("Experiencia: " + experience);
    }
}
