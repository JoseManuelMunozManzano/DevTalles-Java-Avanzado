package com.jmunoz.sec07.log.service;

import com.jmunoz.sec07.log.model.LogEntry;
import com.jmunoz.sec07.log.util.LogParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class LogService {

    // Lee el archivo y devuelve una lista de los logs.
    public List<LogEntry> readLogsFromFile(String filePath) {
        try {
            return Files.lines(Path.of(filePath))
                    .map(LogParser::parseLine)
                    .filter(Optional::isPresent)   // Nos aseguramos de que no es empty antes de hacer el get
                    .map(Optional::get)
                    .toList();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return List.of();
        }
    }
}
