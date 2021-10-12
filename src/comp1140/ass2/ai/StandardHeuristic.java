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
    protected int weightFunction(int x, int y) { return y - 3; } // Will also account for different players later

    @Override
    public int getHeuristic(State currentState, Player currentPlayer) {
        if (currentState.getCurrentTurn() == Turn.GAMEOVER) {
            if (currentState.getResult() == Result.DRAW) { return 0; }
            else if (Player.toPlayer(currentState.getResult()) == currentPlayer) { return Heuristic.infinity; }
            else { return - 1 * Heuristic.infinity; }
        }

        int[][] tally = new int[7][7];

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                Location loc = new Location(i,j);
                if (currentState.getBoard().getPieceAt(loc) == null) { continue; }

                int top = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.UP);
                int front = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.NORTH);
                int back = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.SOUTH);

                tally[i][j] = boardWeights[i][j];

                /*
                * Heuristic Rules for each individual die:
                 * 1. If the die is not at the end, then all that matters is how close it is to the end. This value
                 * becomes the weight.
                 * 2. If the die is owned by the opponent, multiply the weight by -1.
                 * 3. If the die is next to its end position, we consider the difference between the top and front/back
                 * values. This value intends to calculate the disadvantage to the player if they tip to the goal.
                 * 4. The value produced in step 2 is added in to the weight if the die in question belongs to the
                 * opponent. and is multiplied in if otherwise.
                 * 5. If the die is at the ending position on the board, multiply in the weight by the top value of the
                 * die.
                */
                if (currentState.getBoard().getPieceAt(loc).owner != currentPlayer) {
                    tally[i][j] *= -1;
                }

                if ((loc.y == 0 && currentPlayer == Player.BLACK) || (loc.y == 6 && currentPlayer == Player.WHITE)) {
                    tally[i][j] *= top;
                } else if ((loc.y == 1 && currentPlayer == Player.BLACK) || (loc.y == 5 && currentPlayer == Player.WHITE)) {
                    int diff = (currentPlayer == Player.BLACK ? front : back) - top;
                    if (currentState.getBoard().getPieceAt(loc).owner != currentPlayer) {
                        tally[i][j] += diff;
                    } else {
                        tally[i][j] *= diff;
                    }
                }
            }
        }
        return avgBoard(tally) * currentState.getBoard().getScore(currentPlayer);
    }
}
