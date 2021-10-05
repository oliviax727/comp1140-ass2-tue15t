package comp1140.ass2.ai;

import comp1140.ass2.model.Player;
import comp1140.ass2.model.State;

import java.util.Arrays;

public  class Heuristic {
    /**
     * Heuristic class
     * @author Olivia
     */

    protected final int[][] boardWeights;

    //32-bit signed integer limit
    protected static int infinity = 2147483647;

    protected int weightFunction(int x, int y) { return 0; }

    Heuristic() {
        int[][] weights = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                weights[i][j] = weightFunction(i, j);
            }
        }
        boardWeights = weights;
    }

    public int getHeuristic(State currentState, Player currentPlayer) { return 0; }

    protected static int sumBoard(int[][] boardWeights) {
        int total = 0;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                total += boardWeights[i][j];
            }
        }
        return total;
    }

    protected static int avgBoard(int[][] boardWeights) {
        return sumBoard(boardWeights) / 49;
    }
}
