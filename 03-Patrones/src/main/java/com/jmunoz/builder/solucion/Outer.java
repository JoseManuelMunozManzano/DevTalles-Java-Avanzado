package com.jmunoz.builder.solucion;

public class Outer {
    static class Inner {
        void show() {
            System.out.println("Soy una clase interna y estática");
        }
    }

    static void main() {
        // Creamos este main para ver como llamar a la clase estática interna.
        // No necesitamos una instancia de la clase externa Outer para crear una instancia de Inner.
        Outer.Inner obj = new Outer.Inner();
        obj.show();
    }
}
