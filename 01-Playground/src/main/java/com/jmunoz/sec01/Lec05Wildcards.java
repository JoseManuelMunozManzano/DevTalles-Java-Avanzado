package com.jmunoz.sec01;

import java.util.ArrayList;
import java.util.List;

public class Lec05Wildcards {

    static void main() {
        List<String> names = new ArrayList<>();
        names.add("José");
        names.add("Adriana");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);

        printList(names);
        printList(numbers);

        sumNumbers(numbers);

        addNumbers(numbers);
    }

    // Uso de Wildcards List<?>
    // Restricción: Solo funciona si no queremos hacer modificaciones.
    public static void printList(List<?> list) {
        for (Object o: list) {
            System.out.println(o);
        }

        // No podemos añadir elementos porque, en el ejemplo donde quiero
        // añadir un número, puede que lo que reciba sea una lista de String.
        // No sabemos lo que recibimos.
        //
        // list.add(1);

        // Esto, como es común, si se puede hacer
        //
        // list.add(null);
    }

    // Uso de Wildcards que extiende un tipo concreto.
    // La covarianza (uso de extends) es para lecturas específicas donde no necesitamos
    // saber el tipo exacto. Sabemos que es un subtipo de número y ya.
    public static void sumNumbers(List<? extends Number> numbers) {
        double sum = 0;

        // Permite leer.
        for (Number num: numbers) {
            sum += num.doubleValue();
        }
        System.out.println(sum);

        // Seguimos teniendo el problema de agregar un número (modificaciones)
        // Esto es porque no sabemos el tipo de número exacto ¿es double, float, int?
        // Se sigue pudiendo agregar null.
        //
        // numbers.add(3);
    }

    // Uso de Wildcards que tienen como superclase un tipo concreto.
    // La contravarianza es más útil para escribir.
    public static void addNumbers(List<? super Integer> numbers) {
        // Tenemos problemas para leer. No podemos hacerlo directamente de Number.
        // Cambiar la firma a List<? super Number>
        //
//        for (Number num: numbers) {
//            sum += num.doubleValue();
//        }
//        System.out.println(sum);

        // Permite modificaciones.
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        // Para la lectura tenemos que irnos al tipo Object.
        Object num = numbers.get(0);
        System.out.println(num);
    }
}
