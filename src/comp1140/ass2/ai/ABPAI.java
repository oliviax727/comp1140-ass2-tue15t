package comp1140.ass2.ai;

import comp1140.ass2.model.*;
import javafx.util.Pair;
import org.junit.jupiter.api.Timeout;

import java.util.Date;

public class ABPAI extends AI {
    /**
     * Alpha-Beta Pruning Algorithm (AI) Class
     *
     * @author Olivia
     */

    StandardHeuristic heuristic = new StandardHeuristic();
    final int timeout = 5000;

/*
(Original Psuedocode - Remove when complete)

function ALPHA-BETA-SEARCH(game, state) returns an action
    player ← game.TO-MOVE(state)
    value, move ← MAX-VALUE(game, state,−∞,+∞)
    return move

*/
    /**
     * Runs an APB algorithim.
     */
    @Override
    public Move getMoveForState(State state) {
        //TODO (Olivia) Add a timekeeping/tree depth system similar to in COMP1130 Assignment 3
        Date timer = new Date();
        int counter = 1;
        long start = timer.getTime();
        Move formedMove = new Move();
        state = state.deepCopy();

        // This function will be repeatedly called with an improved value until a timeout is reached,
        // or a stack overflow error occurs. Each loop, the pruned tree depth is increased
        while (timer.getTime() - start < timeout) {
            try {
                formedMove = maxPrune(state, -Heuristic.infinity,
                        Heuristic.infinity, Player.toPlayer(state.getCurrentTurn()),
                        counter).getValue();

            } catch (StackOverflowError error) {
                break;
            } finally {
                counter++;
            }
        }

        return formedMove;
    }

    /**
     * Performs the maximising section of the ABP-Algorithim, this function will be recusively called until a complete
     * ideal move by the maximising player is formed.
     *
     * @param state the current game state
     * @param alpha the alpha value in the pruning process
     * @param beta the beta value in the pruning process
     * @param maxPlayer the maximising player
     * @param n the maximum depth of the tree allowed from the top level
     * @return a pair containing the value of the child node, and it's designated best move
     */
/*
function MAX-VALUE(game, state,α, β) returns a (utility, move) pair
        if game.IS-TERMINAL(state) then return game.UTILITY(state, player ), null
        v ← −∞
        for each a in game.ACTIONS(state) do
            v2 , a2 ← MIN-VALUE(game, game.RESULT(state, a),α, β)
            if v2 > v then
                v, move ← v2 , a
                α ← MAX(α, v)
            if v ≥ β then return v, move
        return v, move
 */
    private Pair<Integer, Move> maxPrune(State state, int alpha, int beta, Player maxPlayer, int n) {
        System.out.println(n);
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0) {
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

/*
(Original Psuedocode - Remove when complete)

function MIN-VALUE(game, state,α, β) returns a (utility, move) pair
        if game.IS-TERMINAL(state) then return game.UTILITY(state, player ), null
        v ← +∞
        for each a in game.ACTIONS(state) do
            v2 , a2 ← MAX-VALUE(game, game.RESULT(state, a),α, β)
            if v2 < v then
                v, move ← v2 , a
                β ← MIN(β, v)
            if v ≤ α then return v, move
        return v, move
 */

    /**
     * Performs the minimising section of the ABP-Algorithim, this function will be recusively called until a complete
     * ideal move by the minimising player is formed.
     *
     * @param state the current game state
     * @param alpha the alpha value in the pruning process
     * @param beta the beta value in the pruning process
     * @param maxPlayer the maximising player
     * @param n the maximum depth of the tree allowed from the top level
     * @return a pair containing the value of the child node, and it's designated best move
     */
    private Pair<Integer, Move> minPrune(State state, int alpha, int beta, Player maxPlayer, int n) {
        System.out.println(n);
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0) {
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

    public static void main(String[] args) {
        ABPAI ai = new ABPAI();
        State state = new State("PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7");
        System.out.println(ai.getMoveForState(state));
    }
}
