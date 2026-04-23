package com.example.lightsoutpobuda;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class HelloController {

    @FXML
    private GridPane grid;

    private final int SIZE = 3;
    private Button[][] buttons = new Button[SIZE][SIZE];

    private final String ON = "-fx-background-color: yellow; -fx-border-color: black;";
    private final String OFF = "-fx-background-color: gray; -fx-border-color: black;";

    @FXML
    public void initialize() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Button btn = new Button();
                btn.setPrefSize(80, 80);
                btn.setStyle(ON);
                int row = r;
                int col = c;
                btn.setOnAction(e -> Klikani(row, col));
                grid.add(btn, c, r);
                buttons[r][c] = btn;
            }
        }
    }

    private void Klikani(int r, int c) {
        prepni(r, c);
        prepni(r - 1, c);
        prepni(r + 1, c);
        prepni(r, c - 1);
        prepni(r, c + 1);

        if (kontrolaVyhry()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("WIN");
            alert.setHeaderText(null);
            alert.setContentText("Vyhrál jsi");
            alert.showAndWait();
        }
    }

    private void prepni(int r, int c) {
        if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
            Button btn = buttons[r][c];
            if (btn.getStyle().equals(ON)) {
                btn.setStyle(OFF);
            } else {
                btn.setStyle(ON);
            }
        }
    }

    private boolean kontrolaVyhry() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (buttons[r][c].getStyle().equals(ON)) {
                    return false;
                }
            }
        }
        return true;
    }
    private void newGame(){
        initialize();
    }
}