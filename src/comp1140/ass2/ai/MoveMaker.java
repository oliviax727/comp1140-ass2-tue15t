package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.Step;
import comp1140.ass2.model.State;

import java.util.function.Consumer;

/**
 * A class which is able to make moves in a game of Cublino. In our
 * implementation, this is either a human player represented by a gui class,
 * or an AI.
 * TODO get rid of this class. See comments in GameScene
 */
public interface MoveMaker {
    /**
     * All MoveMakers should implement this function. It provides a state and
     * a callback. The MoveMaker should generate a move based on the game state.
     * The move returned by this function should be a valid move for the state.
     * @param gameState the state to make the move based on
     * @param callback the function to call with the completed move
     * @author Zack
     */
    void requestMove(State gameState, Consumer<Move> callback);
}
