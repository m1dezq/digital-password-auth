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

import java.util.List;

// Виведення логів: хто зареєструвався та хто увійшов
public class AdminPanelScreen {

    private final Scene scene;

    public AdminPanelScreen(App app, AppContext context) {

        LogManager logManager = context.getLogManager();

        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-font-size: 18px;");

        Label title = new Label("Логи системи");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label regLabel = new Label("Хто зареєструвався:");
        ListView<String> regList = new ListView<>();
        fillList(regList, logManager.getEntriesByType(LogType.REGISTRATION));

        Label loginLabel = new Label("Хто увійшов:");
        ListView<String> loginList = new ListView<>();
        fillList(loginList, logManager.getEntriesByType(LogType.LOGIN));

        HBox listsBox = new HBox(30);
        listsBox.setAlignment(Pos.CENTER);
        VBox left = new VBox(5, regLabel, regList);
        VBox right = new VBox(5, loginLabel, loginList);
        left.setPrefWidth(350);
        right.setPrefWidth(350);
        listsBox.getChildren().addAll(left, right);

        Button backBtn = new Button("Вийти");
        backBtn.setOnAction(e -> app.showMenuScreen());

        root.getChildren().addAll(title, listsBox, backBtn);
        scene = new Scene(root, 900, 550);
    }

    private void fillList(ListView<String> listView, List<LogEntry> entries) {
        for (LogEntry e : entries) {
            listView.getItems().add(e.toString());
        }
    }

    public Scene getScene() {
        return scene;
    }
}
