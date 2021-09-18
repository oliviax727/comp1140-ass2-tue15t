package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import comp1140.ass2.model.Player;
import javafx.scene.Group;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class DieUI extends Group {
    private final Die die;

    DieUI (Die die, boolean shadow, double size) {
        super();
        this.die = die;

        ImageView backIV = new ImageView(DieUI.class.getResource("assets/dice/" + die.getAssetName() + ".png").toString());
        backIV.setFitWidth(size*2.0);
        backIV.setFitHeight(size*2.0);
        backIV.setX(-size);
        backIV.setY(-size);
        backIV.setSmooth(true);
        if (shadow) {
            DropShadow dropShadow = new DropShadow();
            dropShadow.setRadius(15);
            dropShadow.setOffsetX(8);
            dropShadow.setOffsetY(8);
            dropShadow.setSpread(0.5);
            dropShadow.setColor(Color.color(52.0/255.0, 26.0/255, 0.0, 0.4));
            backIV.setEffect(dropShadow);
        }
        this.getChildren().add(backIV);
    }

    public Die getDie() {
        return die;
    }
}