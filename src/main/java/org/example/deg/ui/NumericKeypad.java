package org.example.deg.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

// Панель з кнопками 0–9 у випадковому порядку
public class NumericKeypad extends GridPane {

    private final List<Button> digitButtons = new ArrayList<>();
    private final Consumer<Integer> onDigitClicked;

    public NumericKeypad(Consumer<Integer> onDigitClicked) {
        this.onDigitClicked = onDigitClicked;

        setHgap(10);
        setVgap(10);
        setPadding(new Insets(10));
        setAlignment(Pos.CENTER);

        createButtons();
        reshuffle();
    }

    private void createButtons() {
        for (int i = 0; i <= 9; i++) {
            int digit = i;
            Button btn = new Button(String.valueOf(digit));
            btn.setPrefWidth(50);
            btn.setOnAction(e -> onDigitClicked.accept(digit));
            digitButtons.add(btn);
        }
    }

    public void reshuffle() {
        getChildren().clear();
        Collections.shuffle(digitButtons);

        int cols = 3;
        for (int index = 0; index < digitButtons.size(); index++) {
            int row = index / cols;
            int col = index % cols;
            add(digitButtons.get(index), col, row);
        }
    }
}
