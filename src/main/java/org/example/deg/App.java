package org.example.deg;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.deg.model.LogManager;
import org.example.deg.model.UserManager;
import org.example.deg.ui.*;
import org.example.deg.util.SoundPlayer;   // <-- ДОДАЛИ

import java.nio.file.Paths;

public class App extends Application {

    private AppContext context;
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        UserManager userManager = new UserManager(Paths.get("users.txt"));
        LogManager logManager = new LogManager(Paths.get("logs.txt"));

        userManager.loadUsers();
        logManager.loadLogs();

        context = new AppContext(userManager, logManager);

        // Запускаємо фонову музику на весь час роботи програми
        SoundPlayer.startBackground();     // <-- ДОДАЛИ

        showStartScreen();
    }

    public void showStartScreen() {
        StartScreen screen = new StartScreen(this, context);
        primaryStage.setTitle("Цифровий пароль – Вітання");
        primaryStage.setScene(screen.getScene());
        primaryStage.show();
        screen.requestFocusOnRoot();
    }

    public void showMenuScreen() {
        MenuScreen screen = new MenuScreen(this, context);
        primaryStage.setTitle("Цифровий пароль – Головне меню");
        primaryStage.setScene(screen.getScene());
    }

    public void showRegistrationScreen() {
        RegistrationScreen screen = new RegistrationScreen(this, context);
        primaryStage.setTitle("Цифровий пароль – Реєстрація");
        primaryStage.setScene(screen.getScene());
    }

    public void showLoginScreen() {
        LoginScreen screen = new LoginScreen(this, context);
        primaryStage.setTitle("Цифровий пароль – Вхід");
        primaryStage.setScene(screen.getScene());
    }

    public void showAdminLoginScreen() {
        AdminLoginScreen screen = new AdminLoginScreen(this, context);
        primaryStage.setTitle("Цифровий пароль – Вхід адміністратора");
        primaryStage.setScene(screen.getScene());
    }

    public void showAdminPanelScreen() {
        AdminPanelScreen screen = new AdminPanelScreen(this, context);
        primaryStage.setTitle("Цифровий пароль – Панель адміністратора");
        primaryStage.setScene(screen.getScene());
    }

    public void showAuthorScreen() {
        AuthorScreen screen = new AuthorScreen(this, context);
        primaryStage.setTitle("Цифровий пароль – Про автора");
        primaryStage.setScene(screen.getScene());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
