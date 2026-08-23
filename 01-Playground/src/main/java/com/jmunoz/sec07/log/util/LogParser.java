package com.jmunoz.sec07.log.util;

import com.jmunoz.sec07.log.model.LogEntry;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class LogParser {

    // Para darle formato al campo de LogEntry con tipo LocalDateTime.
    // Es static y final porque no queremos que cambie nunca para ningún objeto de LogParser.
    // Con esto, para cada objeto evitamos que se gaste memoria en crear un campo formatter.
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Lee cada una de las líneas del archivo logs/logs.log y las pasa a un objeto LogEntry.
    // Ejemplo de línea:
    //   2025-05-12 09:00:01 | user_a | login | 200 | 150
    public static Optional<LogEntry> parseLine(String line) {
        try {
            // El pipeline | solo, sería un or
            // La escapamos con \\, de forma que ahora si separo por el pipeline |
            String[] parts = line.split("\\|");

            // Cada línea del archivo logs.log tiene 5 partes. Si recupero más o menos, es que algo malo pasó.
            if (parts.length != 5) return Optional.empty();

            LocalDateTime timestamp = LocalDateTime.parse(parts[0].trim(), formatter);
            String user = parts[1].trim();
            String action = parts[2].trim();
            int statusCode = Integer.parseInt(parts[3].trim());
            int responseTimeMs = Integer.parseInt(parts[4].trim());

            return Optional.of(new LogEntry(timestamp, user, action, statusCode, responseTimeMs));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
