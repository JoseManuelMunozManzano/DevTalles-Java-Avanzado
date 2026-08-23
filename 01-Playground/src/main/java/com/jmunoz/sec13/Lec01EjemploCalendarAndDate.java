package com.jmunoz.sec13;

import java.util.Calendar;
import java.util.Date;

// Problemas de Calendar y Date
// - 1. No son inmutables, y esto podía dar lugar a problemas de concurrencia.
// - 2. Eran difíciles de leer y mantener.
// - 3. Eran confusas porque Enero era el mes 0.
public class Lec01EjemploCalendarAndDate {
    static void main() {
        calendarExample();
        calendarExample2();
        dateExample();
    }

    private static void calendarExample() {
        // 2. Es difícil de leer y hay muchas operaciones solo para crear una fecha.
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2026);
        cal.set(Calendar.MONTH, Calendar.JANUARY);    // Enero es el mes 0. Esto es confuso.
        cal.set(Calendar.DAY_OF_MONTH, 15);

        Date date = cal.getTime();
        System.out.println("Calendar original: " + date);

        // 1. Problema de inmutabilidad. Se puede cambiar la fecha que hemos creado.
        cal.set(Calendar.DAY_OF_MONTH, 5);
        date = cal.getTime();
        System.out.println("Calendar modificado: " + date);
    }

    private static void calendarExample2() {
        // Hay una forma más fácil de construir un Calendar, pero tenemos otro problema.
        // 2. Enero es el mes 0
        //
        // Es cierto que IntelliJ nos avisa de que mejor usemos Calendar.JANUARY, pero igualmente,
        // que Enero sea 0 es muy raro.
        // Además, ¿qué pasa si el valor nos viene de BD? ¿Tenemos que acordarnos de restar 1?
        Calendar cal = Calendar.getInstance();
        cal.set(2026, 0, 30);
        System.out.println("El mes 0 es ENERO: " + cal.getTime());
    }

    private static void dateExample() {
        Date date = new Date();
        System.out.println("Fecha original: " + date);

        // 1. Problema de inmutabilidad. Se puede cambiar la fecha que creamos justo arriba.
        //
        // Esto puede traer graves problemas. Por ejemplo, si dos hilos usan el mismo
        // objeto date, y uno de los hilos modifica date mientras el otro hilo lo lee,
        // puede causar resultados incorrectos.
        //
        // ¿Qué es setTime(0)? Java representa con ese 0 el 1 de Enero de 1970.
        // Las fechas y las horas representan una cantidad de milisegundos desde el punto de referencia
        // fijo en el tiempo, llamado la época. Esa fecha es el punto de referencia para Java y para sistemas UNIX.
        date.setTime(0);
        System.out.println("Fecha modificada: " + date);

        // 84 millones de milisegundos representan un día.
        date.setTime(84_000_000);
        System.out.println("Fecha modificada: " + date);
    }
}
