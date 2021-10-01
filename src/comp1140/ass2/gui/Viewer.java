package comp1140.ass2.gui;

import comp1140.ass2.model.*;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 * A very simple viewer for piece placements in the Cublino game.
 *
 * NOTE: This class is separate from your main game class.  This
 * class does not play a game, it just illustrates various piece
 * placements.
 *
 * @author Andrew originally, but Zack moved Andrew's code into ViewerScene.java
 * and rewrote this
 */
public class Viewer extends Application {

    /* Viewer dimensions */
    private static final int VIEWER_WIDTH = 933;
    private static final int VIEWER_HEIGHT = 700;

    private final Scene scene = new ViewerScene(new Group(), VIEWER_WIDTH, VIEWER_HEIGHT);

    /**
     * Start method for this Viewer application.
     *
     * @param primaryStage Stage (window)
     */
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cublino Viewer");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

}
