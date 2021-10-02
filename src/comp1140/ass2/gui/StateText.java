package comp1140.ass2.gui;

import comp1140.ass2.model.State;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * Group for the text on a viewer that is state-sensitive. ie.
 * - The current turn text (with heading)
 * - The game mode text (i.e. Pur/Contra)
 * @author Andrew
 */
public class StateText extends Group {
    private final int TURN_Y_POSITION = 172; // y-position of the Turn heading & text
    private final PanelHeadingLabel turnHeading = new PanelHeadingLabel("Turn", TURN_Y_POSITION);
    private PanelDataLabel turnText;

    /**
     * Default constructor for when state is invalid or not given.
     */
    StateText() {
        super();
        update(null);
    }

//    /**
//     * Constructs a StateText object given a certain state
//     * @param state the state
//     */
//    StateText(State state) {
//        super();
//        update(state);
//    }

    void update(State state) {
        getChildren().clear();

        if (state == null) {
            turnText = new PanelDataLabel("None ", TURN_Y_POSITION-2);
            getChildren().addAll(turnHeading, turnText);
        } else {
            // The game mode text (i.e. Pur/Contra)
            Label gameModeText = new Label(state.isPur?"Pur":"Contra");
            gameModeText.setPrefWidth(100);
            gameModeText.setStyle("-fx-font-family: Nunito; -fx-font-size: 30; -fx-font-weight: 200; -fx-font-style: italic;");
            gameModeText.setTextFill(Color.WHITE);
            gameModeText.setLayoutX(760);
            gameModeText.setLayoutY(90);
            gameModeText.setAlignment(Pos.CENTER);

            // The current turn text
            String curTurn = "";
            switch (state.getCurrentTurn()) {
                case WHITE_TURN -> curTurn = "White (Player 1)";
                case BLACK_TURN -> curTurn = "Black (Player 2)";
                case GAMEOVER   -> curTurn = "Game Over";
            }
            turnText = new PanelDataLabel(curTurn, TURN_Y_POSITION-2);

            getChildren().addAll(gameModeText, turnHeading, turnText);
        }
    }
}
