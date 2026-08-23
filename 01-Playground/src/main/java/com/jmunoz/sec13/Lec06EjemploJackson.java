package com.jmunoz.sec13;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.time.LocalDate;

public class Lec06EjemploJackson {
    static void main() throws JsonProcessingException {
        fromObjectToJson();
        
        fromJsonToObject();
    }

    private static void fromJsonToObject() throws JsonProcessingException {
        String json = """
             {
                "name": "Adriana",
                "birthDate": "20/05/1991"
             }
            """;

        // El objeto mapper se va a encargar de convertir un String JSON a un objeto de Java.
        ObjectMapper mapper = new ObjectMapper();
        // Registrar el módulo JavaTimeModule es obligado para poder trabajar en Jackson con fechas.
        mapper.registerModule(new JavaTimeModule());

        Person adri = mapper.readValue(json, Person.class);
        System.out.println(adri.name);
        System.out.println(adri.birthDate);
    }

    private static void fromObjectToJson() throws JsonProcessingException {
        // El objeto mapper se va a encargar de convertir objetos de Java en JSON.
        ObjectMapper mapper = new ObjectMapper();
        // Registrar el módulo JavaTimeModule es obligado para poder trabajar en Jackson con fechas.
        mapper.registerModule(new JavaTimeModule());

        Person person = new Person("José Manuel", LocalDate.of(1990, 5, 30));

        // A partir de un objeto Java montamos un String JSON usando Jackson.
        String json = mapper.writeValueAsString(person);
        System.out.println(json);
    }

    // Notar que usamos la anotación @JsonFormat indicando el formato de como nos viene la fecha string en el json.
    record Person(String name,
                  @JsonFormat(pattern = "dd/MM/yyyy") LocalDate birthDate) {
    }
}
