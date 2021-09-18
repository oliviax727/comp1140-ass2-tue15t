package comp1140.ass2.gui;

import comp1140.ass2.gui.Viewer;
import comp1140.ass2.model.State;
import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;

public class PlacementUI extends HBox {
    PlacementUI(Viewer viewer) {
        super();

        TextField textField = new TextField(viewer.state.toEncoding());
        textField.setPrefWidth(470);
        textField.setPrefHeight(38);
        textField.setStyle("-fx-font-family: Nunito; -fx-font-size: 16;"); //-fx-font-size: 16;
        textField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                viewer.makePlacement(textField.getText());
            }
        });
        textField.textProperty().addListener(event -> {
            String placement = textField.getText();
            boolean bad = !State.isValid(placement) && !placement.equals("");
            textField.pseudoClassStateChanged(PseudoClass.getPseudoClass("error"), bad);
        });

        Button refresh = new Button("Refresh");
        refresh.setStyle("-fx-font-family: Nunito; -fx-font-size: 16; -fx-background-color: white;");
        refresh.setOnAction(actionEvent -> {
            viewer.makePlacement(textField.getText());
        });

        getChildren().addAll(textField, refresh);
        setSpacing(30);
        setLayoutX(260);
        setLayoutY(700 - 90);
        setAlignment(Pos.CENTER);
    }
}
