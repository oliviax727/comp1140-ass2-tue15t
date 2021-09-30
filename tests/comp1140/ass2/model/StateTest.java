package comp1140.ass2.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;


import java.util.HashSet;
import java.util.Set;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

@Timeout(value = 1000, unit = MILLISECONDS)
public class StateTest {

    /**
     * Tests a variety of cases for the getLegalSteps() method, which generates
     * a set of legal moves.
     *
     * I have made sure to test that,
     *  - the tipping and jumping steps generated exactly match
     *    the expected set of tests
     *  - the 'end move' step is included if and only if a step has been played
     *  - the method returns an empty set when the game is finished
     *
     * For each of these cases, I have implement separate tests for both,
     *  - the Pur variant, and
     *  - the Contra variant
     *
     * The testing cases in this test group are based upon the test case data
     * provided, with minor modifications as a result of differences between
     * moves and steps.
     * @author Andrew
     */
    @Nested
    class getLegalStepsTest {
        // Error message builder.
        String errorMsg(String state) {
            return """
                    The method getLegalSteps() in model.State returned the
                    incorrect set of legal steps for the state:
                    """ + "    " + state + "\n";
        }

        @Nested
        @DisplayName("Cublino Pur Tests")
        class purTest {

            // Copied from isGameOverPurTest.java
            String[] purGameOverStates = {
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

            /**
             * Checks getLegalSteps returns an empty set when the game is
             * finished, for the Pur variant.
             * @author Andrew
             */
            @Test
            @DisplayName("Game-over Test - Pur")
            public void purGameOverTest() {
                for (String purState : purGameOverStates) {
                    Set<Step> expected = new HashSet<>();
                    Set<Step> actual = new State(purState).getLegalSteps();
                    assertEquals(expected, actual, errorMsg(purState));
                }
            }

            // Edited from test cases in generateMovePurTest.java
            String[] purStates = {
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

            /// Created by taking the length-4 moves from test cases in generateMovePurTest.java
            String[][] purSteps = {
                    new String[]{"a1a2", "b1b2", "c1c2", "d1d2", "e1e2", "f1f2", "g1g2"},
                    new String[]{"a2a3", "a2c2", "b1b3", "b1a1", "b1d1", "b2b3", "b2c2", "c1c2", "c1a1", "c1d1", "d2d4", "d2c2", "d2e2", "d3d4", "d3c3", "d3e3", "g1g2", "g1f1"},
                    new String[]{"a2a4", "a2b2", "c1b1", "c1d1", "c2c4", "c2b2", "c2e2", "c3c4", "c3b3", "c3d3", "d2d3", "d2b2", "d2e2", "e1e2", "e1d1", "e1f1", "g2g3", "g2f2"},
                    new String[]{"a4a5", "a4c4", "b2b3", "b2a2", "b2c2", "b4b5", "b4c4", "c3c4", "c3b3", "c3d3", "d2d3", "d2c2", "d2e2", "e1e2", "e1d1", "e1f1", "g2g3", "g2f2"},
                    new String[]{"a4a5", "a4c4", "a7b7", "b2b3", "b2a2", "b2c2", "b4c4", "b5b7", "b5a5", "b5c5", "d2d3", "d2c2", "d2e2", "g4g5", "g4f4"},
                    new String[]{"a4a5", "a7b7", "b2b3", "b2a2", "b2c2", "b4d4", "b5b7", "b5a5", "b5c5", "d7c7", "d7e7", "g4g5", "g4f4"},
                    new String[]{"a5a6", "a7b7", "b4a4", "b5b7", "b5d5", "c5c6", "c5d5", "d7c7", "d7e7", "g5g6", "g5e5"},
                    new String[]{"a5a6", "b5b6", "b5d5", "b7a7", "b7c7", "c4c6", "c4b4", "c4e4", "c5c6", "c5d5", "e7d7", "e7f7", "f6f7", "f6e6", "f6g6"},
                    new String[]{"b5b6", "b5a5", "b5c5", "b7d7", "c4c5", "c4b4", "c4d4", "c7d7", "e7d7", "e7f7", "f6f7", "f6e6", "f6g6"},
                    new String[]{"a5a6", "a5b5", "b7d7", "c6b6", "c6d6", "c7d7", "e7d7", "e7g7", "f7d7", "f7g7"},
                    new String[]{"a6b6", "b5b6", "b5a5", "b5c5", "d7f7", "e7f7"},
                    new String[]{"a6b6", "a7b7", "b5b6", "b5a5", "b5c5", "c7b7", "c7e7", "d7b7", "d7e7", "f7e7", "g7e7"},
                    new String[]{"b5a5", "b5c5", "b6a6", "b6c6", "c7e7", "d7e7", "g7f7"},
                    new String[]{"a5a6", "a5b5", "a7b7", "c7b7", "d6c6", "d6e6", "d7b7", "d7f7", "e7f7", "g7f7"},
                    new String[]{"a6b6", "d7f7", "e7f7", "g7f7"},
                    new String[]{"a6b6", "c7e7", "d7e7", "f7e7", "g7e7"},
                    new String[]{"a6b6", "a7c7", "b7c7", "d7c7", "e7c7"},
                    new String[]{"a6b6", "b7d7", "c7d7", "e7d7", "f7d7"},
                    new String[]{"c6b6", "c6d6", "c7e7", "d7e7", "f7e7", "g7e7"},
                    new String[]{"a6b6", "d7f7", "e7f7", "g7f7"},
                    new String[]{"a6b6", "c7e7", "d7e7", "f7e7", "g7e7"},
                    new String[]{"a6b6", "e7g7", "f7g7"}
            };

            /**
             * Checks getLegalSteps returns *exactly* the correct set of steps
             * available, for the Pur variant.
             *
             * The steps in the sets will be either tipping steps or jumping
             * steps. This case tests the first step of a move.
             * @author Andrew
             */
            @Test
            @DisplayName("Tipping and Jumping Step Test - Pur")
            public void purTipJumpTest() {
                for (int i = 0; i < purStates.length; i++) {
                    Set<Step> expected = new HashSet<>();
                    for (int j = 0; j < purSteps[i].length; j++) {
                        expected.add(new Step(purSteps[i][j]));
                    }
                    Set<Step> actual = new State(purStates[i]).getLegalSteps();
                    assertEquals(expected, actual, errorMsg(purStates[i]));
                }
            }

            /**
             * Checks that the 'end move' step is included in the case where a
             * step has been played in a move
             * @author Andrew
             */
            @Test
            @DisplayName("End Move Test - Pur")
            public void purEndMoveTest() {
                for (String purState : purStates) {
                    Step endMove = new Step();
                    State state = new State(purState);
                    state.applyStep(state.firstLegalStep());
                    Set<Step> actual = state.getLegalSteps();
                    String message = errorMsg(state.toEncoding())
                            + "\nThe set is missing the end move step.";
                    assertTrue(actual.contains(endMove), message);
                }
            }
        }

        @Nested
        @DisplayName("Cublino Contra Tests")
        class contraTest {
            // Copied from isGameOverContraTest.java
            String[] contraGameOverStates = {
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

            /**
             * Checks getLegalSteps returns an empty set when the game is
             * finished, for the Contra variant.
             * @author Andrew
             */
            @Test
            @DisplayName("Game-over Test - Contra")
            public void contraGameOverTest() {
                for (String contraState : contraGameOverStates) {
                    Set<Step> expected = new HashSet<>();
                    Set<Step> actual = new State(contraState).getLegalSteps();
                    assertEquals(expected, actual, errorMsg(contraState));
                }
            }

            // Copied from generateMoveContraTest.java
            String[] contraStates = {
                    "CWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7",
                    "cWa1Wd1We1Wf1Wg1Lc2Bb3id6va7vb7vc7rd7vf7vg7",
                    "CWa1Gc1We1Wf1Wg1Hb2Bb3ia6ib6id6if6vc7rd7vg7",
                    "cWa1Wd1We1Wf1Wg1Td2Bb3ia6ib6qc6if6rb7rd7vg7",
                    "CWa1Wd1We1Wf1Wg1Td2Na4cb5ia6mb6if6rb7rd7rf7",
                    "cWa1Wd1We1Wf1Lg2Dd3Sa5mb6jd6if6vc7rf7",
                    "CWa1We1Wf1Ld2Lg2Kc3Sa5gd5qe6vc7rf7",
                    "cWa1We1Wf1Hc2Dd3Bg3Sa5gd5ed6qe6rf7",
                    "CWa1We1Hc2Lf2Bg3Ed4Sa5we5me6if6rf7",
                    "cWe1La2Hc2Lf2Ve3Ed4Sa5sf5me6if6be7",
                    "CWe1La2Ld2Lf2Ff3Ed4Sa5we5me6if6be7",
                    "cWe1Ld2Lf2Ba3Ff3Me4gd5Ka6me6if6fd7",
                    "CWe1Ld2Lf2Ba3Ff3Me4gd5Ka6eg6be7",
                    "cSf1Ld2Tg2Ba3Me4Nf4gd5dg5Ka6rf7"
            };

            // Copied from generateMoveContraTest.java
            String[][] contraSteps = {
                    new String[]{"a1a2", "b1b2", "c1c2", "d1d2", "e1e2", "f1f2", "g1g2"},
                    new String[]{"a7a6", "b7b6", "c7c6", "d6d5", "d6c6", "d6e6", "d7e7", "f7f6", "f7e7", "g7g6"},
                    new String[]{"a1a2", "a1b1", "b2a2", "b2c2", "b3b4", "b3a3", "b3c3", "c1c2", "c1b1", "c1d1", "e1e2", "e1d1", "f1f2", "g1g2"},
                    new String[]{"a6a5", "b6b5", "b7a7", "b7c7", "c6c5", "c6d6", "d7d6", "d7c7", "d7e7", "f6f5", "f6e6", "f6g6", "g7g6", "g7f7"},
                    new String[]{"a1a2", "a1b1", "a4a5", "a4b4", "d1c1", "d2d3", "d2c2", "d2e2", "e1e2", "f1f2", "g1g2"},
                    new String[]{"b6b5", "b6a6", "b6c6", "c7c6", "c7b7", "c7d7", "d6d5", "d6c6", "d6e6", "f6f5", "f6e6", "f6g6", "f7e7", "f7g7"},
                    new String[]{"a1a2", "a1b1", "a5a6", "a5b5", "c3c4", "c3b3", "c3d3", "d2d3", "d2c2", "d2e2", "e1e2", "e1d1", "f1f2", "f1g1", "g2g3", "g2f2"},
                    new String[]{"d5d4", "d5c5", "d5e5", "d6c6", "e6e5", "e6f6", "f7f6", "f7e7", "f7g7"},
                    new String[]{"a1a2", "a1b1", "a5a6", "a5b5", "c2c3", "c2b2", "c2d2", "d4d5", "d4c4", "d4e4", "e1e2", "e1d1", "e1f1", "f2f3", "f2e2", "f2g2", "g3g4", "g3f3"},
                    new String[]{"e6e5", "e6d6", "e7d7", "e7f7", "f5f4", "f5e5", "f5g5", "f6g6"},
                    new String[]{"a2a3", "a2b2", "a5a6", "a5b5", "d2d3", "d2c2", "d2e2", "d4d5", "d4c4", "d4e4", "e1e2", "e1d1", "e1f1", "f2e2", "f2g2", "f3f4", "f3e3", "f3g3"},
                    new String[]{"d5d4", "d5c5", "d5e5", "d7d6", "d7c7", "d7e7", "e6e5", "e6d6", "f6f5", "f6g6"},
                    new String[]{"a3a4", "a3b3", "a6a7", "a6b6", "d2d3", "d2c2", "d2e2", "e1e2", "e1d1", "e1f1", "e4e5", "e4d4", "e4f4", "f2e2", "f2g2", "f3f4", "f3e3", "f3g3"},
                    new String[]{"d5d4", "d5c5", "d5e5", "f7f6", "f7e7", "f7g7", "g5g4", "g5f5"}
            };

            /**
             * Checks getLegalSteps returns *exactly* the correct set of steps
             * available, for the Contra variant.
             *
             * The steps in the sets will be either tipping steps or jumping
             * steps.
             * @author Andrew
             */
            @Test
            @DisplayName("Tipping and Jumping Step Test - Contra")
            public void contraTipJumpTest() {
                for (int i = 0; i < contraStates.length; i++) {
                    Set<Step> expected = new HashSet<>();
                    for (int j = 0; j < contraSteps[i].length; j++) {
                        expected.add(new Step(contraSteps[i][j]));
                    }
                    Set<Step> actual = new State(contraStates[i]).getLegalSteps();

                    assertEquals(expected, actual, errorMsg(contraStates[i]));
                }
            }

            /**
             * Checks that the 'end move' step is the only step available once
             * a first step has been made (unlike the Pur variant that allows
             * chains of jumping steps).
             * @author Andrew
             */
            @Test
            @DisplayName("End Move Test - Contra")
            public void contraEndMoveTest() {
                for (String contraState : contraStates) {
                    Set<Step> expected = new HashSet<>();
                    Step endMove = new Step();
                    expected.add(endMove);
                    State state = new State(contraState);
                    state.applyStep(state.firstLegalStep());
                    Set<Step> actual = state.getLegalSteps();
                    assertEquals(expected, actual, errorMsg(state.toEncoding()));
                }
            }
        }
    }

    @Test
    public void gameOverAndResultsTest() {
        // TODO
        // Covered by isGameOverPurTest and isGameOverContraTest.
    }

    @Test
    public void scoreTest() {
        // TODO
        // Covered by isGameOverPurTest.
    }

    /**
     * Test of toEncoding().
     * @author Andrew
     */
    @Test
    public void toEncodingTest() {
        for (String state : encodingTestStates) {
            assertEquals(state, new State(state).toEncoding());
        }
    }

    // Copied and aggregated from tests provided.
    public String[] encodingTestStates = {
            "PWa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7",
            "pWa1Wb1Wc1We1Wf1Wg1Ld2va7vb7vc7vd7ve7vf7vg7",
            "PWa1Wb1Wc1We1Wf1Wg1Ld2if6va7vb7vc7vd7ve7vg7",
            "pWa1Wb1Wc1Wf1Wg1Lc2Ld2if6va7vb7vc7vd7ve7vg7",
            "PWa1Wb1Wc1Wf1Wg1Lc2Ld2id6if6va7vb7vc7ve7vg7",
            "pWa1Wb1Wc1Wf1Wg1Ld2Bc3id6if6va7vb7vc7ve7vg7",
            "PWa1Wb1Wc1Wf1Wg1Ld2Bc3vf5id6if6va7vc7ve7vg7",
            "pWa1Wb1Wf1Wg1Ld2Le2Bc3vf5id6if6va7vc7ve7vg7",
            "PWa1Wb1Wf1Wg1Ld2Le2Bc3vf5id6if6va7ve7ff7vg7",
            "pWb1Wc1Wf1Wg1Ld2Le2Bc3vf5id6if6va7ve7ff7vg7",
            "PWb1Wc1Wf1Wg1Ld2Le2Bc3if4id6if6va7ve7ff7vg7",
            "pWb1Wc1Wf1Wg1Le2Bc3Bd3if4id6if6va7ve7ff7vg7",
            "PWb1Wc1Wf1Wg1Le2Bc3Bd3ff3if4id6if6va7ve7vg7",
            "pWb1Wc1Ge1Wg1Le2Bc3Bd3ff3if4id6if6va7ve7vg7",
            "PWb1Wc1Ge1Wg1Le2Bc3Bd3ff3if4cd5if6va7ve7vg7",
            "pWb1Ge1Wg1Le2Bc3Bd3ff3Lc4if4cd5if6va7ve7vg7",
            "PWb1Ge1Wg1Le2Bc3Bd3ff3Lc4qe4cd5if6va7ve7vg7",
            "pWb1Ge1Wg1Le2Bc3ff3Rg3Lc4qe4cd5if6va7ve7vg7",
            "PWb1Ge1Wg1Le2Bc3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "pWb1Ge1Wg1Le2Fb3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "PWb1Ge1Wg1Le2Fb3ff3Rg3Lc4qe4pf4if6va7ve7vg7",
            "pSc1Ge1Wg1Le2Fb3ff3Rg3Lc4qe4pf4if6va7ve7vg7",
            "PSc1Ge1Wg1Le2Fb3ff3Rg3Lc4qe4hg4if6va7ve7vg7",
            "pSc1Ge1Wg1Le2Va3ff3Rg3Lc4qe4hg4if6va7ve7vg7",
            "PSc1Ge1Wg1Le2Va3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "pSc1Wg1Le2Va3Ge3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "PSc1Wg1pd2Le2Va3Ge3ff3Rg3Lc4qe4if6va7ve7vg7",
            "pWg1Kc2pd2Le2Va3Ge3ff3Rg3Lc4qe4if6va7ve7vg7",
            "PWg1Kc2pd2Le2Va3Ge3ff3Rg3Lc4qe4if6ig6va7vg7",
            "pWg1Kc2pd2Le2Ge3ff3Rg3Pa4Lc4qe4if6ig6va7vg7",
            "PWg1Kc2pd2Le2Ge3ff3Rg3Pa4Lc4qe4rf5if6ig6va7",
            "pWg1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5rf5if6ig6va7",
            "PWg1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5rf5ie6if6va7",
            "pGf1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5rf5ie6if6va7",
            "PGf1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5ce5rf5if6va7",
            "pGf1Kc2pd2Ge3ff3Rg3Lc4Td4qe4Ca5ce5rf5if6va7",
            "PGf1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Ca5ce5rf5if6",
            "pCe1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Ca5ce5rf5if6",
            "PCe1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Ca5rf5cg5if6",
            "pCe1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Gb5rf5cg5if6",
            "PCe1Kc2pd2fd3Ge3Rg3ia4Lc4Td4qe4Gb5rf5cg5if6",
            "pCe1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4Gb5rf5cg5if6",
            "PCe1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4Gb5be5cg5if6",
            "pCe1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4be5cg5Jb6if6",
            "PCe1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4sd5be5Jb6if6",
            "pCe1Oa2pd2fd3Ge3Rg3ia4Lc4Td4qe4sd5be5Jb6if6",
            "PCe1Oa2qc2pd2fd3Ge3Rg3ia4Lc4Td4sd5be5Jb6if6",
            "pCe1Oa2qc2pd2fd3Rg3ia4Lc4Td4Je4sd5be5Jb6if6",
            "Pac1Ce1Oa2pd2fd3Rg3ia4Lc4Td4Je4sd5be5Jb6if6",
            "pac1Ce1Oa2pd2fd3ia4Lc4Td4Je4Og4sd5be5Jb6if6",
            "Pfb1ac1Ce1Oa2pd2ia4Lc4Td4Je4Og4sd5be5Jb6if6",
            "pfb1ac1Ce1Oa2pd2ia4Lc4Td4Je4Og4sd5be5Aa6if6",
            "Pfb1ac1Ce1Oa2pd2be3ia4Lc4Td4Je4Og4sd5Aa6if6",
            "pfb1ac1Oa2Ic2pd2be3ia4Lc4Td4Je4Og4sd5Aa6if6",
            "Pfb1ac1sd1Oa2Ic2pd2be3ia4Lc4Td4Je4Og4Aa6if6",
            "pfb1ac1sd1Oa2Ic2pd2be3ia4Lc4Td4Og4Re5Aa6if6",
            "Pfb1sd1ae1Oa2Ic2pd2be3ia4Lc4Td4Og4Re5Aa6if6",
            "pfb1sd1ae1Oa2Ic2pd2be3ia4Td4Og4Re5Aa6Le6if6",
            "Pfb1sd1ae1Oa2Ic2pd2be3ia4Td4Og4cd5Re5Aa6Le6",
            "pfb1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Le6",
            "Pva1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Le6",
            "pva1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Hd6",
            "Pva1sd1ae1Oa2pd2Ie2be3eb4Td4Og4cd5Re5Aa6Hd6",
            "pva1sd1ae1Oa2pd2Ie2be3eb4Td4Og4cd5Re5Aa6Ad7",
            "Pva1sd1ae1Oa2pd2Ie2be3cf3eb4Td4Og4Re5Aa6Ad7",
            "pva1sd1ae1Oa2pd2Ie2be3cf3eb4Td4Og4Re5Jb6Ad7",
            "Pva1sd1ae1Oa2pd2Ie2be3cf3mc4Td4Og4Re5Jb6Ad7",
            "pva1sd1ae1Oa2pd2Ie2be3cf3mc4Td4Re5Gg5Jb6Ad7",
            "Pva1wc1ae1Oa2pd2Ie2be3cf3mc4Td4Re5Gg5Jb6Ad7",
            "pva1wc1ae1Oa2pd2Ie2be3cf3mc4Pe4Re5Gg5Jb6Ad7",
            "Pwc1fd1ae1Oa2pd2Ie2be3cf3mc4Pe4Re5Gg5Jb6Ad7",
            "pwc1fd1ae1Oa2pd2Ie2be3cf3mc4Pe4Re5Gg5Jb6Je7",
            "Pwc1fd1ae1Oa2pd2Ie2qf2be3cf3Pe4Re5Gg5Jb6Je7",
            "pwc1fd1ae1Oa2pd2Ie2qf2be3cf3Pe4Gg5Jb6Oe6Je7",
            "Pwc1fd1ae1af1Oa2pd2Ie2be3cf3Pe4Gg5Jb6Oe6Je7",
            "pwc1fd1ae1af1Oa2pd2be3cf3Ed4Pe4Gg5Jb6Oe6Je7",
            "Pwc1fd1ae1af1Oa2pd2fd3cf3Ed4Pe4Gg5Jb6Oe6Je7",
            "pwc1fd1ae1af1Oa2pd2fd3cf3Ed4Hf4Gg5Jb6Oe6Je7",
            "Pwc1fd1af1ag1Oa2pd2fd3cf3Ed4Hf4Gg5Jb6Oe6Je7",
            "pwc1fd1af1ag1Oa2pd2fd3cf3Ed4Hf4Gg5Jb6Dd6Je7",
            "Pwc1fd1af1ag1Oa2pd2pf2fd3Ed4Hf4Gg5Jb6Dd6Je7",
            "pwc1fd1af1ag1Oa2pd2pf2fd3Ed4Hf4Cf5Jb6Dd6Je7",
            "Pwc1be1af1ag1Oa2pd2pf2fd3Ed4Hf4Cf5Jb6Dd6Je7",
            "pwc1be1af1ag1Oa2pd2pf2fd3Pc4Ed4Cf5Jb6Dd6Je7",
            "Pgb1be1af1ag1Oa2pd2pf2fd3Pc4Ed4Cf5Jb6Dd6Je7",
            "pgb1be1af1ag1Oa2pd2pf2fd3Pc4Ed4Cf5Dd6Ue6Je7",
            "Pgb1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Cf5Dd6Ue6Je7",
            "pgb1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Gg5Dd6Ue6Je7",
            "Pca1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Gg5Dd6Ue6Je7",
            "pca1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Gg5Ue6Je7Ef7",
            "Pca1be1af1ag1Oa2pd2te2fd3Pc4Ed4Gg5Ue6Je7Ef7",
            "pca1be1af1ag1Oa2pd2te2fd3Pc4Ed4Gg5Nf6Je7Ef7",
            "Pca1be1af1ag1Oa2te2pf2fd3Pc4Ed4Gg5Nf6Je7Ef7",
            "pca1be1af1ag1Oa2te2pf2fd3Pc4Ed4Gg5Nf6Ef7Jg7",
            "Pca1ad1be1ag1Oa2te2pf2fd3Pc4Ed4Gg5Nf6Ef7Jg7",
            "pca1ad1be1ag1Oa2te2pf2fd3Pc4Ed4Gg5Ag6Ef7Jg7",
            "Pca1ad1be1ag1Oa2te2pf2be3Pc4Ed4Gg5Ag6Ef7Jg7",
            "pca1ad1be1ag1Oa2te2pf2be3Pc4Ed4Gg5Ag6Je7Ef7",
            "Pca1be1af1ag1Oa2te2pf2be3Pc4Ed4Gg5Ag6Je7Ef7",
            "pca1be1af1ag1Oa2te2pf2be3Ed4Pe4Gg5Ag6Je7Ef7",
            "Pca1be1af1ag1Oa2te2pf2rf3Ed4Pe4Gg5Ag6Je7Ef7",
            "pca1be1af1ag1Oa2te2pf2rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "Pca1be1af1ag1Oa2ld2pf2rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "pca1be1af1ag1ld2pf2Ga3rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "Pca1be1af1ag1ld2te2Ga3rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "pca1be1af1ag1ld2te2Ga3rf3Pe4Uf5Gg5Ag6Je7Ef7",
            "Pca1be1af1ag1ld2pf2Ga3rf3Pe4Uf5Gg5Ag6Je7Ef7",
            "pca1be1af1ag1ld2pf2Ga3rf3Pe4Ge5Uf5Ag6Je7Ef7",
            "Pca1be1af1ag1te2pf2Ga3rf3Pe4Ge5Uf5Ag6Je7Ef7",
            "pca1be1af1ag1te2pf2Ga3rf3Pe4Ge5Tf6Ag6Je7Ef7",
            "Pca1be1af1ag1te2pf2Ga3vg3Pe4Ge5Tf6Ag6Je7Ef7",
            "pca1be1af1ag1te2pf2Ga3vg3Ge5Pe6Tf6Ag6Je7Ef7",
            "Pca1be1af1ag1ld2pf2Ga3vg3Ge5Pe6Tf6Ag6Je7Ef7",
            "pca1be1af1ag1ld2pf2Ga3vg3Wf5Pe6Tf6Ag6Je7Ef7",
            "Pca1be1af1ag1ld2hg2Ga3vg3Wf5Pe6Tf6Ag6Je7Ef7",
            "pca1be1af1ag1ld2hg2Ga3vg3Wf5Pe6Tf6Je7Ef7Qg7",
            "Pca1wd1be1af1ag1hg2Ga3vg3Wf5Pe6Tf6Je7Ef7Qg7",
            "pca1wd1be1af1ag1hg2Ga3vg3Wf5Pe6Tf6Ed7Je7Qg7",
            "Pca1gc1be1af1ag1hg2Ga3vg3Wf5Pe6Tf6Ed7Je7Qg7",
            "pca1gc1be1af1ag1hg2Ga3vg3Ge5Pe6Tf6Ed7Je7Qg7",
            "Pca1gc1fd1af1ag1hg2Ga3vg3Ge5Pe6Tf6Ed7Je7Qg7",
            "pca1gc1fd1af1ag1hg2Ga3vg3Cd5Pe6Tf6Ed7Je7Qg7",
            "Pca1gc1fd1ae1af1hg2Ga3vg3Cd5Pe6Tf6Ed7Je7Qg7",
            "pca1gc1fd1ae1af1hg2Ga3vg3Cd5Pe6Tf6Je7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1hg2Ga3Cd5Pe6Tf6Je7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1hg2Ga3Cd5Tf6Pg6Je7Ef7Qg7",
            "Pca1cb1fd1ae1af1vg1hg2Ga3Cd5Tf6Pg6Je7Ef7Qg7",
            "pca1cb1fd1ae1af1vg1hg2Ga3Sc5Tf6Pg6Je7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1hg2Ga3Sc5Tf6Pg6Je7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1hg2Ga3Sc5Le6Pg6Je7Ef7Qg7",
            "Pgb1gc1fd1ae1af1vg1hg2Ga3Sc5Le6Pg6Je7Ef7Qg7",
            "pgb1gc1fd1ae1af1vg1hg2Ga3Sc5Td6Le6Je7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1hg2Ga3Sc5Td6Le6Je7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1hg2Ga3Sc5Le6Dd7Je7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1pf2Ga3Sc5Le6Dd7Je7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1pf2Ga3Kc6Le6Dd7Je7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1hg2Ga3Kc6Le6Dd7Je7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1hg2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "Pgb1gc1fd1ae1af1vg1hg2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "pgb1gc1fd1ae1af1vg1hg2Wb3Kc6Le6Jc7Dd7Ef7Qg7",
            "Pgb1gc1fd1ae1af1vg1pf2Wb3Kc6Le6Jc7Dd7Ef7Qg7",
            "pgb1gc1fd1ae1af1vg1pf2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1pf2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1pf2Lb4Kc6Le6Dd7Je7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1te2Lb4Kc6Le6Dd7Je7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1te2Lb4Kc6Le6Jc7Dd7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1pf2Lb4Kc6Le6Jc7Dd7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1pf2Lb4Le6Df6Jc7Dd7Ef7Qg7",
            "Pca1gc1fd1ae1af1vg1hg2Lb4Le6Df6Jc7Dd7Ef7Qg7",
            "pca1gc1fd1ae1af1vg1hg2Lb4Le6Og6Jc7Dd7Ef7Qg7",
            "Pca1cb1fd1ae1af1vg1hg2Lb4Le6Og6Jc7Dd7Ef7Qg7",
            "pca1cb1fd1ae1af1vg1hg2Lb4Tf6Og6Jc7Dd7Ef7Qg7",
            "Pca1cb1fd1ae1af1vg1pf2Lb4Tf6Og6Jc7Dd7Ef7Qg7",
            "pca1cb1fd1ae1af1vg1pf2Lb4Tf6Og6Jc7Dd7Ie7Qg7",
            "Pca1cb1vc1ae1af1vg1pf2Lb4Tf6Og6Jc7Dd7Ie7Qg7",
            "pca1cb1vc1ae1af1vg1pf2Lb4Oe6Tf6Jc7Dd7Ie7Qg7",
            "Pca1cb1vc1ad1ae1vg1pf2Lb4Oe6Tf6Jc7Dd7Ie7Qg7",
            "pca1cb1vc1ad1ae1vg1pf2Tc4Oe6Tf6Jc7Dd7Ie7Qg7",
            "Pca1cb1vc1ad1ae1vg1hg2Tc4Oe6Tf6Jc7Dd7Ie7Qg7",
            "pca1cb1vc1ad1ae1vg1hg2Tc4Oe6Tf6Jc7Dd7Ie7Mf7",
            "Pca1cb1vc1ad1ae1rf1hg2Tc4Oe6Tf6Jc7Dd7Ie7Mf7",
            "pca1cb1vc1ad1ae1rf1hg2Tc4Oe6Tf6Db7Jc7Ie7Mf7",
            "Pca1cb1vc1ad1ae1rf1xg1Tc4Oe6Tf6Db7Jc7Ie7Mf7",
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
            "Pgb1vc1cd1rf1pg1ea2gg2Ka6Oa7Wb7Vc7Ud7Ce7Bf7",
            "cWa1Wc1Wd1We1Wf1Wg1Lb2va7vb7vc7vd7ve7vf7vg7",
            "CWa1Wc1Wd1We1Wf1Wg1Lb2ie6va7vb7vc7vd7vf7vg7",
            "cWc1Wd1We1Wf1Wg1La2Lb2ie6va7vb7vc7vd7vf7vg7",
            "CWc1Wd1We1Wf1Wg1La2Lb2ib6ie6va7vc7vd7vf7vg7",
            "cWc1Wd1We1Wf1La2Lb2Lg2ib6ie6va7vc7vd7vf7vg7",
            "CWc1Wd1We1Wf1La2Lb2Lg2ib6ie6va7rb7vd7vf7vg7",
            "cWc1We1Wf1La2Lb2Ld2Lg2ib6ie6va7rb7vd7vf7vg7",
            "CWc1We1Wf1La2Lb2Ld2Lg2ec6ie6va7rb7vd7vf7vg7",
            "cWc1We1Wf1La2Lb2Ld2Hf2ec6ie6va7rb7vd7vf7vg7",
            "CWc1We1Wf1La2Lb2Ld2Hf2ec6ef6va7rb7vd7vf7vg7",
            "cWc1We1Wf1Lb2Ld2Hf2Ba3ec6ef6va7rb7vd7vf7vg7",
            "CWc1We1Wf1Lb2Ld2Hf2Ba3ia6ec6ef6rb7vd7vf7vg7",
            "cSd1We1Wf1Lb2Ld2Hf2Ba3ia6ec6ef6rb7vd7vf7vg7",
            "CSd1We1Wf1Lb2Ld2Hf2Ba3ia6ec6ef6rb7vd7re7vg7",
            "cSd1We1Wf1Lb2Hc2Hf2Ba3ia6ec6ef6rb7vd7re7vg7",
            "CSd1We1Wf1Lb2Hc2Hf2Ba3ia6ec6ef6ba7vd7re7vg7",
            "cSd1We1Wf1Ha2Hc2Hf2Ba3ia6ec6ef6ba7vd7re7vg7",
            "CSd1We1Wf1Ha2Hc2Hf2Ba3ia6ec6mg6ba7vd7re7vg7",
            "cWe1Wf1Ha2Hc2Kd2Hf2Ba3ia6ec6mg6ba7vd7re7vg7",
            "CWe1Wf1Ha2Hc2Kd2Hf2Ba3ca5ec6mg6ba7vd7re7vg7",
            "cWe1Wf1Ha2Hc2Kd2Hf2Rb3ca5ec6mg6ba7vd7re7vg7",
            "CWe1Wf1Ha2Hc2Kd2Hf2Rb3ca5bg5ec6ba7vd7re7vg7",
            "cWe1Wf1Ha2Hc2Kd2Pe2Rb3ca5bg5ec6ba7vd7re7vg7",
            "CWe1Wf1Ha2Hc2Kd2Pe2Rb3ca5ff5ec6ba7vd7re7vg7",
            "cWe1Wf1Ha2Pb2Kd2Pe2Rb3ca5ff5ec6ba7vd7re7vg7",
            "CWe1Wf1Ha2Pb2Kd2Pe2Rb3ca5ff5ec6ba7vd7vf7vg7",
            "cWe1Wf1Ha2Pb2Kd2Pe2Ob4ca5ff5ec6ba7vd7vf7vg7",
            "CWe1Wf1Ha2Pb2Kd2Pe2Ob4ff5ec6ba7vd7vf7vg7",
            "cWe1Sg1Ha2Pb2Kd2Pe2Ob4ff5ec6ba7vd7vf7vg7",
            "CWe1Sg1Ha2Pb2Kd2Pe2Ob4kf4ec6ba7vd7vf7vg7",
            "cWa1Wb1Wc1Wd1We1Wf1Lg2va7vb7vc7vd7ve7vf7vg7",
            "CWa1Wb1Wc1Wd1We1Wf1Lg2ic6va7vb7vd7ve7vf7vg7",
            "cWa1Wb1Wc1Wd1We1Sg1Lg2ic6va7vb7vd7ve7vf7vg7",
            "CWa1Wb1Wc1Wd1We1Sg1Lg2qb6va7vb7vd7ve7vf7vg7",
            "cWa1Wb1Wc1We1Sg1Ld2Lg2qb6va7vb7vd7ve7vf7vg7",
            "CWa1Wb1Wc1We1Sg1Ld2Lg2qb6va7vb7rc7ve7vf7vg7",
            "cWa1Wb1Wc1We1Sg1Te2Lg2qb6va7vb7rc7ve7vf7vg7",
            "CWa1Wb1Wc1We1Sg1Te2Lg2qb6va7vb7vd7ve7vf7vg7",
            "cWa1Wb1Wc1We1Sg1Te2Hf2qb6va7vb7vd7ve7vf7vg7",
            "CWa1Wb1Wc1We1Sg1Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "cWa1Wc1We1Sg1Lb2Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "CWa1Wc1We1Sg1Lb2Te2Hf2ic6va7vb7rc7ve7vf7vg7",
            "cWa1Wc1We1Sg1Ha2Te2Hf2ic6va7vb7rc7ve7vf7vg7",
            "CWa1Wc1We1Sg1Ha2Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "cWa1Wc1We1Sg1Lb2Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "CWa1Wc1We1Sg1Lb2Te2Hf2qb6jc6va7vb7ve7vf7vg7",
            "cWa1Wc1We1Sg1Tc2Te2Hf2qb6jc6va7vb7ve7vf7vg7",
            "CWa1Wc1We1Sg1Tc2Te2Hf2gc5qb6va7vb7ve7vf7vg7",
            "cWa1Wc1We1Sg1Te2Hf2Dc3gc5qb6va7vb7ve7vf7vg7",
            "CWa1Wc1We1Sg1Te2Hf2Dc3gc5qb6va7fc7ve7vf7vg7",
            "cWa1Wc1Gd1Sg1Te2Hf2Dc3gc5qb6va7fc7ve7vf7vg7",
            "CWa1Wc1Gd1Sg1Te2Hf2Dc3gc5qb6va7vb7ve7vf7vg7",
            "cWa1Wc1Sg1Jd2Te2Hf2Dc3gc5qb6va7vb7ve7vf7vg7",
            "CWa1Wc1Sg1Jd2Te2Hf2Dc3gc5qb6ig6va7vb7ve7vf7",
            "cWa1Gb1Sg1Jd2Te2Hf2Dc3gc5qb6ig6va7vb7ve7vf7",
            "CWa1Gb1Sg1Jd2Te2Hf2Dc3gc5qb6ig6va7fc7ve7vf7",
            "cWa1Gb1Sg1Jd2Te2Dc3Af3gc5qb6ig6va7fc7ve7vf7",
            "CWa1Gb1Sg1Jd2Te2Dc3Af3gc5qb6ig6va7bd7ve7vf7",
            "cWa1Gb1Sg1Ac2Te2Dc3Af3gc5qb6ig6va7bd7ve7vf7",
            "CWa1Gb1Sg1Ac2Te2Dc3Af3gc5qb6ig6fb7bd7ve7vf7",
            "cGb1Sg1La2Ac2Te2Dc3Af3gc5qb6ig6fb7bd7ve7vf7",
            "CGb1Sg1La2Ac2Te2Dc3Af3gc5qb6ig6bc7bd7ve7vf7",
            "cGb1Sg1La2Ac2Te2Dc3Jg3gc5qb6ig6bc7bd7ve7vf7",
            "CGb1Sg1La2Ac2Te2Dc3Jg3gc5cg5qb6bc7bd7ve7vf7",
            "cGb1Sg1La2Ac2Te2Jg3Ec4gc5cg5qb6bc7bd7ve7vf7",
            "CGb1Sg1La2Ac2Te2Ec4pg4gc5qb6bc7bd7ve7vf7",
            "cGb1Sg1La2Ac2Te2Ib4pg4gc5qb6bc7bd7ve7vf7",
            "CGb1Sg1La2Ac2Te2Ib4pg4wd5qb6bc7bd7ve7vf7",
            "cGb1Sg1La2Ac2Te2Ec4pg4wd5qb6bc7bd7ve7vf7",
            "CGb1Sg1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7vf7",
            "cGb1Sg1La2Ac2Te2Md4pg4se5qb6bc7bd7ve7vf7",
            "CGb1Sg1La2Ac2Te2Md4pg4se5qb6bc7bd7ve7fg7",
            "cGb1Sg1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7fg7",
            "CGb1Sg1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7vf7",
            "cGb1Wf1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7vf7",
            "CGb1Wf1La2Ac2Te2Ec4pg4se5qb6ie6bc7bd7vf7",
            "cCa1Wf1La2Ac2Te2Ec4pg4se5qb6ie6bc7bd7vf7",
            "CCa1Wf1La2Ac2Te2Ec4pg4se5qb6ie6fb7bd7vf7",
            "cCa1La2Ac2Te2Lf2Ec4pg4se5qb6ie6fb7bd7vf7",
            "CCa1La2Ac2Te2Lf2Ec4pg4se5qb6ie6va7bd7vf7",
            "cCa1La2Ac2Te2Lf2pg4Uc5se5qb6ie6va7bd7vf7",
            "CCa1La2Ac2Te2Lf2ne4pg4Uc5qb6ie6va7bd7vf7",
            "cCa1La2Jd2Te2Lf2ne4pg4Uc5qb6ie6va7bd7vf7"
    };
}
