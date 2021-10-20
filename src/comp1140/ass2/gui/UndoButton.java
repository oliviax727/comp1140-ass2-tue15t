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
        setLayoutX(680);
        setLayoutY(608);
        setDisable(true);
        setOnAction(actionEvent -> {
            delegate.undo();
        });
    }

}
