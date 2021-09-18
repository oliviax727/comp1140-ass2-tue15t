package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import comp1140.ass2.model.Player;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;

public class DieUI extends Group {
    private final Die die;
    private final double DIGIT_SPACING = 17;

    DieUI (Die die, boolean shadow, double size, boolean isViewClassic) {
        super();
        this.die = die;

        ImageView baseIV = new ImageView(getAsset(die, isViewClassic));
        baseIV.setFitWidth(size*2.0);
        baseIV.setFitHeight(size*2.0);
        baseIV.setX(-size);
        baseIV.setY(-size);
        baseIV.setSmooth(true);
        if (shadow) {
            DropShadow dropShadow = new DropShadow();
            dropShadow.setRadius(15);
            dropShadow.setOffsetX(8);
            dropShadow.setOffsetY(8);
            dropShadow.setSpread(0.5);
            dropShadow.setColor(Color.color(52.0/255.0, 26.0/255, 0.0, 0.4));
            baseIV.setEffect(dropShadow);
        }
        this.getChildren().add(baseIV);



        if (!isViewClassic) {
            double[] dy = new double[]{0.0, -DIGIT_SPACING, 0.0, DIGIT_SPACING, 0.0};
            double[] dx = new double[]{0.0, 0.0, DIGIT_SPACING, 0.0, -DIGIT_SPACING};

            for (int j = 0; j < 5; j++) {
                Direction face = Direction.values()[j];
                Label digit = new Label(""+die.getValueAt(face));
                digit.setPrefHeight(size);
                digit.setPrefWidth(size);
                digit.setAlignment(Pos.CENTER);
                digit.setTranslateX(-size/2.0+dx[j]);
                digit.setTranslateY(-size/2.0+dy[j]);
                if (j==0) digit.setStyle("-fx-font-family: Nunito; -fx-font-weight: 700; -fx-font-size: 20");
                else digit.setStyle("-fx-font-family: Nunito; -fx-font-weight: 700; -fx-font-size: 12");
                digit.setTextFill(die.owner == Player.BLACK ? Color.WHITE : Color.BLACK);
                this.getChildren().add(digit);
            }

        }
    }

    public Die getDie() {
        return die;
    }

    /**
     * Returns path url of a die.
     *
     * @return Asset url from the colour, top digit, and orientation type
     */
    private String getAsset(Die die, boolean isViewClassic) {
        String player = die.owner == Player.BLACK ? "black" : "white";
        int top = die.getValueAt(Direction.UP);
        int north = die.getValueAt(Direction.NORTH);
        String orientation = "";
        if (top == 2) orientation = (north == 3 || north == 4) ? "A" : "B";
        if (top == 3) orientation = (north == 1 || north == 6) ? "A" : "B";
        if (top == 6) orientation = (north == 3 || north == 4) ? "A" : "B";
        String name = player + (isViewClassic?top + orientation:"");
        return DieUI.class.getResource("assets/dice/" + name + ".png").toString();
    }
}