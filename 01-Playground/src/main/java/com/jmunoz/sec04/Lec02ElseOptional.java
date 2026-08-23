package com.jmunoz.sec04;

import java.util.Optional;
import java.util.Scanner;

// Vemos los métodos orElse(), orElseGet() y orElseThrow()
public class Lec02ElseOptional {

    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese su nombre: ");
        String nameInput = scanner.nextLine();

        // Si nameInput es null devuelve Optional.empty().
        // Si nameInput no es null devuelve Optional.of(nameInput).
        Optional<String> optional = Optional.ofNullable(nameInput)
                .filter(name -> !name.isEmpty());

        // orElse() sirve para tener un valor por default.
        // El parámetro se evalúa siempre, aunque no haga falta.
        // Por ejemplo, optionalName.orElse(calcularNombre()); siempre se ejecuta calcularNombre()
        // Usar cuando el valor por defecto calculado es muy barato de calcular.
        //
//        String name = optional.orElse(calculateName());
//        System.out.println(name);


        // orElseGet() recibe un Supplier.
        // Es muy parecido a orElse() en el sentido de querer un valor por defecto,
        // pero si el optional ya tiene un valor, NO se ejecuta.
        // Por ejemplo, Optional.of("José").orElseGet(() -> calcularNombre());
        // Como ya tiene José, NO ejecuta calcularNombre()
        // Usar cuando el valor a calcular es caro de calcularlo.
        //
//        String name = optional.orElseGet(Lec02ElseOptional::calculateName);
//        System.out.println(name);


        // Con orElseThrow() NO queremos un valor por defecto.
        // Si el optional es null, queremos que devuelva una excepción.
        String name = optional.orElseThrow(() -> new IllegalStateException("Error..."));
        System.out.println(name);

        scanner.close();
    }

    private static String calculateName() {
        System.out.println("Entra aquí");
        return "Invitado";
    }
}
