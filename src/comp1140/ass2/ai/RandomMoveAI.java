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
    public Move getMoveForState(State state) {

        // Add a delay so that this AI is more natural
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        state = state.deepCopy();
        Random r = new Random();
        Set<Move> moves = state.getLegalMoves();

        int moveNum = r.nextInt(moves.size());
        int i = 0;
        for (Move move : moves) {
            if (i == moveNum) return move;
            i++;
        }
        // Shouldn't ever get here because the moveNum should be in the right range
        throw new RuntimeException("Internal error in getMoveForState occurred.");
    }
}
