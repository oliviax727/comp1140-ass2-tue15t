package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;

/**
 * Group for the dice net. This group renders
 * - the default net skeleton outline (for when no dice is selected)
 * - the DieUI objects of the net
 * - the heading for the dice net
 * @author Andrew
 */
public class DieNet extends Group {
    public boolean empty; // Is the net empty, i.e. no dice is being displayed

    /* Dimensions */
    private static final int DIE_SIZE = 55;
    private static final int CENTRE_X = 750;
    private static final int CENTRE_Y = 370;
    private static final int SPACING = 8;
    private static final int OUTLINE_WEIGHT = 3;

    // Heading for the Dice Net
    private final PanelHeadingLabel heading = new PanelHeadingLabel("Dice Net", 220);

    /**
     * Class for the default net skeleton outlines.
     * These are the images that are shown when no die is being considered.
     */
    private static class Outline extends Group {
        /**
         * Constructor for Outline
         * @param faceName The text of the face of the outline
         */
        Outline(String faceName) {
            super();
            double size = DIE_SIZE-OUTLINE_WEIGHT;
            Rectangle outline = new Rectangle(size, size);
            outline.setArcHeight(OUTLINE_WEIGHT*6.0);
            outline.setArcWidth(OUTLINE_WEIGHT*6.0);
            outline.setFill(Color.TRANSPARENT);
            outline.setStroke(Color.WHITE);
            outline.setStrokeWidth(OUTLINE_WEIGHT);
            outline.setX(-size/2.0);
            outline.setY(-size/2.0);

            Label faceText = new Label(faceName);
            faceText.setStyle("-fx-font-size: 16; -fx-font-style: italic; -fx-font-family: Nunito;");
            faceText.setTextFill(Color.WHITE);
            faceText.setAlignment(Pos.CENTER);
            faceText.setPrefWidth(DIE_SIZE);
            faceText.setTranslateX(-DIE_SIZE/2.0);
            faceText.setPrefHeight(DIE_SIZE);
            faceText.setTranslateY(-DIE_SIZE/2.0);

            this.getChildren().addAll(outline, faceText);
        }
    }


    /**
     * Constructor for DieNet for when no die is selected
     */
    DieNet() {
        super();
        update(null);
    }

    void update(Die die) {
        getChildren().clear();

        if (die == null) {
            empty = true;
            getChildren().add(heading);

            this.placeDie(new Node[]{
                    new Outline("Top"),
                    new Outline("North"),
                    new Outline("East"),
                    new Outline("South"),
                    new Outline("West"),
                    new Outline("Under")
            });
        } else {
            empty = false;
            getChildren().add(heading);

            // Die representing for each face of the net
            Die north = die.deepCopy();
            north.tipTo(Direction.SOUTH);
            Die east = die.deepCopy();
            east.tipTo(Direction.WEST);
            Die south = die.deepCopy();
            south.tipTo(Direction.NORTH);
            Die west = die.deepCopy();
            west.tipTo(Direction.EAST);
            Die bottom = south.deepCopy();
            bottom.tipTo(Direction.NORTH);

            // List of die in canonical order (see Direction Enum)
            Die[] dice = new Die[]{die, north, east, south, west, bottom};

            // Convert to Die objects to DieUI
            DieUI[] diceUI = new DieUI[6];
            for (int i = 0; i < 6; i++) {
                diceUI[i] = new DieUI(dice[i], null, false, DIE_SIZE, true, null);
            }

            placeDie(diceUI);
        }
    }

    /**
     * Render net given a list of centred die node objects.
     *
     * @param diceNodes list of die in canonical order (see Direction Enum)
     */
    private void placeDie(Node[] diceNodes) {
        // Position offsets
        int[] dx = {0, 0, SPACING + DIE_SIZE, 0, - SPACING - DIE_SIZE, 0};
        int[] dy = {0, - SPACING - DIE_SIZE, 0, SPACING + DIE_SIZE, 0, (SPACING + DIE_SIZE)*2};

        for (int i = 0; i < 6; i++) {
            diceNodes[i].setTranslateX(CENTRE_X + dx[i]);
            diceNodes[i].setTranslateY(CENTRE_Y + dy[i]);
            getChildren().add(diceNodes[i]);
        }
    }
}
