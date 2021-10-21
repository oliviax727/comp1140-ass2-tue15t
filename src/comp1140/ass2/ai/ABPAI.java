package comp1140.ass2.ai;

import comp1140.ass2.model.*;
import javafx.util.Pair;
import java.lang.*;

public class ABPAI extends TimedAI {
    /**
     * Alpha-Beta Pruning Algorithm (AI) Class
     *
     * @author Olivia
     */

    public ABPAI() {
        super();
    }

    public ABPAI(int timeout) {
        super(timeout);
    }

    @Override
    protected Move runAI(State state, int n) {
        return maxPrune(state, -Heuristic.infinity, Heuristic.infinity, Player.toPlayer(state.getCurrentTurn()), n).getValue();
    }

    /**
     * Performs the maximising section of the ABP-Algorithim.
     *
     * @param state the current game state
     * @param alpha the alpha value in the pruning process
     * @param beta the beta value in the pruning process
     * @param maxPlayer the maximising player
     * @param n the maximum depth of the tree allowed from the top level
     * @return a pair containing the value of the child node, and it's designated best move
     */
    private Pair<Integer, Move> maxPrune(State state, int alpha, int beta, Player maxPlayer, int n) {
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0 || isTimeOut()) {
            return new Pair<>(heuristic.getHeuristic(state, maxPlayer), new Move());
        }

        int value = - Heuristic.infinity;
        Move move = new Move();

        for (Move s: state.getLegalMoves()) {
            State newState = state.deepCopy(); newState.applyMove(s);
            Pair<Integer, Move> out = minPrune(newState, alpha, beta, maxPlayer, n-1);
            int v = out.getKey();
            if (v > value) {
                value = v;
                move = s;
                alpha = Math.max(alpha, value);
            }
            if (value >= beta) {
                return new Pair<>(value, move);
            }
        }

        return new Pair<>(value, move);
    }

    /**
     * Performs the minimising section of the ABP-Algorithim.
     *
     * @param state the current game state
     * @param alpha the alpha value in the pruning process
     * @param beta the beta value in the pruning process
     * @param maxPlayer the maximising player
     * @param n the maximum depth of the tree allowed from the top level
     * @return a pair containing the value of the child node, and it's designated best move
     */
    private Pair<Integer, Move> minPrune(State state, int alpha, int beta, Player maxPlayer, int n) {
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0 || isTimeOut()) {
            return new Pair<>(heuristic.getHeuristic(state, maxPlayer), new Move());
        }

        int value = Heuristic.infinity;
        Move move = new Move();

        for (Move s: state.getLegalMoves()) {
            State newState = state.deepCopy(); newState.applyMove(s);
            Pair<Integer, Move> out = maxPrune(newState, alpha, beta, maxPlayer, n-1);
            int v = out.getKey();
            if (v < value) {
                value = v;
                move = s;
                beta = Math.min(beta, value);
            }
            if (value <= alpha) { return new Pair<>(value, move); }
        }

        return new Pair<>(value, move);
    }
}
