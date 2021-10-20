package comp1140.ass2.gui;

import javafx.scene.Group;
import javafx.scene.image.ImageView;

public class MenuButton extends Group {
    MenuButton(String name, int y) {
        super();
        ImageView viewerButton = Game.makeIV(name);
        viewerButton.setLayoutX(933/2.0);
        viewerButton.setLayoutY(y);
        viewerButton.setFitHeight(150);
        viewerButton.setFitWidth(500);
        viewerButton.setTranslateX(-500.0/2.0);
        viewerButton.setTranslateY(-150.0/2.0);
        getChildren().add(viewerButton);
    }

}
