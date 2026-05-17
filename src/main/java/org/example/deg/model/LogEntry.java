package org.example.deg.model;


import java.time.LocalDateTime;

// Один запис логу
public class LogEntry {
    private final String login;
    private final LocalDateTime time;
    private final LogType type;

    public LogEntry(String login, LocalDateTime time, LogType type) {
        this.login = login;
        this.time = time;
        this.type = type;
    }

    public String getLogin() {
        return login;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public LogType getType() {
        return type;
    }

    @Override
    public String toString() {
        return time + "  -  " + login;
    }
}
