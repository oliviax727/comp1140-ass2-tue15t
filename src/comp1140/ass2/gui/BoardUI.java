package comp1140.ass2.gui;

import comp1140.ass2.model.Board;
import comp1140.ass2.model.Die;
import comp1140.ass2.gui.DieUI;
import comp1140.ass2.model.Location;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.shape.Rectangle;


public class BoardUI extends Group {
    private static final int HOLE_SIZE = 58;
    private static final int BOARD_EDGE = 17;
    private static final int HOLE_SPACING = 10;
    private static final int DIE_SIZE = 50;
    private final int BOARD_X;
    private final int BOARD_Y;

    // Empty board
    BoardUI () {
        super();
        this.BOARD_X = 0;
        this.BOARD_Y = 0;
    }

    // Includes all dice and viewed dice
    BoardUI (Board board, int BOARD_X, int BOARD_Y) {
        super();
        //Rectangle hitbox = new Rectangle(0,0,580, 550);
        //hitbox.setOpacity(0);
        //this.getChildren().add(hitbox);
        this.BOARD_X = BOARD_X;
        this.BOARD_Y = BOARD_Y;
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                Location loc = new Location(x, y);
                Die die = board.getPieceAt(loc);
                if (die == null) continue;
                DieUI dieUI = new DieUI(die, true, DIE_SIZE);
                dieUI.setTranslateX(convertX(x));
                dieUI.setTranslateY(convertY(y));
//                dieUI.setOnMouseEntered(mouseEvent -> {
//                    updateNet(new DieNetUI(die));
//                    //System.out.println(loc+" ("+mouseEvent.getX()+", "+mouseEvent.getY()+")");
//                });
//                dieUI.setOnMouseExited(mouseEvent -> {
//                    updateNet(new DieNetUI());
//                });
                this.getChildren().add(dieUI);
            }
        }
        // TODO Move this to a seen wide thing?
        // Bugging up when i load in a new placement
        this.setOnMouseMoved(mouseEvent -> {
            // THEORY FOR BUG, Still on old event listener! using old board!
            System.out.println("hello "+mouseEvent.getSceneX()+" "+mouseEvent.getSceneY());
            for (int x = 0; x < 7; x++) {
                for (int y = 0; y < 7; y++) {
                    Location loc = new Location(x, y);
                    Die die = board.getPieceAt(loc);
                    if (die == null) continue;
                    if (Math.abs(convertX(x)-mouseEvent.getSceneX()) < DIE_SIZE/2.0
                            && Math.abs(convertY(y)-mouseEvent.getSceneY()) < DIE_SIZE/2.0)
                    {
                        updateNet(new DieNetUI(die));
                        return;
                    }
                }
            }
            if (!dieNetUI.empty) updateNet(new DieNetUI());
        });
    }

    double convertX(int x) {
        return BOARD_EDGE + HOLE_SIZE/2.0 + x*(HOLE_SIZE+HOLE_SPACING)+BOARD_X;
    }

    double convertY(int y) {
        return BOARD_EDGE + HOLE_SIZE/2.0 + (6-y)*(HOLE_SIZE+HOLE_SPACING)+BOARD_Y;
    }

    Die getDieAt(double x, double y) {
        for (Node dieUI: this.getChildren()) {
            double dieX = dieUI.getTranslateX();
            double dieY = dieUI.getTranslateY();
            if (Math.max(Math.abs(dieX-x), Math.abs(dieY-y)) < DIE_SIZE/2.0) {
                return ((DieUI) dieUI).getDie();
            }
        }
        return null;
    }

    void updateNet(DieNetUI newDieNetUI) {
        this.getChildren().remove(dieNetUI);
        dieNetUI = newDieNetUI;
        this.getChildren().add(dieNetUI);
    }
}
