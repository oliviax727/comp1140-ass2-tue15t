package comp1140.ass2.gui;

import javafx.animation.ScaleTransition;
import javafx.scene.Group;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

/**
 * A button on either of the two menus
 * @author Andrew and Zack
 */
public class MenuButton extends Group {
    private final Duration HOVER_DURATION = new Duration(170);
    @SuppressWarnings("FieldCanBeLocal")
    private final double HOVER_GROWTH_FACTOR = 1.04;

    /**
     * Construct a new button
     * @param name the string to display
     * @param x the x-position of the button
     * @param y the y-position of the button
     */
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

        setOnMouseEntered(e -> setMouseOver(true));
        setOnMouseExited(e -> setMouseOver(false));
        setOnMousePressed(e -> setMouseOver(false));
    }

    /**
     * Animate the button according to whether the mouse has hovered or not
     * @param mouseOver true if the mouse should be animated as if it's hovered
     *                  over, false otherwise
     */
    private void setMouseOver (boolean mouseOver) {
        ScaleTransition t = new ScaleTransition(HOVER_DURATION, MenuButton.this);
        t.setToX(mouseOver ? HOVER_GROWTH_FACTOR : 1);
        t.setToY(mouseOver ? HOVER_GROWTH_FACTOR : 1);
        t.play();
    }
}
