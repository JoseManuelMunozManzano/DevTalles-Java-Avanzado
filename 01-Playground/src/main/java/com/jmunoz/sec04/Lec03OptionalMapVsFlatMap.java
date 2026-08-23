package com.jmunoz.sec04;

import java.util.Optional;

public class Lec03OptionalMapVsFlatMap {

    static void main() {
        // Ejecutar con solo una de estas dos líneas descomentada.
        Optional<String> name = Optional.of("josé");
//        Optional<String> name = Optional.empty();

        // Uso de map para transformar datos.
        // Luego usamos también orElse()
        String nameUpperCase = name.map(String::toUpperCase).orElse("Sin Nombre");
        System.out.println("Nombre en mayúscula: " + nameUpperCase);

        // Otro ejemplo con varios map.
        Optional<String> name2 = Optional.of("      aDriANa   ");
        nameUpperCase = name2
                .map(String::trim)
                .map(String::toUpperCase)
                .orElse("Sin nombre");

        System.out.println("Nombre en mayúscula: " + nameUpperCase);



        // Ejecutar con solo una de estas dos líneas descomentada.
        Optional<Optional<String>> optionalOfOptional = Optional.of(Optional.of("Valor interno"));
//        Optional<Optional<String>> optionalOfOptional = Optional.of(Optional.empty());

        // Ejemplo con flatMap
        // Aplana el resultado.
        Optional<String> resultFlatMap = optionalOfOptional.flatMap(op -> op);
        System.out.println(resultFlatMap);

        // Como resolverlo con map.
        // Estamos obligados a usar el orElse()
        Optional<String> resultMap = optionalOfOptional.map(op -> op.orElse("default"));
        System.out.println(resultMap);

    }
}
