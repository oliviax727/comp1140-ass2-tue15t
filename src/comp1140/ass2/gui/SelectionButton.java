package comp1140.ass2.gui;

import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.List;

/**
 * A class which enables a user to select from multiple options
 * TODO (Andrew probably) make this look nicer by making it something like a
 *  Group that contains arrows to select between things
 */
public class SelectionButton extends Button {

    // The index of the chosen option
    private int chosenOption = 0;
    private final List<String> options;
    private boolean isContra = false;

    /**
     * Constructs a SelectionButton.
     * @param options a non-empty list of the Strings to chose from
     * @param x the x-coordinate to place the button
     * @param y the y-coordinate to place the button
     */
    SelectionButton(List<String> options, double x, double y) {
        super(options.get(0));
        this.options=options;
        setLayoutX(x);
        setPrefWidth(200);
        setLayoutY(y);
        setOnAction(actionEvent -> {
            if (!isContra) {
                chosenOption = (chosenOption + 1) % options.size();
                setText(options.get(chosenOption));
            }
        });
        setStyle("-fx-font-family: Nunito; -fx-font-size: 24; -fx-background-color: white;");
    }

    public void setIsContra(boolean isContra) {
        this.isContra = isContra;
        if (isContra) {
            chosenOption = 0;
            setText(options.get(chosenOption));
        }
    }

}
