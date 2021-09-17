package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import javafx.scene.Group;

public class DieNetUI extends Group {
    public boolean empty;
    private static final int DIE_SIZE = 60;
    private static final int CENTRE_X = 750;
    private static final int CENTRE_Y = 362;
    private static final int SPACING = 5;

    DieNetUI() {
        super();
        empty = true;
    }

    DieNetUI(Die die) {
        super();
        empty = false;
        // Die for each face
        Die north = die.deepCopy();
        north.tipTo(Direction.SOUTH);
        Die south = die.deepCopy();
        south.tipTo(Direction.NORTH);
        Die east = die.deepCopy();
        east.tipTo(Direction.WEST);
        Die west = die.deepCopy();
        west.tipTo(Direction.EAST);
        Die bottom = south.deepCopy();
        bottom.tipTo(Direction.NORTH);

        // DieUI objects for each face
        DieUI topUI   = new DieUI(die,    false, 60.0);
        topUI.setTranslateX(CENTRE_X);
        topUI.setTranslateY(CENTRE_Y);
        DieUI northUI = new DieUI(north,  false, 60.0);
        northUI.setTranslateX(CENTRE_X);
        northUI.setTranslateY(CENTRE_Y - SPACING - DIE_SIZE);
        DieUI southUI = new DieUI(south,  false, 60.0);
        southUI.setTranslateX(CENTRE_X);
        southUI.setTranslateY(CENTRE_Y + SPACING + DIE_SIZE);
        DieUI westUI  = new DieUI(west,   false, 60.0);
        westUI.setTranslateX(CENTRE_X - SPACING - DIE_SIZE);
        westUI.setTranslateY(CENTRE_Y);
        DieUI eastUI  = new DieUI(east,   false, 60.0);
        eastUI.setTranslateX(CENTRE_X + SPACING + DIE_SIZE);
        eastUI.setTranslateY(CENTRE_Y);
        DieUI bottomUI = new DieUI(bottom, false, 60.0);
        bottomUI.setTranslateX(CENTRE_X);
        bottomUI.setTranslateY(CENTRE_Y + (SPACING + DIE_SIZE)*2.0);

        this.getChildren().addAll(topUI, northUI, southUI, eastUI, westUI, bottomUI);
    }
}
