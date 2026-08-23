package com.jmunoz.sec07.log.model;

import lombok.AllArgsConstructor;

import java.util.Map;
import java.util.Set;

@AllArgsConstructor
public class LogSummary {
    private int totalEntries;
    private int errorCount;
    // Usuarios únicos asociados a esos errores.
    private Set<String> uniqueUsers;
    // Tiempo de respuesta promedio en ms.
    private double averageResponseTime;
    // Para agrupar la cantidad de errores por estado (cuantos errores 400 hubo...)
    private Map<Integer, Long> errorCountsByCode;

    @Override
    public String toString() {
        return "Total: " + totalEntries +
                ", Errores: " + errorCount +
                ", Usuarios únicos: " + uniqueUsers.size() +
                ", Tiempo promedio: " + averageResponseTime + "ms" +
                ", Errores por código: " + errorCountsByCode;
    }
}
