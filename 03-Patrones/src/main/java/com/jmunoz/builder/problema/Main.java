package com.jmunoz.builder.problema;

public class Main {
    static void main() {
        GameCharacter character = new GameCharacter(
                "Auron", "Warrior", 10, 15, 12, 0, 8, 7, 1500
        );

        character.showStats();
    }
}
