package comp1140.ass2.ai;

import comp1140.ass2.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;


/**
 * @author Olivia
 */
@Timeout(value = 1000, unit = MILLISECONDS)
public class HeuristicTest {

    // This was originally constructed by Zack Noyes (A group member)
    private final String[] purGameOverStates = {
            "pna1jb1lc1re1rf1ng1fa2Ga7Vb7Fc7Ad7Oe7Gf7Bg7",
            "Pfa1cb1vc1ad1we1sf1ug1Pa6Hc6Wa7Fb7Fe7Ff7Rg7",
            "pba1db1mc1hd1xf1sg1pe2Fa7Fb7Dc7Ad7Oe7Vf7Hg7",
            "Pia1fb1jc1pd1re1gf1rg1Df6Ja7Gb7Bc7Xe7Mf7Gg7",
            "Pka1rb1pc1vd1ue1af1bg1Qb6Vc6Nf6Ja7Jb7Ce7Dg7",
            "Pba1ub1fc1md1te1kf1sg1Bd6Ca7Kb7Dd7Ae7Rf7Fg7",
            "Psa1rb1uc1kd1ee1gf1eg1Da6Ib6Ua7Vc7Xd7Be7Mg7",
            "Paa1xb1vc1vd1se1sf1jg1Ed6Qe6Ba7Nb7Ad7Mf7Sg7",
            "poa1rb1rc1bd1ve1dg1wb2Ga7Fb7Gc7Gd7Be7Uf7Mg7",
            "Pca1qb1sc1gd1ce1uf1gg1Lg6Fa7Wb7Sc7Gd7Df7Cg7",
            "pga1fb1cc1we1xf1gg1va2Ea7Ab7Ec7Kd7Se7Df7Fg7",
            "Pna1kb1kc1rd1ve1cf1sg1Td6Ie6Oa7Hb7Dc7Bd7Ce7",
            "pka1tc1od1oe1sf1fg1tg2Ma7Db7Hc7Vd7Je7Hf7Cg7",
            "Pwa1eb1lc1nd1be1if1cg1Tg5Ic6Fa7Db7Gd7Wf7Ug7",
            "Paa1vb1vc1rd1qe1qf1ng1Ia5Td6Me6Oa7Fc7Hd7Wg7",
            "Pwa1db1bc1ud1ue1cf1dg1Mg6Aa7Ab7Vc7Fe7Gf7Gg7",
            "Pba1fb1wc1wd1fe1vf1jg1Td6Ca7Rb7Gd7Le7Of7Sg7",
            "pgb1sc1kd1xf1hd2kg2vc3Aa7Cb7Oc7Gd7Ge7Mf7Bg7",
            "Pva1ob1bc1dd1ee1bf1rg1Td6Db7Bc7Hd7Ae7Df7Ug7",
            "Pba1vb1ec1rd1se1wf1bg1Le6Aa7Mc7Kd7Be7Df7Vg7",
            "poa1db1rc1wd1wf1bg1rg2Ga7Db7Gc7Sd7Re7Af7Kg7",
            "Pia1eb1cc1fd1ce1hf1kg1Rf6Ba7Pb7Uc7Ce7Af7Dg7",
            "pga1cb1dc1gd1if1vg1jb2Da7Vb7Dc7Fd7He7Df7Eg7",
            "Pca1xb1ac1hd1ke1vf1vg1Df6Ma7Dc7Gd7We7Xf7Wg7",
            "pnc1ud1ge1wf1xg1ed2xe2Ea7Sb7Jc7Kd7Ke7Vf7Gg7",
            "pga1gb1pc1fd1ue1bg1jb2Aa7Hb7Jc7Dd7Be7Kf7Vg7"
    };

    // This was originally constructed by Zack Noyes (A group member)
    private final String[] purStates = {
            "PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7",
            "PWb1Wc1Wg1La2Tb2Ld2Wd3ja4ia6ie6vc7vd7vf7vg7",
            "PWc1Se1La2Pc2Ld2Lg2ga3Gc3ia6ed6ie6vd7vf7vg7",
            "Pga1Se1Tb2Ld2Lg2Gc3Pa4Jb4vf5eb6ic6ed6ef6vd7",
            "Pga1Tb2Ld2cg3Pa4Jb4Mg4Cb5vd5vf5qb6ic6ed6Ga7",
            "Pwb1Tb2cg3Aa4Mb4jc4Mg4Cb5vf5qb6ic6ed6Ga7Gd7",
            "Psc1ca3sf3Mb4jc4td4Qa5Cb5Oc5vf5Wg5qb6Ga7Gd7",
            "Psc1ma2if2ca3gc3we3Qc4td4Qa5Cb5Oc5Hf6Wb7We7",
            "Pba1wb1sf1if2ca3ub3gc3Qc4Cb5Hf6Oa7Fb7Sc7We7",
            "Pbc1sf1sg1qe2ca3gc3ud3Sa5Qc6Oa7Fb7Sc7We7Af7",
            "Pbc1we1sg1oc2od2if2ud3Cb5Ea6Oa7Fb7Sc7Gd7Ne7",
            "Pba1gb1wf1db2qc2od2ud3Cb5Ea6Oa7Sc7Fd7Gf7Ng7",
            "Pba1tb1wc1sg1da2mb2ud3Cb5Mb6Oa7Wb7Cc7Fd7Ng7",
            "Pba1wc1td1wf1mb2od2ne3Sa5Id6Oa7Sc7Fd7Ce7Ng7",
            "Pba1wc1ve1wf1pg1mb2jc3Ka6Oa7Fb7Sc7Vd7Ce7Ng7",
            "Pgb1rd1ve1wf1pg1mb2af3Ka6Oa7Fb7Sc7Sd7Uf7Rg7",
            "Pva1gb1rd1wf1pg1mb2gg2Ka6Oa7Wb7Fd7Ce7Uf7Rg7",
            "Pva1gb1rd1wf1pg1mb2cf2Ka6Oa7Wb7Vc7Ce7Uf7Rg7",
            "Pva1gb1bc1pe1sg1ea2gg2Oc6Oa7Wb7Vc7Sd7Uf7Rg7",
            "Pva1gb1td1rf1sg1ea2gg2Ka6Oa7Wb7Vc7Sd7Je7Rg7",
            "Pva1gb1cd1rf1pg1ea2gg2Ka6Oa7Wb7Vc7Ud7Bf7Cg7",
            "Pgb1vc1cd1rf1pg1ea2gg2Ka6Oa7Wb7Vc7Ud7Ce7Bf7"
    };

