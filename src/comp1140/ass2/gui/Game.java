package comp1140.ass2.gui;

import comp1140.ass2.model.Agent;
import comp1140.ass2.model.Player;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Arrays;

/**
 *
 * A subclass of Application that handles a playable game of Cublino
 *
 * //  FIXME Task 9 (CR): Implement a basic playable Cublino game in JavaFX that only allows valid moves to be played
 *
 * // TODO Add undo/redo buttons for move so you only have to commit to a move at the end move
 *
 * TODO have AI objects stored here. Make them null if it's a human player.
 *
 * @author Andrew and Zack
 */
public class Game extends Application {

    // Dimension constants
    private static final int WINDOW_WIDTH = 933;
    private static final int WINDOW_HEIGHT = 700;

    // Constant storing the available MoveMakers
    private final ArrayList<String> moveMakers = new ArrayList<>(Arrays.asList(
            "MoveMaker 1",
            "MoveMaker 2",
            "MoveMaker 3"
    ));

    // The application stage
    private Stage stage = null;

    /**
     * Start method for this application.
     *
     * @param primaryStage Stage (window)
     */
    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        Scene scene = new MenuScene(new Group(), WINDOW_WIDTH, WINDOW_HEIGHT, moveMakers, this);
        stage.setTitle("Main Menu");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Launches the Cublino viewer
     */
    public void launchViewer() {
        Scene scene = new ViewerScene(new Group(), WINDOW_WIDTH, WINDOW_HEIGHT);
        stage.setTitle("Cublino Viewer");
        stage.setScene(scene);
    }

    /**
     * Called when MenuScene has made a selection and the game should be
     * initialised
     * @param whiteMoveMaker the string corresponding to the move maker of
     *                      the white player
     * @param blackMoveMaker the string corresponding to the move maker of
     *                       the black player
     */
    public void madeMenuSelection(String whiteMoveMaker, String blackMoveMaker, boolean isPur) {
        // TODO make this actually get the proper MoveMaker that the user has
        //  selected. Right now it just implements a Human vs Human game.
        // TODO Have a better loading thing - it looks like the game stalls at the moment
        Agent whiteAgent = new Agent(Player.WHITE, null, "White Player");
        Agent blackAgent = new Agent(Player.BLACK, null, "Black Player");
        GameScene scene = new GameScene(new Group(), WINDOW_WIDTH, WINDOW_HEIGHT, whiteAgent, blackAgent, isPur);
        whiteAgent.setMoveMaker(scene);
        blackAgent.setMoveMaker(scene);
        stage.setTitle("Cublino");
        stage.setScene(scene);
    }
}
