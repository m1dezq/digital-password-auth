package org.example.deg.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.deg.App;
import org.example.deg.AppContext;

// Перше вікно: привітання + "натисніть будь-яку клавішу"
public class StartScreen {

    private final App app;
    private final AppContext context;
    private final Scene scene;
    private final VBox root;

    public StartScreen(App app, AppContext context) {
        this.app = app;
        this.context = context;

        root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        // Збільшуємо шрифт на всьому вікні
        root.setStyle("-fx-font-size: 18px;");

        Label hello = new Label("Ласкаво просимо до системи \"Цифровий пароль\"!");
        hello.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label pressKey = new Label("Натисніть будь-яку клавішу, щоб продовжити...");

        root.getChildren().addAll(hello, pressKey);

        // Збільшуємо розмір вікна
        scene = new Scene(root, 800, 500);

        scene.setOnKeyPressed(e -> app.showMenuScreen());
    }

    public Scene getScene() {
        return scene;
    }

    public void requestFocusOnRoot() {
        root.requestFocus();
    }
}
