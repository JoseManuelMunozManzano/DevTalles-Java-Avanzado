package com.jmunoz.builder.solucion;

public class Game {
    static void main() {
        GameCharacter mage = new GameCharacter.Builder()
                .withName("Lyra")
                .withType("Maga")
                .build();

        mage.showStats();

        // Con la clase anotada con la anotación @Builder de Lombok.
        Character character = new Character.CharacterBuilder().name("José Manuel").build();
        character.showStats();
    }
}
