package comp1140.ass2.gui;

import comp1140.ass2.model.State;
import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

/**
 * Contains the placement field box and the refresh button.
 * @author Andrew
 */
public class PlacementBox extends HBox {

    /**
     * Constructs placement field box and refresh button
     *
     * @param scene Viewer in which this object lives
     */
    PlacementBox(ViewerScene scene) {
        super();
//
//        Label placementLabel = new Label("Placement");
//        placementLabel.setStyle("-fx-font-family: Nunito; -fx-font-size: 24; -fx-font-weight: bold;");
//        placementLabel.setTextFill(Color.WHITE);

        // Text field for placement entry
        TextField textField = new TextField(scene.getState().toEncoding());
        textField.setPrefWidth(470);
        textField.setPrefHeight(38);
        textField.setStyle("-fx-font-family: Nunito; -fx-font-size: 16;");

        // Make placement on if ENTER key is pressed.
        textField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) scene.makePlacement(textField.getText());
        });

        // Give red border to notify that the placement is invalid (see viewer.css)
        textField.textProperty().addListener(event -> {
            String placement = textField.getText();
            boolean invalid = !State.isValid(placement) && !placement.equals("");
            textField.pseudoClassStateChanged(PseudoClass.getPseudoClass("error"), invalid);
        });

        // Refresh button
        Button refresh = new Button("Refresh");
        refresh.setStyle("-fx-font-family: Nunito; -fx-font-size: 16; -fx-background-color: white;");

        // Make placement on if button is pressed.
        refresh.setOnAction(actionEvent -> scene.makePlacement(textField.getText()));

        // Position HBox
        getChildren().addAll(/*placementLabel, */textField, refresh);
        setSpacing(40);
        setLayoutX(245);
        setLayoutY(602);
        setPrefHeight(50);
        setAlignment(Pos.CENTER);
    }
}
