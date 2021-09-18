package comp1140.ass2.gui;

import javafx.scene.control.Button;

public class ViewModeButton extends Button {
    private boolean isViewClassic;
    ViewModeButton(boolean isViewClassic, Viewer viewer) {
        super(isViewClassic ? "Classic" : "123456");
        this.isViewClassic = isViewClassic;
        setPrefWidth(100);
        setPrefHeight(20);
        setLayoutX(765);
        setLayoutY(138);
        setStyle("-fx-alignment: center-right;" +
                "-fx-font-family: Nunito; " +
                "-fx-font-size: 19; -fx-font-weight: 400; " +
                "-fx-background-color: transparent; " +
                "-fx-text-fill: white;"
        );
        setOnAction(actionEvent -> {
            this.isViewClassic = !this.isViewClassic;
            setText(this.isViewClassic ? "Classic" : "123456");
            viewer.updateBoard();
        });
    }

    public boolean getIsViewClassic() {
        return isViewClassic;
    }
}
