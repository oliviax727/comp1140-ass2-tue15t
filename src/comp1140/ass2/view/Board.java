package comp1140.ass2.view;

import comp1140.ass2.controller.MoveMaker;
import comp1140.ass2.model.Step;
import comp1140.ass2.model.State;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Board extends Application implements MoveMaker {

    private static final int BOARD_WIDTH = 933;
    private static final int BOARD_HEIGHT = 700;

    private final Group root = new Group();

    //  FIXME Task 9 (CR): Implement a basic playable Cublino game in JavaFX that only allows valid moves to be played

    // TODO Add undo/redo buttons for move so you only have to commit to a move at the endmove

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cublino");
        Scene scene = new Scene(root, BOARD_WIDTH, BOARD_HEIGHT);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Given a current game state, it will return a step (move) for the human player to play.
     *
     * @param gameState Current game state
     * @return Step (move) decided by the human player
     */
    @Override
    public Step getStep(State gameState, int maxTime) { return null; }

    // There might be other methods here, but it really depends on the template
    // we get given.
}
