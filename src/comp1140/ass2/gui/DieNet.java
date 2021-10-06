package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import javafx.animation.*;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.util.Duration;

/**
 * Group for the dice net. This group renders
 * - the default net skeleton outline (for when no dice is selected)
 * - the DieUI objects of the net
 * - the heading for the dice net
 * @author Andrew
 */
public class DieNet extends Group {

    /* Dimensions */
    private static final int DIE_SIZE = 55;
    private static final int CENTRE_X = 750;
    private static final int CENTRE_Y = 370;
    private static final int SPACING = 8;
    private static final int OUTLINE_WEIGHT = 3;

    private final DieUI[] diceUI = new DieUI[6];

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
            outline.setArcHeight(OUTLINE_WEIGHT*10.0);
            outline.setArcWidth(OUTLINE_WEIGHT*10.0);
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
     * Constructs a DieNet which initially doesn't display anything
     */
    DieNet() {
        super();
        getChildren().add(heading);
        // Put the outlines in
        this.placeDie(new Node[]{
                new Outline("Top"),
                new Outline("North"),
                new Outline("East"),
                new Outline("South"),
                new Outline("West"),
                new Outline("Under")
        });
        // Put the dice in (just null at the moment)
        for (int i = 0; i < 6; i++)
            diceUI[i] = new DieUI(null, null, false, DIE_SIZE, true, null, true);

        placeDie(diceUI);
    }

    /**
     * Update the dieNet based on a certain die to display.
     * This either clears each DieUI object or sets them to the corresponding
     * rotated die to get the net view
     * @param die the die to update with
     */
    void update(Die die) {

        if (die == null) {
            setDiceSynchronised(new Die[]{null, null, null, null, null, null});
        } else {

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
            setDiceSynchronised(dice);
        }
    }

    /**
     * This updates the DieUI objects, but pauses the transitions
     * after they are created and then plays them all afterwards
     * this makes them more synchronised, as one transition won't
     * be playing while the other dice are being updated.
     * @param dice the dice to set, must be an array of length 6
     */
    private void setDiceSynchronised(Die[] dice) {
        assert (dice.length == 6);

        Transition[] transitions = new Transition[6];
        for (int i = 0; i < 6; i++) {
            transitions[i] = diceUI[i].setDie(dice[i]);
            transitions[i].pause();
        }
        for (int i = 0; i < 6; i++) transitions[i].play();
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
