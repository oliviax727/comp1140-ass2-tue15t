package comp1140.ass2.ai;
import comp1140.ass2.model.Player;
import comp1140.ass2.model.Result;
import comp1140.ass2.model.State;
import comp1140.ass2.model.Turn;

/**
 * @author Olivia
 */
public class SimpleHeuristic extends Heuristic {
    // Simple Heuristic with constant weighting
    SimpleHeuristic() {
        super();
    }

    @Override
    protected int weightFunction(int x, int y) { return 10; }

    // Simple heuristic multiplication - constant state
    @Override
    public int getHeuristic(State currentState, Player currentPlayer) {
        if (currentState.getCurrentTurn() == Turn.GAMEOVER) {
            if (currentState.getResult() == Result.DRAW) { return 0; }
            else if (Player.toPlayer(currentState.getResult()) == currentPlayer) { return Heuristic.infinity; }
            else { return - 1 * Heuristic.infinity; }
        }
        return Heuristic.avgBoard(boardWeights);
    }
}
