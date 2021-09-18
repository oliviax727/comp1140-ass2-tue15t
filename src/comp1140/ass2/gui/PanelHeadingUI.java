package comp1140.ass2.gui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class PanelHeadingUI extends Label {
    PanelHeadingUI(String text, double yPosition) {
        super(text);
        setStyle("-fx-font-family: Nunito; -fx-font-size: 24; -fx-font-weight: bold;");
        setPrefWidth(130);
        setPrefHeight(50);
        setTextFill(Color.WHITE);
        setLayoutX(640);
        setAlignment(Pos.BOTTOM_LEFT);
        setLayoutY(yPosition);
    }
}

