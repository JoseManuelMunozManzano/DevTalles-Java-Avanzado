package com.jmunoz.sec01;

import com.jmunoz.sec01.dto.Box;

// Usamos nuestro propio genérico Box.
public class Lec03PrimerGenerico {

    static void main() {
        Box<String> stringBox = new Box<>("José Manuel");
        System.out.println(stringBox.getValue());

        Box<Integer> integerBox = new Box<>(10);
        System.out.println(integerBox.getValue());
    }
}
