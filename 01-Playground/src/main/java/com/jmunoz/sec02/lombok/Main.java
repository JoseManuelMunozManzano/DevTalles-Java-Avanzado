package com.jmunoz.sec02.lombok;

public class Main {

    static void main() {
        // Utilizando el patrón Builder añadido con Lombok en la clase Person.
        Person person = Person.builder().name("José").age(47).lastName("Muñoz").build();
        System.out.println(person);
    }
}
