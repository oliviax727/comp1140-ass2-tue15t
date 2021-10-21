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
            else if (Player.toPlayer(currentState.getResult()) == currentPlayer) { return Heuristic.infinity - 1; }
            else { return 1 - Heuristic.infinity; }
        }

        int[][] tally = new int[7][7];

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                Location loc = new Location(i,j);
                if (currentState.getBoard().getPieceAt(loc) == null) { continue; }

                int top = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.UP);
                int front = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.NORTH);
                int back = currentState.getBoard().getPieceAt(loc).getValueAt(Direction.SOUTH);

                Player playerDie = currentState.getBoard().getPieceAt(loc).owner;

                tally[i][j] = boardWeights[i][j];

                /*
                 * Heuristic Rules for each individual die:
                 * 1. If the die is not at the end, then all that matters is how close it is to the end. This value
                 * becomes the weight.
                 * 2. If the current player is black, multiply the weight by -1. This is a composition of two effects:
                 *   a. Multiply the weight by -1 if the die belongs to the opponent
                 *   b. Multiply the weight by -1 if the die belongs to the black player (to account for the fact that
                 *     the black player's goal is to go towards row 0, or a row with weight of -3).
                 * 3. If the die is next to its end position, we consider the difference between the top and front/back
                 * values. This value intends to calculate the disadvantage to the player if they tip to the goal.
                 * 4. The value produced in step 2 is added in to the weight if the die in question belongs to the
                 * opponent. and is multiplied in if otherwise.
                 * 5. If the die is at the ending position on the board, multiply in the weight by the top value of the
                 * die.
                */
                if (currentPlayer == Player.BLACK) {
                    tally[i][j] *= -1;
                }

                if ((loc.y == 0 && playerDie == Player.BLACK) || (loc.y == 6 && playerDie == Player.WHITE)) {
                    tally[i][j] *= top;
                } else if ((loc.y == 1 && playerDie == Player.BLACK) || (loc.y == 5 && playerDie == Player.WHITE)) {
                    int diff = (playerDie == Player.BLACK ? front : back) - top;
                    if (currentState.getBoard().getPieceAt(loc).owner != currentPlayer) {
                        tally[i][j] += diff;
                    } else {
                        tally[i][j] *= diff;
                    }
                }
            }
        }

        /*
         * Adding the score gives more weight to getting the die to the end of the board. It is added instead of
         * multiplied as it doesn't affect the heuristic too much - also if the score is zero then it does not create
         * a zero heuristic (as it's equivalent to a draw).
        */
        return sumBoard(tally) + currentState.getBoard().getScore(currentPlayer);
    }
}
