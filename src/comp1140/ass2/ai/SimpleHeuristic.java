package comp1140.ass2.ai;
import comp1140.ass2.model.Player;
import comp1140.ass2.model.Result;
import comp1140.ass2.model.State;

/**
 * @author Olivia
 */
public class SimpleHeuristic extends Heuristic {
    protected final int[][] boardWeights;

    // Simple Heuristic with constant weighting
    SimpleHeuristic() {
        int[][] weights = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                weights[i][j] = 10;
            }
        }
        boardWeights = weights;
    }

    // Simple heuristic multiplication - constant state
    @Override
    public int getHeuristic(State currentState, Player currentPlayer) {
        if (currentState.isGameOver()) {
            if (currentState.getResult() == Result.DRAW) { return 0; }
            else if (Player.toPlayer(currentState.getResult()) == currentPlayer) { return Heuristic.infinity; }
            else { return - 1 * Heuristic.infinity; }
        }
        return Heuristic.avgBoard(boardWeights); //* currentState.getBoard().getScore(currentPlayer);
    }
}
