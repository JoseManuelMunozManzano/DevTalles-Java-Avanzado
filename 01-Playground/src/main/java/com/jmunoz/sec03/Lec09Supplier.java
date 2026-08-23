package com.jmunoz.sec03;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.function.Supplier;

public class Lec09Supplier {

    static void main() {
        // Es una interface funcional que no admite parámetros de entrada y devuelve algo.
        // El méto-do que utiliza supplier para ejecutar la función lambda es get().
        Supplier<Person> personFactory = Person::new;

        var p1 = personFactory.get();
        p1.setName("José Manuel");
        System.out.println(p1.getName());
    }
}

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
class Person {
    private String name;
}