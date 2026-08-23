package com.jmunoz.sec13.jdbc;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

// Clase entity.
@Data
@AllArgsConstructor
public class Person {
    private int id;
    private String name;
    private LocalDate birthDate;

    public Person(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }
}
