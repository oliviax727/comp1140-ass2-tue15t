package comp1140.ass2.gui;

import comp1140.ass2.ai.MoveMaker;
import comp1140.ass2.model.*;
import javafx.scene.Group;

import java.util.function.Consumer;

/**
 * Group for the dice on the board. However, this does not render the 'board' itself,
 * which is instead apart of the background.
 * @author Andrew, some modifications by Zack
 */
public class BoardUI extends Group {
    /* Board dimensions */
    private static final int HOLE_SIZE = 58;
    private static final int BOARD_EDGE = 17;
    private static final int HOLE_SPACING = 10;
    private static final int DIE_SIZE = 50;

    /**
     * Constructs an empty board
     */
    BoardUI () {
        super();
    }

    /**
     * Constructs a board that contains dice on it.
     * @param board the board object to display
     * @param BOARD_X the x-coordinate to place the board
     * @param BOARD_Y the y-coordinate to place the board
     * @param isViewClassic true if the dice should be displaced with the
     *                      "classic" view, false otherwise.
     * @param UIDelegate the delegate to call when die events happen
     * @author Andrew
     */
    BoardUI (Board board, int BOARD_X, int BOARD_Y, boolean isViewClassic, UIDelegate UIDelegate) {
        super();
        if (board == null) return;

        /**
         * Loop through positions on the board.
         */
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                Location loc = new Location(x, y);
                Die die = board.getPieceAt(loc);
                if (die == null) continue;

                // Create DieUI for position
                DieUI dieUI = new DieUI(die, UIDelegate, true, DIE_SIZE, isViewClassic);

                // Position dice
                double xPos = BOARD_EDGE + HOLE_SIZE/2.0 + x*(HOLE_SIZE+HOLE_SPACING)+BOARD_X;
                double yPos = BOARD_EDGE + HOLE_SIZE/2.0 + (6-y)*(HOLE_SIZE+HOLE_SPACING)+BOARD_Y;
                dieUI.setTranslateX(xPos);
                dieUI.setTranslateY(yPos);
                this.getChildren().add(dieUI);
            }
        }
    }

}
