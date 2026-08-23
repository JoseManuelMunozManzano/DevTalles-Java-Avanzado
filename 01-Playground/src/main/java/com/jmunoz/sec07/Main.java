package com.jmunoz.sec07;

import com.jmunoz.sec06.executor.Lec08EjemploCallable;
import com.jmunoz.sec07.log.model.LogEntry;
import com.jmunoz.sec07.log.model.LogSummary;
import com.jmunoz.sec07.log.service.LogProcessorTask;
import com.jmunoz.sec07.log.service.LogService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        System.out.println("🚀 Iniciando análisis de logs...");

        // Guardamos en logFiles todos los archivos con extensión .log que haya en la carpeta relativa logs.
        File logsFolder = new File("logs");
        File[] logFiles = logsFolder.listFiles((dir, name) -> name.endsWith(".log"));

        if (logFiles == null || logFiles.length == 0) {
            System.out.println("⚠️ No se encontraron archivos .log en la carpeta 'logs'. Asegúrate de crearla y poner archivos dentro.");
            return;
        }

        LogService service = new LogService();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<LogSummary>> futures = new ArrayList<>();

        for (File logFile : logFiles) {
            List<LogEntry> entries = service.readLogsFromFile(logFile.getAbsolutePath());
            LogProcessorTask task = new LogProcessorTask(entries);
            futures.add(executor.submit(task));
        }

        for (Future<LogSummary> future : futures) {
            try {
                LogSummary summary = future.get();
                System.out.println(summary);
            } catch (InterruptedException | ExecutionException e) {
                System.out.println(e.getMessage());
            }
        }

        executor.shutdown();
    }
}