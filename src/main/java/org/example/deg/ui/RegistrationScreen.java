package org.example.deg.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.deg.App;
import org.example.deg.AppContext;
import org.example.deg.model.LogEntry;
import org.example.deg.model.LogManager;
import org.example.deg.model.LogType;
import org.example.deg.model.UserManager;
import org.example.deg.util.SoundPlayer;

import java.time.LocalDateTime;

// Вікно реєстрації
public class RegistrationScreen {

    private final Scene scene;

    public RegistrationScreen(App app, AppContext context) {

        UserManager userManager = context.getUserManager();
        LogManager logManager = context.getLogManager();

        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-font-size: 18px;");

        Label title = new Label("Реєстрація користувача");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);

        Label loginLabel = new Label("Логін:");
        TextField loginField = new TextField();

        Label passLabel1 = new Label("Пароль:");
        PasswordField passField1 = new PasswordField();
        passField1.setEditable(false);

        Label passLabel2 = new Label("Повторіть пароль:");
        PasswordField passField2 = new PasswordField();
        passField2.setEditable(false);

        double fieldWidth = 260;
        loginField.setPrefWidth(fieldWidth);
        passField1.setPrefWidth(fieldWidth);
        passField2.setPrefWidth(fieldWidth);

        formGrid.add(loginLabel, 0, 0);
        formGrid.add(loginField, 1, 0);
        formGrid.add(passLabel1, 0, 1);
        formGrid.add(passField1, 1, 1);
        formGrid.add(passLabel2, 0, 2);
        formGrid.add(passField2, 1, 2);

        Label infoLabel = new Label("Клікніть по полю пароля, щоб вибрати, куди вводити цифри.");
        Label messageLabel = new Label();

        final PasswordField[] activeField = {passField1};
        passField1.setOnMouseClicked(e -> activeField[0] = passField1);
        passField2.setOnMouseClicked(e -> activeField[0] = passField2);

        NumericKeypad keypad = new NumericKeypad(digit -> {
            PasswordField field = activeField[0];
            field.setText(field.getText() + digit);
        });

        Button clearBtn = new Button("Очистити");
        Button backBtn = new Button("Назад");
        Button registerBtn = new Button("Зареєструватись");

        clearBtn.setOnAction(e -> {
            loginField.clear();
            passField1.clear();
            passField2.clear();
            messageLabel.setText("");
            keypad.reshuffle();
        });

        backBtn.setOnAction(e -> app.showMenuScreen());

        registerBtn.setOnAction(e -> {
            String login = loginField.getText().trim();
            String p1 = passField1.getText();
            String p2 = passField2.getText();

            if (login.isEmpty() || p1.isEmpty() || p2.isEmpty()) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Заповніть логін та обидва паролі.");
                SoundPlayer.playError();
                return;
            }

            if (!p1.equals(p2)) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Паролі не співпадають.");
                SoundPlayer.playError();
                return;
            }

            if (!p1.matches("\\d+")) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Пароль має містити тільки цифри.");
                SoundPlayer.playError();
                return;
            }

            boolean ok = userManager.registerUser(login, p1);
            if (!ok) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Такий логін вже існує або дані некоректні.");
                SoundPlayer.playError();
            } else {
                logManager.addEntry(new LogEntry(login, LocalDateTime.now(), LogType.REGISTRATION));
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Успішно! " + login + ", ви зареєструвались!");
                SoundPlayer.playSuccess();
                passField1.clear();
                passField2.clear();
                keypad.reshuffle();
            }
        });

        HBox buttons = new HBox(15, clearBtn, registerBtn, backBtn);
        buttons.setAlignment(Pos.CENTER);

        root.getChildren().addAll(title, formGrid, infoLabel, keypad, messageLabel, buttons);
        scene = new Scene(root, 900, 620);
    }

    public Scene getScene() {
        return scene;
    }
}
