package org.example.deg.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import org.example.deg.App;
import org.example.deg.AppContext;

import java.net.URL;

public class AuthorScreen {

    private final Scene scene;

    public AuthorScreen(App app, AppContext context) {

        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-font-size: 18px;");

        Label title = new Label("Про автора");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // ---- ФОТОГРАФІЯ ----
        ImageView photoView;
        try {
            // шукаємо foto.jpg у корені resources
            URL url = AuthorScreen.class.getResource("/foto.jpg");
            if (url == null) {
                // якщо раптом назва без розширення
                url = AuthorScreen.class.getResource("/foto");
            }
            System.out.println("PHOTO URL = " + url);

            Image img = new Image(url.toExternalForm());
            photoView = new ImageView(img);
            photoView.setFitWidth(220);       // ширина фото
            photoView.setPreserveRatio(true); // зберігати пропорції
        } catch (Exception ex) {
            ex.printStackTrace();
            photoView = new ImageView(); // якщо раптом не знайде файл
        }

        // ---- ІНФОРМАЦІЯ ПРО АВТОРА ----
        Label info = new Label(
                "ПІБ: Іщенко А. О.\n" +
                        "ВНЗ: ВНТУ\n" +
                        "Факультет: ІТКІ\n" +
                        "Група: 1БС-24б"
        );

        Button backBtn = new Button("Назад");
        backBtn.setOnAction(e -> app.showMenuScreen());

        root.getChildren().addAll(title, photoView, info, backBtn);
        scene = new Scene(root, 600, 500);
    }

    public Scene getScene() {
        return scene;
    }
}
