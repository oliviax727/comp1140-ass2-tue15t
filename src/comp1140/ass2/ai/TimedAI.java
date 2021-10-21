package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.Player;
import comp1140.ass2.model.State;

import java.util.concurrent.TimeUnit;

public class TimedAI extends AI {
    /**
     * TimedAI Class
     *
     * @author Olivia
     */

    StandardHeuristic heuristic = new StandardHeuristic();
    final int timeout;
    Move bestMove;
    private boolean isCalculatingMove = false;

    public TimedAI() {
        timeout = 2000;
    }

    public TimedAI(int timeout) {
        this.timeout = timeout;
    }

    /**
     * Repeatedly calls the runAI function and guards against infinite operation/stack overflow.
     *
     * @param state the current state
     * @return The decided best move
     */
    @Override
    public Move getMoveForState(State state) {

        if (isCalculatingMove)
            throw new IllegalStateException("This AI is already in the process" +
                    "of calculating a move.");

        isCalculatingMove = true;
        bestMove = null;

        State threadState = state.deepCopy();
        Thread thread = new Thread(() -> {
            int depth;
            for (depth = 1; !Thread.currentThread().isInterrupted(); depth++) {
                try {
                    Move foundMove = runAI(threadState, depth);
                    if (!Thread.currentThread().isInterrupted()) bestMove = foundMove;
                } catch (StackOverflowError error) {
                    break;
                }
            }
        });
        thread.start();

        // Wait for the timeout and then return the best move found. If none
        //  got found, return the first legal move.
        // If interrupted, we just return the best value we found
        try { TimeUnit.MILLISECONDS.sleep(timeout); }
        catch (InterruptedException ignored) { }
        thread.interrupt(); // Cancel the search

        if (bestMove == null) {
            for (Move move : state.getLegalMoves())
                return move;
            throw new IllegalStateException("There were no moves possible");
        }
        isCalculatingMove = false;
        return bestMove;

    }

    /**
     * A general function that each subclass uses to run the AI algorithim.
     *
     * @param state the current state
     * @param n the depth of the lookahead game tree
     * @return The decided best move
     */
    protected Move runAI(State state, int n) { return new Move(); }

}
