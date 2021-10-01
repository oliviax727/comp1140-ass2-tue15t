package comp1140.ass2.gui;

import comp1140.ass2.model.*;
import javafx.scene.Group;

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

    private Board board;
    private boolean isViewClassic;
    private UIDelegate delegate;
    private int boardX;
    private int boardY;

    public void setBoard(Board board) {
        this.board = board;
        updateAll();
    }

    public void setIsViewClassic(boolean isViewClassic) {
        this.isViewClassic = isViewClassic;
        updateAll();
    }

    /**
     * Constructs a board that contains dice on it.
     * @param board the board object to display
     * @param x the x-coordinate to place the board
     * @param y the y-coordinate to place the board
     * @param isViewClassic true if the dice should be displaced with the
     *                      "classic" view, false otherwise.
     * @param delegate the delegate to call when die events happen
     * @author Andrew
     */
    BoardUI (Board board, boolean isViewClassic, UIDelegate delegate, int x, int y) {
        super();
        this.board = board;
        this.isViewClassic = isViewClassic;
        this.delegate = delegate;
        boardX = x;
        boardY = y;
        updateAll();
    }

    /**
     * Update every die on the board by looping through the locations
     */
    private void updateAll() {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                Location loc = new Location(x, y);
                Die die = board.getPieceAt(loc);
                if (die == null) continue;

                // Create DieUI for position
                DieUI dieUI = new DieUI(die, delegate, true, DIE_SIZE, isViewClassic);

                // Position dice
                double xPos = BOARD_EDGE + HOLE_SIZE/2.0 + x*(HOLE_SIZE+HOLE_SPACING)+boardX;
                double yPos = BOARD_EDGE + HOLE_SIZE/2.0 + (6-y)*(HOLE_SIZE+HOLE_SPACING)+boardY;
                dieUI.setTranslateX(xPos);
                dieUI.setTranslateY(yPos);
                this.getChildren().add(dieUI);
            }
        }
    }

}
