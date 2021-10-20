package comp1140.ass2.gui;

import javafx.animation.ScaleTransition;
import javafx.scene.Group;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class MenuButton extends Group {
    private final Duration HOVER_DURATION = new Duration(170);
    private final double HOVER_GROWTH_FACTOR = 1.04;

    MenuButton(String name, double x, double y) {
        super();
        ImageView viewerButton = Game.makeIV(name);
        viewerButton.setLayoutX(x);
        viewerButton.setLayoutY(y);
        viewerButton.setFitHeight(150);
        viewerButton.setFitWidth(500);
        viewerButton.setTranslateX(-500.0/2.0);
        viewerButton.setTranslateY(-150.0/2.0);
        getChildren().add(viewerButton);

        setOnMouseEntered(e -> {
            setMouseOver(true);
        });
        setOnMouseExited(e -> {
            setMouseOver(false);
        });
        setOnMousePressed(e -> {
            setMouseOver(false);
        });
    }

    private void setMouseOver (boolean mouseOver) {
        ScaleTransition t = new ScaleTransition(HOVER_DURATION, MenuButton.this);
        t.setToX(mouseOver ? HOVER_GROWTH_FACTOR : 1);
        t.setToY(mouseOver ? HOVER_GROWTH_FACTOR : 1);
        t.play();
    }

    //TODO make button shrink on mousedown
}
