package com.jmunoz.sec13;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

// Vamos a obtener el día de la semana y el mes en español usando Locale.
public class Lec07FechaConLocale {
    static void main() {
        LocalDate date = LocalDate.now();

        // Por defecto el nombre del mes y del día de la semana se obtienen en inglés.
        Month month = date.getMonth();
        System.out.println(month);
        System.out.println("Número del mes: " + month.getValue());

        DayOfWeek dayOfWeek = date.getDayOfWeek();
        System.out.println(dayOfWeek);
        System.out.println("Número del día de la semana: " + dayOfWeek.getValue());

        // Obtener el nombre del mes y del día de la semana en español
        // Se usa Locale, que a su vez usa un Builder donde podemos indicar el lenguaje, la región...
        // Con esto obtenemos la localización.
        // Luego, usamos el méto-do getDisplayName() donde indicamos:
        //    - TextStyle
        //         Es un enum con distintas formas de escribir el texto.
        //    - Locale
        Locale locale = new Locale.Builder().setLanguage("es").setRegion("es").build();
        System.out.println("Mes en español: " + month.getDisplayName(TextStyle.FULL, locale));
        System.out.println("Día de la semana en español: " + dayOfWeek.getDisplayName(TextStyle.FULL, locale));

        // Pero las variables originales, si se muestran tal cual, sigue mostrándolas en inglés.
        System.out.println(month);
        System.out.println(dayOfWeek);
    }
}
