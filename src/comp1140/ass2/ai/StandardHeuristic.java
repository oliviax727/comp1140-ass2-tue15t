package comp1140.ass2.ai;

import comp1140.ass2.model.*;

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
        if (currentState.getCurrentTurn() == Turn.GAMEOVER) {
            if (currentState.getResult() == Result.DRAW) { return 0; }
            else if (Player.toPlayer(currentState.getResult()) == currentPlayer) { return Heuristic.infinity; }
            else { return - 1 * Heuristic.infinity; }
        }
        //return Heuristic.avgBoard(boardWeights); // STUB - WILL ADD LATER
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
        int[][] tally = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                Location loc = new Location(i,j);
                int top = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.UP);
                int front = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.NORTH);
                int back = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.SOUTH);

                tally[i][j] = boardWeights[i][j];

                /* If the die is at the end, then all that matters is it's top value.
                 * If the die is not, then we consider whether it is at an even or an odd distance from the end, and
                 * the distance
                */
                if (loc.y == 0 || loc.y == 6) {
                    tally[i][j] *= top;
                } else if (loc.y == 1 || loc.y == 5) {
                    tally[i][j] *= ((currentPlayer == Player.BLACK ? back : front) - top);
                } else

                if (currentState.getBoard().getPieceAt(loc).owner != currentPlayer) {
                    tally[i][j] *= -1;
                }
            }
        }
        return avgBoard(tally) * currentState.getBoard().getScore(currentPlayer);
    }
}
