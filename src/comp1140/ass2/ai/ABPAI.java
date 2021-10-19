package comp1140.ass2.ai;

import comp1140.ass2.model.*;
import javafx.util.Pair;

import java.util.function.Consumer;

public class ABPAI extends AI {
    /**
     * Modified Alpha-Beta Pruning Algorithm (AI) Class
     *
     * @author Olivia
     */

    StandardHeuristic heuristic = new StandardHeuristic();
    Move formedMove = new Move();

/*
(Original Psuedocode - Remove when complete)

function ALPHA-BETA-SEARCH(game, state) returns an action
    player ← game.TO-MOVE(state)
    value, move ← MAX-VALUE(game, state,−∞,+∞)
    return move

*/
    /**
     * Runs an APB algorithim with variations, as multiple steps can occur in a move.
     */
    @Override
    public Move getMoveForState(State state) {
        //TODO (Olivia) Add a timekeeping/tree depth system similar to in COMP1130 Assignment 3
        state = state.deepCopy();

        // The n-value here will be changed to vary. This function will be repeatedly called until a timeout is reached.
        maxPrune(state, - Heuristic.infinity,
                Heuristic.infinity, Player.toPlayer(state.getCurrentTurn()),
                10, true);

        formedMove.reverseSteps(); // The move is formed in reverse order, so we must reverse it first
        if (!formedMove.isComplete()) { formedMove.addStep(new Step()); }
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
     * @param isTop whether or not the function is at the first move in the tree
     * @return a pair containing the value of the child node, and it's designated best step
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
    private Pair<Integer, Step> maxPrune(State state, int alpha, int beta, Player maxPlayer, int n, boolean isTop) {
        System.out.println(n);
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0) {
            return new Pair<>(heuristic.getHeuristic(state, maxPlayer), new Step());
        }

        int value = - Heuristic.infinity;
        Step step = new Step();

        for (Step s: state.getLegalSteps()) {
            State newState = state.deepCopy(); newState.applyStep(s);
            Pair<Integer, Step> out =
                    s.getType().isEnd()?
                            minPrune(newState, alpha, beta, maxPlayer, n-1):
                            maxPrune(newState, alpha, beta, maxPlayer, n-1, true);
            //Step stp = out.getValue();
            int v = out.getKey();
            if (v > value) {
                value = v;
                step = s;
                alpha = Math.max(alpha, value);
            }
            if (value >= beta) {
                if (isTop) formedMove.addStep(step);
                return new Pair<>(value, step);
            }
        }

        // If a step is found by the function, and it is in a top state, it is added to the global move variable
        if (isTop) formedMove.addStep(step);
        return new Pair<>(value, step);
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
     * @return a pair containing the value of the child node, and it's designated best step
     */
    private Pair<Integer, Step> minPrune(State state, int alpha, int beta, Player maxPlayer, int n) {
        System.out.println(n);
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0) {
            // Pretty sure the .otherPlayer() method is not needed, this note is here for testing reminder
            return new Pair<>(heuristic.getHeuristic(state, maxPlayer), new Step());
        }

        int value = Heuristic.infinity;
        Step step = new Step();

        for (Step s: state.getLegalSteps()) {
            State newState = state.deepCopy(); newState.applyStep(s);
            Pair<Integer, Step> out =
                    s.getType().isEnd()?
                            maxPrune(newState, alpha, beta, maxPlayer, n-1, false):
                            minPrune(newState, alpha, beta, maxPlayer, n-1);
            //Step stp = out.getValue();
            int v = out.getKey();
            if (v < value) {
                value = v;
                step = s;
                beta = Math.min(beta, value);
            }
            if (value <= alpha) { return new Pair<>(value, step); }
        }

        return new Pair<>(value, step);
    }

    public static void main(String[] args) {
        ABPAI ai = new ABPAI();
        State state = new State("PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7");
        System.out.println(ai.getMoveForState(state));
    }
}
