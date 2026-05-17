package org.example.deg.model;


import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Керування користувачами + збереження у файлі
public class UserManager {
    private final Path filePath;
    private final List<User> users = new ArrayList<>();

    public UserManager(Path filePath) {
        this.filePath = filePath;
    }

    // Завантаження користувачів з файлу
    public void loadUsers() {
        users.clear();
        if (Files.exists(filePath)) {
            try {
                List<String> lines = Files.readAllLines(filePath);
                for (String line : lines) {
                    if (line.isBlank()) continue;
                    String[] parts = line.split(";");
                    if (parts.length >= 3) {
                        String login = parts[0];
                        String pass = parts[1];
                        Role role = Role.valueOf(parts[2]);
                        users.add(new User(login, pass, role));
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Якщо адміна ще не було – створюємо дефолтного
        boolean adminExists = users.stream().anyMatch(u -> u.getRole() == Role.ADMIN);
        if (!adminExists) {
            users.add(new User("admin", "1234", Role.ADMIN));
            saveUsers();
        }
    }

    // Збереження до файлу
    public void saveUsers() {
        List<String> lines = new ArrayList<>();
        for (User u : users) {
            lines.add(u.getLogin() + ";" + u.getPassword() + ";" + u.getRole().name());
        }
        try {
            Files.write(filePath, lines, StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Реєстрація нового користувача
    public boolean registerUser(String login, String password) {
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            return false;
        }

        if (findByLogin(login).isPresent()) {
            // логін вже існує
            return false;
        }

        users.add(new User(login, password, Role.USER));
        saveUsers();
        return true;
    }

    public Optional<User> findByLogin(String login) {
        return users.stream()
                .filter(u -> u.getLogin().equalsIgnoreCase(login))
                .findFirst();
    }

    // Перевірка логіну/паролю
    public Optional<User> validateLogin(String login, String password) {
        return users.stream()
                .filter(u -> u.getLogin().equalsIgnoreCase(login)
                        && u.getPassword().equals(password))
                .findFirst();
    }
}
