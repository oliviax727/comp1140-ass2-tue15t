package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.Player;
import comp1140.ass2.model.State;

public class TimedAI extends AI {
    /**
     * TimedAI Class
     *
     * @author Olivia
     */

    StandardHeuristic heuristic = new StandardHeuristic();
    final int timeout;
    long startTime;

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
        int counter = 1;
        startTime = System.currentTimeMillis();
        Move formedMove = new Move();
        state = state.deepCopy();

        // This function will be repeatedly called with an improved value until a timeout is reached,
        // or a stack overflow error occurs. Each loop, the pruned tree depth is increased
        while (!isTimeOut()) {
            try {
                formedMove = runAI(state, counter);

            } catch (StackOverflowError error) {
                break;
            } finally {
                counter++;
            }
        }

        return formedMove;
    }

    /**
     * A general function that each subclass uses to run the AI algorithim.
     *
     * @param state the current state
     * @param n the depth of the lookahead game tree
     * @return The decided best move
     */
    protected Move runAI(State state, int n) { return new Move(); }

    protected boolean isTimeOut() {
        return !(System.currentTimeMillis() - startTime < timeout);
    }

}