    // All strings must have 49 characters and are all numbers 0-9
    private int[][] encodingToHBoard(String enc) {
        int[][] ret = new int[7][7];
        for (int i = 0; i < 49; i+=7) {
            for (int j = 0; j < 7; j++) {
                ret[i/7][j] = enc.charAt(i+j) - 48;
            }
        }
        return ret;
    }

    // More board variations will be added as we encounter more un-found edge cases
    private final String[][] sampleBoardsAndScores = new String[][]{
            new String[]{"1234567123456712345671234567123456712345671234567", "28"},
            new String[]{"2121212212121221212122121212212121221212122121212", "11"},
            new String[]{"9876543987654398765439876543987654398765439876543", "42"},
            new String[]{"1001011100101110010111001011100101110010111001011", "4"}
    };

    @Test
    public void sumBoardTest() {
        int[][][] simpleBoards = new int[11][7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = 0; k < 11; k++) {
                    simpleBoards[k][i][j] = k;
                }
            }
        }
        for (int i = 0; i < 11; i++) {
            int[][] board = simpleBoards[i];
            assertEquals(i*49, Heuristic.sumBoard(board));
            assertEquals(i, Heuristic.avgBoard(board));
        }
        for (String[] tests: sampleBoardsAndScores) {
            int[][] board = encodingToHBoard(tests[0]);
            int avgScore = Integer.parseInt(tests[1]);
            assertEquals(avgScore*7, Heuristic.sumBoard(board));
            assertEquals(avgScore/7, Heuristic.avgBoard(board));
        }
    }

    // Whether it's Pur or Contra is irrelevant
    @Test
    public void simpleHeuristicTest() {
        State state;
        SimpleHeuristic heu = new SimpleHeuristic();
        for (String gameo : purGameOverStates) {
            state = new State(gameo);
            if (state.getResult() == Result.DRAW) { assertEquals(heu.getHeuristic(state, Player.BLACK), 0); }
            else if (state.getResult() == Result.BLACK_WIN) {
                assertEquals(Heuristic.infinity, heu.getHeuristic(state, Player.BLACK));
                assertEquals(- Heuristic.infinity, heu.getHeuristic(state, Player.WHITE));
            }
            else {
                assertEquals(Heuristic.infinity, heu.getHeuristic(state, Player.WHITE));
                assertEquals(- Heuristic.infinity, heu.getHeuristic(state, Player.BLACK));
            }
        }

        for (String game: purStates) {
            state = new State(game);
            assertEquals(10, heu.getHeuristic(state, Player.BLACK));
            assertEquals(10, heu.getHeuristic(state, Player.WHITE));
        }
    }

    // A state with the validity protections removed - for heuristic testing
    static class UnprotectedState extends State {
        private final Board newBoard;

        UnprotectedState(String encoding){
            super("Pbc1sf1sg1qe2ca3gc3ud3Sa5Qc6Oa7Fb7Sc7We7Af7"); //Arbitrary Pur state
            newBoard = new Board(encoding.substring(1));
        }

        @Override
        public Board getBoard() {
            return newBoard;
        }
    }

    @Test
    public void standardHeuristicTest() {
        // W is the die state in question, for heuristic purposes
        String[] testStates = new String[] { "pw", "Pw", "PW", "pW"};
        StandardHeuristic heuristic = new StandardHeuristic();

        int whiteDiff = 3 - 6; int blackDiff = 4 - 6; // Since the die state is the same, the difference is constant
        for (int y = 0; y < 7; y++) {
            Location l = new Location(1, y);

            for (int i = 0; i < 4; i++) {
                int expectedSum = y - 3;
                boolean isOp = i % 2 == 1;

                expectedSum *= (isOp? -1: 1) * (i < 2? -1: 1);

                if (y == 5 && i >= 2) {
                    expectedSum = (isOp? (expectedSum+whiteDiff): (expectedSum*whiteDiff));
                } else if (y == 1 && i < 2) {
                    expectedSum = (isOp? (expectedSum+blackDiff): (expectedSum*blackDiff));
                } else if (y == 6 && i >= 2) {
                    expectedSum *= 6;
                    expectedSum += isOp? 0: 6;
                } else if (y == 0 && i < 2) {
                    expectedSum *= 6;
                    expectedSum += isOp? 0: 6;
                }

                UnprotectedState test = new UnprotectedState(testStates[i] + l.toEncoding());

                assertEquals(
                        expectedSum,
                        heuristic.getHeuristic(test, (i == 1 || i == 2)? Player.WHITE: Player.BLACK)
                );
            }
        }
    }

}
