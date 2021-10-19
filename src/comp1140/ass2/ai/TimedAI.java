package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.Player;
import comp1140.ass2.model.State;

public class TimedAI extends AI {

    StandardHeuristic heuristic = new StandardHeuristic();
    final int timeout = 2000;

    @Override
    public Move getMoveForState(State state) {
        int counter = 1;
        long start = System.currentTimeMillis();
        Move formedMove = new Move();
        state = state.deepCopy();

        // This function will be repeatedly called with an improved value until a timeout is reached,
        // or a stack overflow error occurs. Each loop, the pruned tree depth is increased
        while (System.currentTimeMillis() - start < timeout) {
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

    protected Move runAI(State state, int n) { return new Move(); }

}
