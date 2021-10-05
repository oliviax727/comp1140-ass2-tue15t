package comp1140.ass2.ai;

import comp1140.ass2.model.Player;
import comp1140.ass2.model.Result;
import comp1140.ass2.model.State;

public class StandardHeuristic extends Heuristic {
    /**
     * Standard Heuristic class
     * @author Olivia
     */

    StandardHeuristic() {
        super();
    }

    @Override
    protected int weightFunction(int x, int y) { return y; } // Will also account for different players later

    @Override
    public int getHeuristic(State currentState, Player currentPlayer) {
        if (currentState.isGameOver()) {
            if (currentState.getResult() == Result.DRAW) { return 0; }
            else if (Player.toPlayer(currentState.getResult()) == currentPlayer) { return Heuristic.infinity; }
            else { return - 1 * Heuristic.infinity; }
        }
        return Heuristic.avgBoard(boardWeights); // STUB - WILL ADD LATER
        /*
        Plan for this Heuristic:
        for each square, the localised 'value' H is:
        H = w * e * tf * df
        Where:
        - w is the weight
        - e is 1 if it's the current player's die (-1 if enemy die, 0 if empty)
        - tf is the value of the top face
        - df is the difference between top face and south/north face depending on player, i.e. top - south (no abs.)
         */
    }
}
