package comp1140.ass2.gui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * Generic label for right-aligned text on right panel. (e.g. for the current turn).
 * @author Andrew
 */
public class PanelDataLabel extends Label {
    /**
     * Constructs new PanelDataLabel
     * @param text text in the label
     * @param yPosition y-position of the text
     */
    PanelDataLabel(String text, double yPosition) {
        super(text);

        // Set styling
        setStyle("-fx-font-family: Nunito; -fx-font-size: 18; -fx-font-style: italic;");
        setPrefWidth(215);
        setPrefHeight(50);
        setTextFill(Color.WHITE);
        setLayoutX(640);
        setAlignment(Pos.BOTTOM_RIGHT);
        setLayoutY(yPosition);
    }
}
