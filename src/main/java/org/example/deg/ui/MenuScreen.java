package org.example.deg.ui;

import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;
import org.example.deg.App;
import org.example.deg.AppContext;

// 2-е вікно з кнопками + “типові паролі” зверху
public class MenuScreen {

    private final Scene scene;
    private TranslateTransition tickerTransition;

    public MenuScreen(App app, AppContext context) {

        // Основний контейнер
        VBox root = new VBox(0);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(0, 30, 30, 30));
        root.setStyle("-fx-font-size: 18px;");

        scene = new Scene(root, 800, 500);

        // ---------- Сірий верхній бар ----------
        HBox tickerWrapper = new HBox();
        tickerWrapper.setAlignment(Pos.CENTER_LEFT);
        tickerWrapper.setMinHeight(40);
        tickerWrapper.setPrefHeight(40);
        tickerWrapper.setMaxHeight(40);
        tickerWrapper.setPadding(new Insets(5, 10, 5, 10));
        tickerWrapper.setStyle(
                "-fx-background-color: #e0e0e0;" +
                        "-fx-border-color: #cccccc;" +
                        "-fx-border-width: 0 0 1 0;"
        );

        StackPane tickerPane = new StackPane();
        tickerPane.setAlignment(Pos.CENTER_LEFT);
        tickerPane.setPrefHeight(30);

        // Розтягуємо панель на всю ширину сірого бару
        tickerPane.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(tickerPane, Priority.ALWAYS);

        Text tickerText = new Text("Типові паролі: qwerty1234   01234   password   guest   123456   admin123");
        tickerText.setStyle("-fx-font-size: 14px;");

        // Кліп: ширина = ширині внутрішньої панелі (тобто саме сірої області без полів)
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(tickerPane.widthProperty());
        clip.heightProperty().bind(tickerPane.heightProperty());
        tickerPane.setClip(clip);

        tickerPane.getChildren().add(tickerText);
        tickerWrapper.getChildren().add(tickerPane);

        // Коли відома ширина панелі та тексту — запускаємо анімацію
        tickerPane.widthProperty().addListener((obs, ov, nv) ->
                restartTickerMarquee(tickerPane, tickerText));
        tickerText.layoutBoundsProperty().addListener((obs, ov, nv) ->
                restartTickerMarquee(tickerPane, tickerText));

        // одноразовий старт
        restartTickerMarquee(tickerPane, tickerText);

        // ---------- Основна частина з кнопками ----------
        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(30, 0, 0, 0));

        Label title = new Label("Головне меню");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Button registerBtn = new Button("Реєстрація");
        Button loginBtn = new Button("Вхід");
        Button adminBtn = new Button("Admin");
        Button authorBtn = new Button("Про автора");
        Button exitBtn = new Button("Вийти");

        double btnWidth = 220;
        registerBtn.setPrefWidth(btnWidth);
        loginBtn.setPrefWidth(btnWidth);
        adminBtn.setPrefWidth(btnWidth);
        authorBtn.setPrefWidth(btnWidth);
        exitBtn.setPrefWidth(btnWidth);

        registerBtn.setOnAction(e -> app.showRegistrationScreen());
        loginBtn.setOnAction(e -> app.showLoginScreen());
        adminBtn.setOnAction(e -> app.showAdminLoginScreen());
        authorBtn.setOnAction(e -> app.showAuthorScreen());
        exitBtn.setOnAction(e -> System.exit(0));

        centerBox.getChildren().addAll(title, registerBtn, loginBtn, adminBtn, authorBtn, exitBtn);

        root.getChildren().addAll(tickerWrapper, centerBox);
    }

    /**
     * Marquee: текст повністю заходить зліва (невидимий),
     * проходить через всю ширину панелі,
     * повністю виходить справа (невидимий) і повторюється.
     */
    private void restartTickerMarquee(Region pane, Text text) {
        double paneWidth = pane.getWidth();
        double textWidth = text.getLayoutBounds().getWidth();

        if (paneWidth <= 0 || textWidth <= 0) {
            return; // ще не пораховано
        }

        if (tickerTransition != null) {
            tickerTransition.stop();
        }

        double fromX = -textWidth;   // повністю схований ліворуч
        double toX   = paneWidth;    // повністю схований праворуч

        tickerTransition = new TranslateTransition(Duration.seconds(20), text);
        tickerTransition.setFromX(fromX);
        tickerTransition.setToX(toX);
        tickerTransition.setCycleCount(Animation.INDEFINITE);
        tickerTransition.setInterpolator(Interpolator.LINEAR);
        tickerTransition.play();
    }

    public Scene getScene() {
        return scene;
    }
}
