package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import comp1140.ass2.model.Player;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public class DieUI extends ImageView {
    DieUI (Die die, boolean shadow) {
        super(DieUI.class.getResource("assets/dice/" + die.getAssetName() + ".png").toString());
        this.setFitWidth(100.0);
        this.setFitHeight(100.0);
        this.setX(-50.0);
        this.setY(-50.0);
        this.setSmooth(true);
        if (shadow) {
            DropShadow dropShadow = new DropShadow();
            dropShadow.setRadius(15);
            dropShadow.setOffsetX(7);
            dropShadow.setOffsetY(7);
            dropShadow.setSpread(0.5);
            dropShadow.setColor(Color.color(52.0/255.0, 26.0/255, 0.0, 0.4));
            this.setEffect(dropShadow);
        }
    }
}