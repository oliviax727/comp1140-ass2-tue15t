package comp1140.ass2.gui;

import comp1140.ass2.ai.MoveMaker;
import comp1140.ass2.model.Move;
import comp1140.ass2.model.Step;
import comp1140.ass2.model.State;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.function.Consumer;

public class Game extends Application {

    private static final int BOARD_WIDTH = 933;
    private static final int BOARD_HEIGHT = 700;

    private final Group root = new Group();

    //  FIXME Task 9 (CR): Implement a basic playable Cublino game in JavaFX that only allows valid moves to be played

    // TODO Add undo/redo buttons for move so you only have to commit to a move at the end move

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cublino");
        Scene scene = new Scene(root, BOARD_WIDTH, BOARD_HEIGHT);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // There might be other methods here, but it really depends on the template
    // we get given.
}

/*
  Zack: Plan discussed with Andrew.
  1. This class should handle the overall gameplay and interaction between the
        agents, but not be concerned with the actual visual display, etc.
  2. We should subclass GameScene extends Scene, making this the class that
        handles the actual UI information, but also the functionality of getting
        moves from the user, etc.
  3. This GameScene class should be a MoveMaker, implementing the required
        function below:

    /**
     * Asks the board to prompt the user to make a move for a given state.
     * @param gameState the state to make the move based on
     * @param callback the function to call with the completed move
     * /
    public void requestMove(State gameState, Consumer<Move> callback) {
        // When this function is called, the Board needs to:
        //  - Store the callback somewhere in an instance variable
        //  - Update it's UI to display the state that was given to it
        //  - Let the user chose a move through a series of interactions
        //   - Note that one of these might be ending the move, which will
        //      probably be an event handled by the Game class, so that should
        //      be passed here.
        //  - Once the move is chosen, call callback(move) with the move that
        //     has been chosen.
    }
*/
