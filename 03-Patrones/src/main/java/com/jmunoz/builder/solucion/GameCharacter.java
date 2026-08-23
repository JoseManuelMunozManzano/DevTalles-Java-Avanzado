package com.jmunoz.builder.solucion;

public class GameCharacter {
    private final String name;
    private final String type;

    private GameCharacter(Builder builder) {
        this.name = builder.name;
        this.type = builder.type;
    }

    public void showStats() {
        // Este ternario no es lo ideal, pero es por poner algo
        System.out.println("Personaje: " + (name != null ? name : "Sin nombre"));
        System.out.println("Clase: " + (type != null ? type : "Sin clase asignada"));
    }

    // Creamos la clase interna
    public static class Builder {
        private String name;
        private String type;

        public Builder withName(String name) {
            // Se retorna siempre el objeto con el atributo seteado.
            this.name = name;
            return this;
        }

        public Builder withType(String type) {
            this.type = type;
            return this;
        }

        public GameCharacter build() {
            return new GameCharacter(this);
        }
    }
}
