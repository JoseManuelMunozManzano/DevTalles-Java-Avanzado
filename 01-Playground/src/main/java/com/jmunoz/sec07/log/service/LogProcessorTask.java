package com.jmunoz.sec07.log.service;

import com.jmunoz.sec07.log.model.LogEntry;
import com.jmunoz.sec07.log.model.LogSummary;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;

// Es la clase que representa una tarea que puede ser ejecutada en un hilo.
public class LogProcessorTask implements Callable<LogSummary> {

    private final List<LogEntry> logEntries;

    public LogProcessorTask(List<LogEntry> logEntries) {
        this.logEntries = logEntries;
    }

    // El hilo nos devuelve un resumen de la lista de logs que tenemos.
    @Override
    public LogSummary call() throws Exception {

        System.out.println("Tarea: Procesando " + logEntries.size() + " " +
                " entradas de log en hilo " + Thread.currentThread().getName());

        int totalEntries = logEntries.size();

        // Denominamos errores a los statusCode >= 400
        List<LogEntry> errorsLogs = logEntries.stream().filter(e -> e.getStatusCode() >= 400).toList();
        int errorCount = errorsLogs.size();

        Set<String> uniqueUsers = logEntries.stream().map(LogEntry::getUser).collect(Collectors.toSet());

        double averageResponseTime = logEntries.stream()
                .mapToInt(LogEntry::getResponseTimeMs)
                .average()
                .orElse(0.0);

        // Otra forma
//        double averageResponseTime = logEntries.stream()
//                .collect(Collectors.averagingInt(LogEntry::getResponseTimeMs));

        Map<Integer, Long> errorCountsByCode = errorsLogs.stream()
                .collect(Collectors.groupingBy(
                        LogEntry::getStatusCode,
                        Collectors.counting()
                ));

        System.out.println("Finalizando: " + logEntries.size() + " " +
                " entradas de log en hilo " + Thread.currentThread().getName());

        return new LogSummary(totalEntries, errorCount, uniqueUsers, averageResponseTime, errorCountsByCode);
    }
}
