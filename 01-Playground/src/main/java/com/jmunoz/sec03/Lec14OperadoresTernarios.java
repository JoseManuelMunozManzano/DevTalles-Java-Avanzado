package com.jmunoz.sec03;

// Estructura del operador ternario:
// condición ? expresión_si_verdadero : expresión_si_falso
public class Lec14OperadoresTernarios {

    static void main() {
        int age = 20;
        String message;

        // Ejercicio 1 sin ternario
//        if (age >= 18) {
//            message = "Mayor de edad";
//        } else {
//            message = "Menor de edad";
//        }

        // Ejercicio 1 con ternario
        message = age >= 18 ? "Mayor de edad" : "Menor de edad";
        System.out.println(message);

        // Ejercicio 2 sin ternario
        int score = 75;
        String level;

//        if (score >= 90) {
//            level = "Excelente";
//        } else if (score >= 70) {
//            level = "Bueno";
//        } else {
//            level = "Regular";
//        }

        // Ejercicio 2 con ternario
        level = score >= 90 ? "Excelente" : (score >= 70 ? "Bueno" : "Regular");
        System.out.println(level);

        // Ejercicio 3 sin ternario
        int accessLevel = 2;
        String accessMessage = "Acceso denegado";

//        if (accessLevel >= 1) {
//            if (accessLevel >= 3) {
//                accessMessage = "Acceso total.";
//            } else {
//                accessMessage = "Acceso parcial.";
//            }
//        }

        // Ejercicio 3 con ternario
        accessMessage = accessLevel >= 1  ?
                (accessLevel >= 3 ? "Acceso total." : "Acceso parcial.") :
                "Acceso denegado";
        System.out.println(accessMessage);

    }
}
