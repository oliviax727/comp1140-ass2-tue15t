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
 * @author Andrew and Zack
 */
public class Game extends Application {

    // Dimension constants
    private static final int WINDOW_WIDTH = 933;
    private static final int WINDOW_HEIGHT = 700;

    // Constant storing the available MoveMakers

    private final ArrayList<String> moveMakers = new ArrayList<>(Arrays.asList(
            "Human",
            "Random Move",
            "ABPAI",
            "Negamax"
            /*Make sure length of this name is no longer than "Random Move" and check it isnt too long*/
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
        stage.setResizable(false);
        launchHome();
        stage.show();
    }

    /**
     * Launches the Cublino viewer
     */
    public void launchViewer() {
        Scene scene = new ViewerScene(new Group(), this);
        stage.setTitle("Cublino Viewer");
        stage.setScene(scene);
    }

    /**
     * Launches the Cublino viewer
     */
    public void launchHome() {
        Scene scene = new MenuScene(new Group(), WINDOW_WIDTH, WINDOW_HEIGHT, moveMakers, this);
        stage.setTitle("Cublino Home");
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
        GameScene scene = new GameScene(new Group(), whiteAgent, blackAgent, isPur, this);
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
            case "Random Move" -> { return new RandomMoveAI(); }
            case "ABPAI" -> { return new ABPAI(1000); }
            case "Negamax" -> { return new Negamax(1000); }
            default -> throw new IllegalArgumentException("Did not recognise string as a valid AI player");
        }
    }

    /**
     * Makes an ImageView from a file name in the assets folder.
     * Can be used anywhere in UI!
     * @param fileName the name of the image in the assets folder
     * @return an image view of the image
      */
    public static ImageView makeIV(String fileName) {
        return new ImageView(new Image(Game.class.getResource("assets/"+fileName+".png").toString()));
    }

}
