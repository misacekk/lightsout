package com.example.lightsoutpobuda;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class HelloController {

    @FXML
    private GridPane grid; // Kontejner z FXML, kam budeme skládat čtverečky

    private final int SIZE = 3; // Rozměr hry (3x3). Můžeš změnit na 5 a bude to těžší.
    private Button[][] buttons = new Button[SIZE][SIZE]; // Naše "mapa" tlačítek pro snadný přístup

    // Definice vzhledu pomocí CSS stylů
    private final String ON = "-fx-background-color: yellow; -fx-border-color: black;";  // Rozsvíceno
    private final String OFF = "-fx-background-color: gray; -fx-border-color: black;";   // Zhasnuto

    /**
     * Metoda, která se spustí při startu. Vybuduje herní pole.
     */
    @FXML
    public void initialize() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Button btn = new Button();
                btn.setPrefSize(80, 80); // Aby to nebyla blecha, ale pořádné tlačítko
                btn.setStyle(ON); // Na začátku všechno svítí

                // Tyhle proměnné potřebujeme, aby si lambda výraz (e -> ...)
                // pamatoval, na jakých souřadnicích tlačítko leží.
                int row = r;
                int col = c;

                // Při kliknutí se spustí metoda Klikani pro danou pozici
                btn.setOnAction(e -> Klikani(row, col));

                grid.add(btn, c, r); // Přidání do vizuálního okna
                buttons[r][c] = btn; // Uložení do našeho pole pro logiku
            }
        }
    }

    /**
     * Hlavní herní mechanika: Kliknutí na jedno políčko ovlivní i sousedy.
     */
    private void Klikani(int r, int c) {
        // Přepneme křížový vzor (střed a 4 sousedé)
        prepni(r, c);       // Kliknuté tlačítko
        prepni(r - 1, c);   // Horní soused
        prepni(r + 1, c);   // Dolní soused
        prepni(r, c - 1);   // Levý soused
        prepni(r, c + 1);   // Pravý soused

        // Po každém kliku zkontrolujeme, jestli už je tma
        if (kontrolaVyhry()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("WIN");
            alert.setHeaderText(null);
            alert.setContentText("Vyhrál jsi! Všechno zhaslo.");
            alert.showAndWait();
        }
    }

    /**
     * Bezpečně přepne barvu tlačítka.
     * Obsahuje kontrolu, abychom nevypadli z pole (IndexOutOfBounds).
     */
    private void prepni(int r, int c) {
        // Kontrola, jestli souřadnice [r, c] vůbec existují v naší mřížce
        if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
            Button btn = buttons[r][c];
            // Klasický toggle: Je-li ON, dej OFF. Jinak dej ON.
            if (btn.getStyle().equals(ON)) {
                btn.setStyle(OFF);
            } else {
                btn.setStyle(ON);
            }
        }
    }

    /**
     * Projde všechna tlačítka a zjistí, jestli ještě nějaké svítí.
     */
    private boolean kontrolaVyhry() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                // Pokud najdeme byť jen jedno svítící (ON), hra pokračuje
                if (buttons[r][c].getStyle().equals(ON)) {
                    return false;
                }
            }
        }
        return true; // Všechna jsou OFF -> Vítězství!
    }

    /**
     * Restartuje hru.
     */
    private void newGame(){
        // Poznámka: initialize() sice vytvoří nová tlačítka,
        // ale v GridPane zůstanou i ta stará pod nimi.
        // Lepší by bylo nejdřív grid.getChildren().clear();
        initialize();
    }
}