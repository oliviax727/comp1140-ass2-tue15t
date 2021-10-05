package comp1140.ass2.gui;

import javafx.scene.control.Button;

/**
 * Class for the button used to change the view mode between "Classic" and "123456".
 * @author Andrew
 */
public class ViewModeButton extends Button {
    // True for "Classic" mode, false for "123456" mode
    private boolean isViewClassic;

    /**
     * Constructs new button
     *
     * @param isViewClassic View mode of the button at initialisation.
     * @param delegate Application to which the button belongs to. Used for updateBoard().
     */
    ViewModeButton(boolean isViewClassic, UIDelegate delegate) {
        super(isViewClassic ? "Classic" : "123456");
        this.isViewClassic = isViewClassic;

        // Set button styling
        setPrefWidth(100);
        setPrefHeight(20);
        setLayoutX(765);
        setLayoutY(140);
        setStyle("-fx-alignment: center-right;" +
                "-fx-font-family: Nunito; " +
                "-fx-font-size: 18;" +
                "-fx-background-color: transparent; " +
                "-fx-text-fill: white; " +
                "-fx-underline: true"
        );

        // Set event to update the View Mode when button is clicked
        setOnAction(actionEvent -> {
            this.isViewClassic = !this.isViewClassic;
            setText(this.isViewClassic ? "Classic" : "123456");
            delegate.setIsClassic(this.isViewClassic);
        });
    }

    /**
     * @return Whether the current view mode is classic (instead of numbers)
     */
    public boolean getIsViewClassic() {
        return isViewClassic;
    }
}
