package comp1140.ass2.gui;

import comp1140.ass2.ai.MoveMaker;
import comp1140.ass2.model.*;
import javafx.scene.Group;
import javafx.scene.Node;

import java.util.function.Consumer;

/**
 * Group for the dice on the board. However, this does not render the 'board' itself,
 * which is instead apart of the background.
 */
public class BoardUI extends Group implements MoveMaker {
    /* Board dimensions */
    private static final int HOLE_SIZE = 58;
    private static final int BOARD_EDGE = 17;
    private static final int HOLE_SPACING = 10;
    private static final int DIE_SIZE = 50;

    // Empty board
    BoardUI () {
        super();
    }

    // Includes all dice and viewed dice
    BoardUI (Board board, int BOARD_X, int BOARD_Y, boolean isViewClassic, DieHoverDelegate dieHoverDelegate) {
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
                DieUI dieUI = new DieUI(die, dieHoverDelegate, true, DIE_SIZE, isViewClassic);

                // Position dice
                double xPos = BOARD_EDGE + HOLE_SIZE/2.0 + x*(HOLE_SIZE+HOLE_SPACING)+BOARD_X;
                double yPos = BOARD_EDGE + HOLE_SIZE/2.0 + (6-y)*(HOLE_SIZE+HOLE_SPACING)+BOARD_Y;
                dieUI.setTranslateX(xPos);
                dieUI.setTranslateY(yPos);
                this.getChildren().add(dieUI);
            }
        }
    }

    /**
     * Asks the board to prompt the user to make a move for a given state.
     * @param gameState the state to make the move based on
     * @param callback the function to call with the completed move
     */
    public void requestMove(State gameState, Consumer<Move> callback) {
        // TODO : When this function is called, the Board needs to:
        //  - Store the callback somewhere in an instance variable
        //  - Update it's UI to display the state that was given to it
        //  - Let the user chose a move through a series of interactions
        //   - Note that one of these might be ending the move, which will
        //      probably be an event handled by the Game class, so that should
        //      be passed here.
        //  - Once the move is chosen, call callback(move) with the move that
        //     has been chosen.
    }
}
