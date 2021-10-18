package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.State;
import comp1140.ass2.model.Step;

import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * AI that returns a "random" move
 * @author Zack
 */
public class RandomMoveAI extends AI {

    /**
     * Picks a random element out of the set of steps available if there are
     * steps available. Repeatedly do this until a move has been made.
     *
     * This is quite slow, O(n) actually. This AI is only basic and for testing
     * though, so it shouldn't matter.
     *
     * @param state the state to get a move for
     * @return a random move for a particular state
     */
    @Override
    public void getMoveForState(State state, Consumer<Move> callback) {

        // Add a delay so that this AI is more natural
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        state = state.deepCopy();
        Move move = new Move();
        Random r = new Random();

        Set<Step> steps = state.getLegalSteps();
        if (steps.size() == 0) callback.accept(Move.PASS);

        while (move.getMoveLength() == 0 || !move.isComplete()) {
            // While the move still isn't complete, keep adding random steps
            int stepNum = r.nextInt(steps.size());
            int i = 0;
            for (Step step : steps) {
                if (i == stepNum) {
                    move.addStep(step);
                    state.applyStep(step);
                    break;
                }
                i++;
            }
            steps = state.getLegalSteps();
        }
        callback.accept(move);
    }
}
