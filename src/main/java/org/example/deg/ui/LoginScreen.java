package org.example.deg.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.deg.App;
import org.example.deg.AppContext;
import org.example.deg.model.*;
import org.example.deg.util.SoundPlayer;

import java.time.LocalDateTime;
import java.util.Optional;

// Вікно входу звичайного користувача
public class LoginScreen {

    private final Scene scene;

    public LoginScreen(App app, AppContext context) {

        UserManager userManager = context.getUserManager();
        LogManager logManager = context.getLogManager();

        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-font-size: 18px;");

        Label title = new Label("Вхід користувача");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);

        Label loginLabel = new Label("Логін:");
        TextField loginField = new TextField();

        Label passLabel = new Label("Пароль:");
        PasswordField passField = new PasswordField();
        passField.setEditable(false);

        double fieldWidth = 260;
        loginField.setPrefWidth(fieldWidth);
        passField.setPrefWidth(fieldWidth);

        formGrid.add(loginLabel, 0, 0);
        formGrid.add(loginField, 1, 0);
        formGrid.add(passLabel, 0, 1);
        formGrid.add(passField, 1, 1);

        Label messageLabel = new Label();

        NumericKeypad keypad = new NumericKeypad(digit ->
                passField.setText(passField.getText() + digit));

        Button clearBtn = new Button("Очистити");
        Button backBtn = new Button("Назад");
        Button loginBtn = new Button("Увійти");

        clearBtn.setOnAction(e -> {
            loginField.clear();
            passField.clear();
            messageLabel.setText("");
            keypad.reshuffle();
        });

        backBtn.setOnAction(e -> app.showMenuScreen());

        loginBtn.setOnAction(e -> {
            String login = loginField.getText().trim();
            String password = passField.getText();

            if (login.isEmpty() || password.isEmpty()) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Введіть логін і пароль.");
                SoundPlayer.playError();
                return;
            }

            Optional<User> userOpt = userManager.validateLogin(login, password);
            if (userOpt.isEmpty() || userOpt.get().getRole() != Role.USER) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Невірний логін або пароль.");
                SoundPlayer.playError();
            } else {
                logManager.addEntry(new LogEntry(login, LocalDateTime.now(), LogType.LOGIN));
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Успішно! " + login + ", ви ввійшли в систему!");
                SoundPlayer.playSuccess();
                passField.clear();
                keypad.reshuffle();
            }
        });

        HBox buttons = new HBox(15, clearBtn, loginBtn, backBtn);
        buttons.setAlignment(Pos.CENTER);

        root.getChildren().addAll(title, formGrid, keypad, messageLabel, buttons);
        scene = new Scene(root, 800, 600);
    }

    public Scene getScene() {
        return scene;
    }
}
