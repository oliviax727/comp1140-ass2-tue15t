package comp1140.ass2.gui;

import comp1140.ass2.ai.ABPAI;
import comp1140.ass2.ai.AI;
import comp1140.ass2.ai.Negamax;
import comp1140.ass2.ai.RandomMoveAI;
import comp1140.ass2.model.Agent;
import comp1140.ass2.model.Player;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
            "Human",
            "Random Move AI",
            "ABPAI",
            "Negamax"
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
        stage.setTitle("Cublino Home");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Launches the Cublino viewer
     */
    public void launchViewer() {
        Scene scene = new ViewerScene(new Group());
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
        // TODO Have a better loading thing - it looks like the game stalls at the moment
        Agent whiteAgent = new Agent(Player.WHITE, createAIFromString(whiteMoveMaker));
        Agent blackAgent = new Agent(Player.BLACK, createAIFromString(blackMoveMaker));
        GameScene scene = new GameScene(new Group(), whiteAgent, blackAgent, isPur);
        stage.setTitle("Cublino");
        stage.setScene(scene);
    }

    /**
     * @param str the user string to create an AI for
     * @return a new AI object corresponding to that string
     */
    private AI createAIFromString(String str) {
        switch (str) {
            case "Human" -> { return null; }
            case "Random Move AI" -> { return new RandomMoveAI(); }
            case "ABPAI" -> { return new ABPAI(); }
            case "Negamax" -> { return new Negamax(); }
            default -> { throw new IllegalArgumentException("Did not recognise string as a valid AI player"); }
        }
    }

    // Makes an ImageView from a file name in the assets folder. Can be used anywhere in UI!
    public static ImageView makeIV(String fileName) {
        return new ImageView(new Image(Game.class.getResource("assets/"+fileName+".png").toString()));
    }

}
