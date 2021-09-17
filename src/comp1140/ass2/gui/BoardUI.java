package comp1140.ass2.gui;

import comp1140.ass2.model.Board;
import comp1140.ass2.model.Die;
import comp1140.ass2.gui.DieUI;
import comp1140.ass2.model.Location;
import javafx.scene.Group;

public class BoardUI extends Group {
    BoardUI (Board board) {
        super();
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                Location loc = new Location(x, y);
                DieUI die = new DieUI(board.getPieceAt(loc), true);
                //die.setTranslateX();
            }
        }
    }
}
