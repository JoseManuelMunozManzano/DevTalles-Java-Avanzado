package com.jmunoz.sec13.jdbc;

import java.sql.SQLException;
import java.time.LocalDate;

public class Main {
    static void main() {
        PersonService service = new PersonService();
        // Lo comento porque ya está creado.
        // Si no está creado, entonces descomentar para que se cree.
//        savePerson(service);

        findPersonById(service, 1);
    }

    private static void findPersonById(PersonService service, int id) {
        try {
            Person person = service.findPersonById(id);
            System.out.println(person);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void savePerson(PersonService service)  {
        Person person = new Person("Adriana", LocalDate.of(1990, 7, 1));

        try {
            service.savePerson(person);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
