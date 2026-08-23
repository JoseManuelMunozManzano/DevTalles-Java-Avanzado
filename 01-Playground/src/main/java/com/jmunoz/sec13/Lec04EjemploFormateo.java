package com.jmunoz.sec13;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Lec04EjemploFormateo {
    static void main() {
        dateToString();
        stringToDate();
        throwDateError();
        workWithLargeStringDate();
        extractInformationFromDate();
    }

    private static void dateToString() {
        // Yo veo la fecha 2026-06-10 (formato ISO)
        // Es decir, el formato por defecto es yyyy-MM-dd y el separador es el guión.
        LocalDate date = LocalDate.of(2026, 6, 10);
        System.out.println(date);

        // Creamos un formato de fecha.
        // Queremos que el String se vea con este formato dd//MM/yyyy.
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Construimos una fecha como String con ese formato de fecha.
        // Veo la fecha 10/06/2026
        String formattedDate = date.format(formatter);
        System.out.println(formattedDate);
    }

    private static void stringToDate() {
        String dateText = "06/05/2026";

        // Este es el formato que tiene nuestro String.
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Creamos un tipo LocalDate a partir del String, indicando el formato que tiene nuestro String.
        // La fecha se muestra como ISO (yyyy-MM-dd), porque es una fecha.
        LocalDate parsedDate = LocalDate.parse(dateText, formatter);
        System.out.println("ISO: " + parsedDate);

        // Pero si queremos de nuevo el String con el mismo formato, podemos hacerlo también.
        System.out.println("Con el formato indicado: " + parsedDate.format(formatter));
    }

    private static void throwDateError() {
        try {
            String dateText = "2026/05/20";

            // Obviamente, el String que tenemos arriba no corresponde al formato de fecha aquí indicado.
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            // Esto va a fallar con excepción DateTimeParseException
            // Para evitar el error, o ponemos la fecha en el formato indicado, o cambiamos
            // el formato para que sea coherente con string.
            LocalDate parsedDate = LocalDate.parse(dateText, formatter);

        } catch (DateTimeParseException e) {
            System.out.println("Error formato: " + e.getMessage());
        }
    }

    // Día de la semana:
    //    No abreviado: EEEE
    //    Abreviado, vale cualquiera de estas tres: E, EE o EEE
    // Mes:
    //    Mes es número: MM
    //    Mes es letras, pero no hay día de la semana: MMM
    //    Mes es letras y hay día de la semana. Mes abreviado: MMM
    //    Mes es letras y hay día de la semana. Mes no abreviado: MMMM
    private static void workWithLargeStringDate() {
        String dateText = "20 mayo 2026";

        // Notar el formato que tenemos que indicar para que se entienda la fecha.
        // Para el mes, como estamos manejando texto y no hay día de la semana, indicamos MMM (tres M).
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");

        // Pasamos el String a fecha.
        // Recordar que el formato que tenemos que poner es el del String. La fecha es una fecha.
        LocalDate parsedDate = LocalDate.parse(dateText, formatter);
        System.out.println("ISO: " + parsedDate);

        // Pero si queremos de nuevo el String con el mismo formato, podemos hacerlo también.
        System.out.println("Con el formato indicado: " + parsedDate.format(formatter));

        // Otro String que contiene una fecha y el día de la semana.
        // Ojo, si el 20 de septiembre de 2026 no fue domingo, al pasarlo a fecha real va a fallar.
        // En el formato hay que indicar EEEE (cuatro E)
        // Y notar que tengo que indicar MMMM (cuatro M)
        dateText = "domingo 20 septiembre 2026";
        formatter = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy");
        parsedDate = LocalDate.parse(dateText, formatter);
        System.out.println("ISO: " + parsedDate);

        // Con abreviaturas.
        // Siempre son 3 letras, y la tilde de mié es importante.
        // En el formato, puedo indicar E, EE o EEE y en todos los casos va a funcionar.
        // Pero NO va a funcionar con EEEE (cuatro E)
        dateText = "mié 20 may 2026";
        formatter = DateTimeFormatter.ofPattern("E dd MMM yyyy");
        parsedDate = LocalDate.parse(dateText, formatter);
        System.out.println("ISO: " + parsedDate);
    }

    private static void extractInformationFromDate() {
        LocalDate date = LocalDate.of(2026, 6, 10);
        System.out.println("Día: " + date.getDayOfWeek());
        System.out.println("Mes: " + date.getMonth());
        System.out.println("Año: " + date.getYear());
        System.out.println("Día del año: " + date.getDayOfYear());
        // Era CE significa era común (después de Cristo)
        System.out.println("Era: " + date.getEra());

        // Ejemplo de era BCE (antes era común)
        // Es la muerte de Julio César.
        LocalDate antigua = LocalDate.of(-44, 3, 15);
        System.out.println("Era antigua: " + antigua.getEra());
    }
}
