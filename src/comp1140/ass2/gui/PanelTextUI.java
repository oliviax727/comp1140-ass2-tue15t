package comp1140.ass2.gui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class PanelTextUI extends Label {
    PanelTextUI(String text, double yPosition) {
        super(text);
        setStyle("-fx-font-family: Nunito; -fx-font-size: 20; -fx-font-weight: 300; -fx-font-style: italic;");
        setPrefWidth(215);
        setPrefHeight(50);
        setTextFill(Color.WHITE);
        setLayoutX(640);
        setAlignment(Pos.BOTTOM_RIGHT);
        setLayoutY(yPosition);
    }
}
