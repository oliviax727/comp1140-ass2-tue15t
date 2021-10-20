package comp1140.ass2.gui;

import javafx.scene.control.Button;

/**
 * A class for the done button in GameScene for completing a turn
 * TODO (Andrew probably) make this look nicer
 */
public class UndoButton extends Button {

    /**
     * Constructs a DoneButton.
     * @param delegate the GameScene to call when the button is clicked
     */
    UndoButton(GameScene delegate) {
        super("Undo");
        setStyle("-fx-font-family: Nunito; -fx-font-size: 16; -fx-background-color: white;");
        setLayoutX(765);
        setLayoutY(608);
        setDisable(true);
        setOnAction(actionEvent -> delegate.undo());
    }

}
