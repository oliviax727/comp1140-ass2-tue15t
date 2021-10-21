package comp1140.ass2.gui;

import javafx.scene.control.Button;

/**
 * A class for the done button in GameScene for completing a turn
 * @author Zack and Andrew
 */
public class DoneButton extends Button {

    /**
     * Constructs a DoneButton.
     * @param delegate the GameScene to call when the button is clicked
     */
    DoneButton(GameScene delegate) {
        super();
        setStyle("-fx-font-family: Nunito; -fx-font-size: 16; -fx-background-color: white;");
        setLayoutX(665);
        setLayoutY(608);
        setDisable(true);
        setOnAction(actionEvent -> delegate.finishMove());
    }

}
