package com.jmunoz.sec01;

import java.util.ArrayList;

// Vemos la problemática de Object cuando queremos usar distintos tipos de datos.
public class Lec02ProblematicaObject {

    static void main() {
        // Notar que no indicamos el tipo de ArrayList.
        ArrayList list = new ArrayList();

        // Notar que puedo añadir valores de distintos tipos, como en un genérico.
        // Pero no tenemos seguridad en tiempo de compilación sobre si vamos a
        // almacenar datos enteros o Strings (esto no falla).
        list.add("José");
        list.add(10);       // Esto es mala práctica.

        // Esto si funciona porque solo es mostrar por consola.
        for (Object o: list) {
            System.out.println(o);

            // Pero el problema es que la variable o no es un String ni un entero.
            // Perdemos sus métodos concretos y solo tengo acceso a los métodos
            // propios de Object.

            // Para poder acceder a los métodos de String tengo que hacer esto.
            // Pero tenemos que tener cuidado con los tipos, porque el segundo
            // elemento del arrayList es un entero y nos va a lanzar una excepción
            // del tipo ClassCastException.
            // Primero tenemos que detectar que tipo de class tiene cada uno y luego
            // hacer el cast.
            // Es un código complejo y difícil de leer.
            String text = (String) o;
            System.out.println(text.toUpperCase());

            // Los genéricos solucionan to-do esto de una manera muy sencilla.
        }

    }
}
