package com.jmunoz.sec02.lombok;

import lombok.*;

// Vemos anotaciones de Lombok (1)
//@Getter
//@Setter
//@ToString
//@EqualsAndHashCode
//@NoArgsConstructor
//@AllArgsConstructor

// Para convertir una clase en inmutable (campos private y final, que no hace falta indicar
// en los atributos porque ya lo hace automáticamente) sin setter.
// @Value

// Añade el patrón de diseño builder.
@Builder

// Con solo esta anotación creamos lo mismo que con todas las anotaciones Lombok (1) de arriba (salvo @AllArgsConstructor)
@Data
public class Person {

    private String name;
    private int age;
    private String lastName;
}
