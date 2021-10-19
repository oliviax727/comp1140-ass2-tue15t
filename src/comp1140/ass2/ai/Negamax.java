package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.Player;
import comp1140.ass2.model.State;
import comp1140.ass2.model.Turn;
import javafx.util.Pair;

public class Negamax extends TimedAI {
    /**
     * Negamax Algorithm (AI) Class
     *
     * @author Olivia
     */

    @Override
    protected Move runAI(State state, int n) {
        negamax(state, Player.toPlayer(state.getCurrentTurn()), n, true);
        return null;
    }

    private Pair<Integer, Move> negamax(State state, Player maxPlayer, int n, boolean isMax) {
        if (state.getCurrentTurn() == Turn.GAMEOVER || n <= 0) {
            return new Pair<>(heuristic.getHeuristic(state, maxPlayer) * (isMax? 1: -1), new Move());
        }

        int value = - Heuristic.infinity;
        Move move = new Move();
        for (Move m: state.getLegalMoves()) {
            State newState = state.deepCopy(); newState.applyMove(m);
            int v = - negamax(newState, maxPlayer, n-1, !isMax).getKey();

            if (value < v) {
                move = m;
                value = v;
            }
        }
        return new Pair<>(value, move);
    }

    public static void main(String[] args) {
        Negamax ai = new Negamax();
        State state = new State("PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7");
        System.out.println(ai.getMoveForState(state));
    }
}
