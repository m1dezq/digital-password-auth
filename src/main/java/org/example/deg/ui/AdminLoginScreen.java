package org.example.deg.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.deg.App;
import org.example.deg.AppContext;
import org.example.deg.model.Role;
import org.example.deg.model.User;
import org.example.deg.model.UserManager;
import org.example.deg.util.SoundPlayer;

import java.util.Optional;

// Вікно входу для адміна
public class AdminLoginScreen {

    private final Scene scene;

    public AdminLoginScreen(App app, AppContext context) {

        UserManager userManager = context.getUserManager();

        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-font-size: 18px;");

        Label title = new Label("Вхід адміністратора");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);

        Label loginLabel = new Label("Логін:");
        TextField loginField = new TextField("admin");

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
        Button loginBtn = new Button("Увійти як адмін");

        clearBtn.setOnAction(e -> {
            passField.clear();
            messageLabel.setText("");
            keypad.reshuffle();
        });

        backBtn.setOnAction(e -> app.showMenuScreen());

        loginBtn.setOnAction(e -> {
            String login = loginField.getText().trim();
            String password = passField.getText();

            Optional<User> userOpt = userManager.validateLogin(login, password);
            if (userOpt.isEmpty() || userOpt.get().getRole() != Role.ADMIN) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Невірні дані адміністратора.");
                SoundPlayer.playError();
            } else {
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Успішний вхід адміністратора!");
                SoundPlayer.playSuccess();
                app.showAdminPanelScreen();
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
