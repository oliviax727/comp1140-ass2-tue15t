package comp1140.ass2.ai;

import comp1140.ass2.model.Player;
import comp1140.ass2.model.Result;
import comp1140.ass2.model.State;
import comp1140.ass2.model.Turn;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.MILLISECONDS;

@Timeout(value = 130000, unit = MILLISECONDS)
public class Tournament {
    static Negamax negamax = new Negamax();
    static ABPAI abpai = new ABPAI();
    static long timeout = 60_000;

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        int[] scores = new int[] {0, 0, 0};

        while (System.currentTimeMillis() - start < timeout) {
            State end = simpleTournament(new State("PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7"), true);
            System.out.println(
                    "Game (ABPAI vs. Negamax) with result: " + end.getResult()
                            + " and white score " + end.getBoard().getScore(Player.WHITE)
                    );
            scores[end.getResult().ordinal() - 1]++;
        }

        while (System.currentTimeMillis() - start < timeout) {
            State end = simpleTournament(new State("PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7"), false);
            System.out.println(
                    "Game (Negamax vs. ABPAI) with result: " + end.getResult()
                            + " and white score " + end.getBoard().getScore(Player.WHITE)
            );
            switch (end.getResult()) {
                case WHITE_WIN: scores[1]++;
                case BLACK_WIN: scores[0]++;
                case DRAW: scores[2]++;
            }
        }

        System.out.println(
                "Tournament Complete with ABPAI wins: " + scores[0] + "; Negamax wins: " +
                        scores[1] + "; Draws: " + scores[2] + "."
        );
    }

    public static State simpleTournament(State state, boolean ABfirst) {
        boolean first = true;
        while (state.getCurrentTurn() != Turn.GAMEOVER) {
            if (first && ABfirst) {
                state.applyMove(abpai.getMoveForState(state));
            } else {
                state.applyMove(negamax.getMoveForState(state));
            }
            first = !first;
        }
        return state;
    }
}
