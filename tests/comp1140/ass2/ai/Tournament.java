package comp1140.ass2.ai;

import comp1140.ass2.model.*;

/**
 * Runs an Alpha-Beta vs. Negamax Tournament
 * @author Olivia
 */
public class Tournament {
    static Negamax negamax = new Negamax();
    static ABPAI abpai = new ABPAI();
    static long timeout = 3_600_000; // Can change value - set for 1 hour
    static long start;

    public static void main(String[] args) {
        start = System.currentTimeMillis();
        int[] scores = new int[] {0, 0};
        System.out.println("STARTING TOURNAMENT ....");

        while (System.currentTimeMillis() - start < timeout / 2) {
            State end = simpleTournament(new State("PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7"), true);
            System.out.println(
                    "Game (ABPAI vs. Negamax) with result: " + end.getResult()
                            + " and white score " + end.getBoard().getScore(Player.WHITE)
                    );
            scores[0] += end.getBoard().getScore(Player.WHITE);
            scores[1] += end.getBoard().getScore(Player.BLACK);
        }

        while (System.currentTimeMillis() - start < timeout) {
            State end = simpleTournament(new State("PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7"), false);
            System.out.println(
                    "Game (Negamax vs. ABPAI) with result: " + end.getResult()
                            + " and white score " + end.getBoard().getScore(Player.WHITE)
            );
            scores[0] += end.getBoard().getScore(Player.BLACK);
            scores[1] += end.getBoard().getScore(Player.WHITE);
        }

        System.out.println(
                "Tournament Complete with ABPAI score: " + scores[0] + "; Negamax score: " + scores[1] + "."
        );
    }

    public static State simpleTournament(State state, boolean ABFirst) {
        boolean first = true;

        while (state.getCurrentTurn() != Turn.GAMEOVER) {
            if (first && ABFirst) {
                state.applyMove(abpai.getMoveForState(state));
            } else {
                state.applyMove(negamax.getMoveForState(state));
            }
            first = !first;
            System.out.println(state);
        }

        return state;
    }
}
