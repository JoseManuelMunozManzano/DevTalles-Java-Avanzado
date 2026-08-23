package com.jmunoz.sec13;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class Lec05OperacionesConFechaYHora {
    static void main() {
        basicOperations();
        compareDates();
        DateDifferences();
    }

    private static void DateDifferences() {
        // Vemos la diferencia entre fechas.
        LocalDate startDate = LocalDate.of(2024, 12, 25);
        LocalDate endDate = LocalDate.of(2025, 5, 28);

        Period diffPeriod = Period.between(startDate, endDate);

        System.out.println("Diferencia: " + diffPeriod.getMonths() + " meses y " + diffPeriod.getDays() + " dias");

        // Vemos la diferencia entre horas.
        // Notar el tipo de dato long.
        LocalTime startTime = LocalTime.of(9, 15);
        LocalTime endTime = LocalTime.of(14, 45);

        Duration diffDuration = Duration.between(startTime, endTime);

        long hours = diffDuration.toHours();
        long minutes = diffDuration.toMinutes();

        System.out.println("Diferencia en horas: " + hours);
        System.out.println("Diferencia en minutos: " + minutes);

        minutes = diffDuration.toMinutes() % 60;
        System.out.println("Diferencia: " + hours + " horas y " + minutes + " minutos");
    }

    private static void compareDates() {
        LocalDate today = LocalDate.now();
        LocalDate deliveryDate = LocalDate.of(2026, 8, 22);

        if (today.isBefore(deliveryDate)) {
            System.out.println("Aún no llegó la fecha de entrega");
        } else if (today.isAfter(deliveryDate)) {
            System.out.println("Ya pasó la fecha de entrega");
        } else {
            System.out.println("Hoy es la fecha de entrega");
        }

        LocalTime now = LocalTime.now();
        LocalTime classTartTime = LocalTime.of(14, 30); // 14:30 hs
        System.out.println("Hora actual: " + now);
        System.out.println("Hora de la clase: " + classTartTime);

        if (now.isBefore(classTartTime)) {
            System.out.println("La clase todavía no comenzó");
        } else if (now.isAfter(classTartTime)) {
            System.out.println("Ya empezó o terminó la clase");
        } else {
            System.out.println("!Está comenzando la clase ahora!");
        }

        // Exactamente igual se puede hacer con LocalDateTime.
    }

    private static void basicOperations() {
        LocalDate today = LocalDate.now();
        LocalDate tenDaysLater = today.plusDays(10);
        LocalDate fiveDaysBefore = today.minusDays(5);

        System.out.println(today);
        System.out.println(tenDaysLater);
        System.out.println(fiveDaysBefore);

        LocalTime now = LocalTime.now();
        LocalTime twoHoursLater = now.plusHours(2);
        LocalTime fiveMinutesBefore = now.minusMinutes(5);

        System.out.println(now);
        System.out.println(twoHoursLater);
        System.out.println(fiveMinutesBefore);
    }
}
