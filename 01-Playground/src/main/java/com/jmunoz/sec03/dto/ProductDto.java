package com.jmunoz.sec03.dto;

import java.util.Objects;

// Un record, es decir, una clase inmutable.
// No hay código boilerplate.
// Es equivalente a la clase Product.
public record ProductDto(String name, double price) {

    // TO-DO ESTE CÓDIGO QUE CREAMOS NO ES NECESARIO HACERLO, ES PARA VER QUÉ SE PUEDE HACER.
    // LO RECOMENDABLE ES NO TENER MUCHA LÓGICA, YA QUE ES UNA CLASE INMUTABLE.

    // Podemos tener atributos estáticos
    public static String ATRIBUTO = "Hola";

    // Podemos crear otros constructores (ya se crea uno por defecto) y añadir lógica.
    public ProductDto {
        Objects.requireNonNull(name);
    }

    public ProductDto(String name) {
        // No podemos usar super porque es una clase inmutable.
        this(name, 0);
    }

    // Podemos crear métodos estáticos.
    public static void methodStatic() {
        System.out.println("Hola, soy un método estático...");
    }
}
