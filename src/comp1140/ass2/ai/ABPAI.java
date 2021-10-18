package comp1140.ass2.ai;

import comp1140.ass2.model.*;
import javafx.util.Pair;

public class ABPAI extends AI {

    // THE ALGORITHIM IS INCOMPLETE - I NEED TO ACCOUNT FOR MULTI-STEP MOVES

    StandardHeuristic heuristic = new StandardHeuristic();
    Move formedMove = new Move();

/*
(Original Psuedocode - Remove when complete)

function ALPHA-BETA-SEARCH(game, state) returns an action
    player ← game.TO-MOVE(state)
    value, move ← MAX-VALUE(game, state,−∞,+∞)
    return move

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
    /**
     * Runs an APB algorithim with variations, as multiple steps can occur in a move.
     */
    @Override
    public Move getMoveForState(State state) {
        //TODO (Olivia) Add a timekeeping/tree depth system similar to in COMP1130 Assignment 3
        state = state.deepCopy();

        maxPrune(state, - Heuristic.infinity,
                Heuristic.infinity, Player.toPlayer(state.getCurrentTurn()),
                5, true);

        formedMove.reverseSteps(); // The move is formed in reverse order, so we must reverse it first
        if (!formedMove.isComplete()) { formedMove.addStep(new Step()); }
        return formedMove;
    }

    // Maximising Player is current Player
    private Pair<Integer, Step> maxPrune(State state, int alpha, int beta, Player maxPlayer, int n, boolean isTop) {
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
                            maxPrune(newState, alpha, beta, maxPlayer, n, true);
            Step stp = out.getValue();
            int v = out.getKey();
            if (v > value) {
                value = v;
                step = stp;
                alpha = Math.max(alpha, value);
            }
            if (value >= beta) {
                if (isTop) formedMove.addStep(step);
                return new Pair<>(value, step);
            }
        }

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

    // Minimising Player is opponent
    private Pair<Integer, Step> minPrune(State state, int alpha, int beta, Player maxPlayer, int n) {
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0) {
            return new Pair<>(heuristic.getHeuristic(state, maxPlayer.otherPlayer()), new Step());
        }

        int value = Heuristic.infinity;
        Step step = new Step();

        for (Step s: state.getLegalSteps()) {
            State newState = state.deepCopy(); newState.applyStep(s);
            Pair<Integer, Step> out =
                    s.getType().isEnd()?
                            maxPrune(newState, alpha, beta, maxPlayer, n-1, false):
                            minPrune(newState, alpha, beta, maxPlayer, n);
            Step stp = out.getValue();
            int v = out.getKey();
            if (v < value) {
                value = v;
                step = stp;
                beta = Math.min(beta, value);
            }
            if (value <= alpha) { return new Pair<>(value, step); }
        }

        return new Pair<>(value, step);
    }
}
