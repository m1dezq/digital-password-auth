package org.example.deg.model;


import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Керування логами (+ файл)
public class LogManager {
    private final Path filePath;
    private final List<LogEntry> entries = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public LogManager(Path filePath) {
        this.filePath = filePath;
    }

    public void addEntry(LogEntry e) {
        entries.add(e);
        saveLogs();
    }

    public List<LogEntry> getEntriesByType(LogType type) {
        return entries.stream()
                .filter(e -> e.getType() == type)
                .collect(Collectors.toList());
    }

    public void loadLogs() {
        entries.clear();
        if (!Files.exists(filePath)) return;

        try {
            List<String> lines = Files.readAllLines(filePath);
            for (String line : lines) {
                if (line.isBlank()) continue;
                String[] parts = line.split(";");
                if (parts.length >= 3) {
                    LogType type = LogType.valueOf(parts[0]);
                    String login = parts[1];
                    LocalDateTime time = LocalDateTime.parse(parts[2], formatter);
                    entries.add(new LogEntry(login, time, type));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveLogs() {
        List<String> lines = new ArrayList<>();
        for (LogEntry e : entries) {
            lines.add(e.getType().name() + ";" + e.getLogin() + ";" + e.getTime().format(formatter));
        }
        try {
            Files.write(filePath, lines, StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
