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

    private final UIDelegate delegate;
    private final int boardX;
    private final int boardY;
    private boolean isInteractive;

    private final DieUI[][] pieces = new DieUI[7][7];

    /**
     * Constructs a board that contains dice on it.
     * @param x the x-coordinate to place the board
     * @param y the y-coordinate to place the board
     * @param delegate the delegate to call when die events happen
     * @param net the DieNet that the dice should update
     * @param isInteractive whether or not the board should respond to clicks
     * @author Andrew, modified by Zack
     */
    BoardUI (UIDelegate delegate, int x, int y, DieNet net, boolean isInteractive) {
        super();
        this.delegate = delegate;
        boardX = x;
        boardY = y;
        this.isInteractive = isInteractive;

        // Set up the dice
        for (int col = 0; col < 7; col++) {
            for (int row = 0; row < 7; row++) {
                DieUI dieUI = new DieUI(null, this, true, DIE_SIZE, true, net);
                dieUI.setTranslateX(BOARD_EDGE + HOLE_SIZE/2.0 + col*(HOLE_SIZE+HOLE_SPACING)+boardX);
                dieUI.setTranslateY(BOARD_EDGE + HOLE_SIZE/2.0 + (6-row)*(HOLE_SIZE+HOLE_SPACING)+boardY);
                pieces[col][row] = dieUI;
                getChildren().add(dieUI);
            }
        }
        update();
    }

    /**
     * Update every die on the board by looping through the locations
     * @author Andrew, modified by Zack
     */
    public void update() {
        State state = delegate.getState();
        Board board = state == null ? new Board() : state.getBoard();
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                pieces[x][y].setDie(board.getPieceAt(new Location(x, y)));
                pieces[x][y].setIsViewClassic(delegate.isViewClassic());
                pieces[x][y].update();
            }
        }
    }

    /**
     * Called when a die has been clicked. Different things will happen
     * depending on the state of the UI.
     * @param dieUI the DieUI object that has been clicked
     */
    public void dieClicked(DieUI dieUI) {

        if (!isInteractive) return;

        Location loc = getLocationOfDie(dieUI);
        System.out.println("Die was clicked at "+loc); // TODO remove debug message

        deselectAll();
        dieUI.setSelected(true);
    }

    /**
     * Get the location of a die by searching through the array.
     * @param die the die to determine the location of
     * @return the location of the die
     * @author Zack
     */
    private Location getLocationOfDie(DieUI die) {
        for (int x = 0; x < 7; x++)
            for (int y = 0; y < 7; y++)
                if (pieces[x][y] == die)
                    return new Location(x, y);
        throw new RuntimeException("Could not find the requested DieUI object");
    }

    /**
     * Deselects all the dice on the board
     */
    public void deselectAll() {
        for (int x = 0; x < 7; x++)
            for (int y = 0; y < 7; y++)
                pieces[x][y].setSelected(false);
    }

}
