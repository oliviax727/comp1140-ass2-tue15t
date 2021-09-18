package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;

import java.awt.*;

public class DieNetUI extends Group {
    public boolean empty;
    private static final int DIE_SIZE = 55;
    private static final int CENTRE_X = 750;
    private static final int CENTRE_Y = 370;
    private static final int SPACING = 8;
    private static final int OUTLINE_WEIGHT = 3;

    private final PanelHeadingUI heading = new PanelHeadingUI("Dice Net", 220);


    class Outline extends Group {
        Outline(String faceName) {
            super();
            double size = DIE_SIZE-OUTLINE_WEIGHT;
            Rectangle outline = new Rectangle(size, size);
            outline.setArcHeight(OUTLINE_WEIGHT*3.0);
            outline.setArcWidth(OUTLINE_WEIGHT*3.0);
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


    DieNetUI() {
        super();
        empty = true;
        getChildren().add(heading);

        this.placeDie(
                new Outline("Top"),
                new Outline("North"),
                new Outline("South"),
                new Outline("East"),
                new Outline("West"),
                new Outline("Under")
        );
    }

    // TODO, rewrite with loops

    DieNetUI(Die die) {
        super();
        empty = false;
        getChildren().add(heading);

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
        DieUI topUI   = new DieUI(die,    false, DIE_SIZE, true);
        DieUI northUI = new DieUI(north,  false, DIE_SIZE, true);
        DieUI southUI = new DieUI(south,  false, DIE_SIZE, true);
        DieUI westUI  = new DieUI(west,   false, DIE_SIZE, true);
        DieUI eastUI  = new DieUI(east,   false, DIE_SIZE, true);
        DieUI bottomUI = new DieUI(bottom, false, DIE_SIZE, true);

        placeDie(topUI,northUI, southUI, westUI, eastUI, bottomUI);
    }

    private void placeDie(Node topUI, Node northUI, Node southUI, Node westUI, Node eastUI, Node bottomUI) {
        topUI.setTranslateX(CENTRE_X);
        topUI.setTranslateY(CENTRE_Y);
        northUI.setTranslateX(CENTRE_X);
        northUI.setTranslateY(CENTRE_Y - SPACING - DIE_SIZE);
        southUI.setTranslateX(CENTRE_X);
        southUI.setTranslateY(CENTRE_Y + SPACING + DIE_SIZE);
        westUI.setTranslateX(CENTRE_X - SPACING - DIE_SIZE);
        westUI.setTranslateY(CENTRE_Y);
        eastUI.setTranslateX(CENTRE_X + SPACING + DIE_SIZE);
        eastUI.setTranslateY(CENTRE_Y);
        bottomUI.setTranslateX(CENTRE_X);
        bottomUI.setTranslateY(CENTRE_Y + (SPACING + DIE_SIZE)*2.0);

        this.getChildren().addAll(topUI, northUI, southUI, eastUI, westUI, bottomUI);
    }
}
