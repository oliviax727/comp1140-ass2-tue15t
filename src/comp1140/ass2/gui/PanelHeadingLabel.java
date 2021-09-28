package comp1140.ass2.gui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * Generic label for left-aligned headings on right panel. (e.g. View Mode, Dice Net, Turn).
 * @author Andrew
 */
public class PanelHeadingLabel extends Label {
    /**
     * Constructs new PanelHeadingLabel
     * @param text text in the heading
     * @param yPosition y-position of the heading
     */
    PanelHeadingLabel(String text, double yPosition) {
        super(text);

        // Set styling
        setStyle("-fx-font-family: Nunito; -fx-font-size: 24; -fx-font-weight: bold;");
        setPrefWidth(130);
        setPrefHeight(50);
        setTextFill(Color.WHITE);
        setLayoutX(640);
        setAlignment(Pos.BOTTOM_LEFT);
        setLayoutY(yPosition);
    }
}

