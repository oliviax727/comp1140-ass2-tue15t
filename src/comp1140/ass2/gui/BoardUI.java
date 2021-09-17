package comp1140.ass2.gui;

import comp1140.ass2.model.Board;
import comp1140.ass2.model.Die;
import comp1140.ass2.gui.DieUI;
import comp1140.ass2.model.Location;
import javafx.scene.Group;

public class BoardUI extends Group {
    private static final int HOLE_SIZE = 58;
    private static final int BOARD_EDGE = 17;
    private static final int HOLE_SPACING = 10;
    // private static final int DIE_SIZE = 50;

    // Empty board
    BoardUI () {
        super();
    }

    BoardUI (Board board, int BOARD_X, int BOARD_Y) {
        super();
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                Location loc = new Location(x, y);
                Die die = board.getPieceAt(loc);
                if (die == null) continue;
                DieUI dieUI = new DieUI(die, true);
                dieUI.setTranslateX(BOARD_EDGE + HOLE_SIZE/2.0 + x*(HOLE_SIZE+HOLE_SPACING)+BOARD_X);
                dieUI.setTranslateY(BOARD_EDGE + HOLE_SIZE/2.0 + (6-y)*(HOLE_SIZE+HOLE_SPACING)+BOARD_Y);
                this.getChildren().add(dieUI);
            }
        }
    }
}
