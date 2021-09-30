package comp1140.ass2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

//TODO Board Testing (Zack/Andrew)
@Timeout(value = 1000, unit = MILLISECONDS)
public class BoardTest {

    /**
     * Test for toEncoding()
     * @author Andrew
     */
    @Test
    public void encodingTest() {
        for (String board : boards) {
            assertEquals(board, new Board(board).toEncoding());
        }
    }

    /**
     * Tests all the cases where attempting to make a step should fail.
     * @author Zack
     */
    @Test
    public void illegalStepTest() {

        Board board = Board.initialBoard();

        // Test trying to apply an END step
        Step step0 = new Step();
        assertThrows(IllegalArgumentException.class, () -> board.makeStep(step0));

        // Test tip step where no die is at the starting location
        Step step1 = new Step(new Location(1, 1), Direction.SOUTH, Step.StepType.TIP);
        assertThrows(IllegalArgumentException.class, () -> board.makeStep(step1));

        // Test jump step where no die is at the starting location
        Step step2 = new Step(new Location(1, 2), Direction.SOUTH, Step.StepType.JUMP);
        assertThrows(IllegalArgumentException.class, () -> board.makeStep(step2));

        // Test tip step where there is a die at the ending location
        Step step3 = new Step(new Location(0, 0), Direction.EAST, Step.StepType.TIP);
        assertThrows(IllegalArgumentException.class, () -> board.makeStep(step3));

        // Test jump step where no die is at the starting location
        Step step4 = new Step(new Location(0, 0), Direction.EAST, Step.StepType.JUMP);
        assertThrows(IllegalArgumentException.class, () -> board.makeStep(step4));

        // Test jump step where there is no die to jump over
        Step step5 = new Step(new Location(0, 0), Direction.NORTH, Step.StepType.JUMP);
        assertThrows(IllegalArgumentException.class, () -> board.makeStep(step5));

        // Note that there are other illegal cases, such a where a test goes
        // off the board, but these are handled by other methods.

    }

    /**
     * Tests a variety of cases of making a tip step.
     *
     * To test as many cases as possible, I have made sure that I test at least
     * the following cases:
     * - A step in each of the 4 cardinal directions.
     * - A step that result in each of the 6 values of a die facing up.
     * - A step that travels along the edge of the board.
     * - Multiple of the same direction in a row.
     *
     * Finally, I do a simple step that tests the die of the other player as
     * well. This also means I have tested a step that originates from every
     * edge of the board, which makes sure that all these valid cases can be
     * stepped from effectively.
     * @author Zack
     */
    @Test
    public void makeTipStepTest() {

        Board board = Board.initialBoard();
        Die testDie = board.getPieceAt(new Location(1, 0));

        Direction[] dirSequence = {
                Direction.NORTH, Direction.WEST, Direction.NORTH,
                Direction.NORTH, Direction.NORTH, Direction.EAST,
                Direction.EAST, Direction.EAST, Direction.SOUTH
        };
        Location[] locSequence = {
                new Location(1, 0), new Location(1, 1),
                new Location(0, 1), new Location(0, 2),
                new Location(0, 3), new Location(0, 4),
                new Location(1, 4), new Location(2, 4),
                new Location(3, 4), new Location(3, 3)
        };
        int[] valSequence = { 3, 2, 1, 5, 6, 3, 1, 4, 5 };

        for (int i = 0; i < dirSequence.length; i++) {
            Step step = new Step(locSequence[i], dirSequence[i], Step.StepType.TIP);
            board.makeStep(step);
            assertNull(board.getPieceAt(locSequence[i]));
            assertSame(testDie, board.getPieceAt(locSequence[i+1]));
            assertEquals(valSequence[i], testDie.getValueAt(Direction.UP));
        }

        Die blackDie = board.getPieceAt(new Location(6, 6));
        Step step = new Step(new Location(6, 6), Direction.SOUTH, Step.StepType.TIP);
        board.makeStep(step);
        assertNull(board.getPieceAt(new Location(6, 6)));
        assertSame(blackDie, board.getPieceAt(new Location(6, 5)));
        assertEquals(3, blackDie.getValueAt(Direction.UP));

    }

    /**
     * Tests a variety of cases of making a jump step.
     *
     * To test as many cases as possible, I have made sure that I test at least
     * the following cases:
     * - A step in each of the 4 cardinal directions.
     * - A step that travels along the edge of every edge of the board.
     * - A step from a die of each colour.
     *
     * To set up some of the jump steps, I do tip steps to put the dice in
     * correct locations. This means that this test may fail if the makeStep
     * logic is flawed for TIP steps.
     * @author Zack
     */
    @Test
    public void makeJumpStepTest() {

        // Set up the board
        Board board = Board.initialBoard();
        Step setupStep1 = new Step(new Location(0, 0), Direction.NORTH, Step.StepType.TIP);
        Step setupStep2 = new Step(new Location(6, 6), Direction.SOUTH, Step.StepType.TIP);
        board.makeStep(setupStep1);
        board.makeStep(setupStep2);

        // Test white die movement through the corner
        Die whiteDie = board.getPieceAt(new Location(2, 0));
        // Test westward step
        Step westStep = new Step(new Location(2, 0), Direction.WEST, Step.StepType.JUMP);
        board.makeStep(westStep);
        assertNull(board.getPieceAt(new Location(2, 0)));
        assertSame(whiteDie, board.getPieceAt(new Location(0, 0)));
        // Test northward step
        Step northStep = new Step(new Location(0, 0), Direction.NORTH, Step.StepType.JUMP);
        board.makeStep(northStep);
        assertNull(board.getPieceAt(new Location(0, 0)));
        assertSame(whiteDie, board.getPieceAt(new Location(0, 2)));

        // Test white die movement through the corner
        Die blackDie = board.getPieceAt(new Location(4, 6));
        // Test westward step
        Step eastStep = new Step(new Location(4, 6), Direction.EAST, Step.StepType.JUMP);
        board.makeStep(eastStep);
        assertNull(board.getPieceAt(new Location(4, 6)));
        assertSame(blackDie, board.getPieceAt(new Location(6, 6)));
        // Test northward step
        Step southStep = new Step(new Location(6, 6), Direction.SOUTH, Step.StepType.JUMP);
        board.makeStep(southStep);
        assertNull(board.getPieceAt(new Location(6, 6)));
        assertSame(blackDie, board.getPieceAt(new Location(6, 4)));

    }

    // Copied and aggregated from tests provided.
    public String[] boards = {
            "gb1be1af1ag1Oa2pd2pf2fd3Pc4Ed4Cf5Jb6Dd6Je7",
            "gb1be1af1ag1Oa2pd2pf2fd3Pc4Ed4Cf5Dd6Ue6Je7",
            "gb1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Cf5Dd6Ue6Je7",
            "gb1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Gg5Dd6Ue6Je7",
            "ca1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Gg5Dd6Ue6Je7",
            "ca1be1af1ag1Oa2tc2pd2fd3Pc4Ed4Gg5Ue6Je7Ef7",
            "ca1be1af1ag1Oa2pd2te2fd3Pc4Ed4Gg5Ue6Je7Ef7",
            "ca1be1af1ag1Oa2pd2te2fd3Pc4Ed4Gg5Nf6Je7Ef7",
            "ca1be1af1ag1Oa2te2pf2fd3Pc4Ed4Gg5Nf6Je7Ef7",
            "ca1be1af1ag1Oa2te2pf2fd3Pc4Ed4Gg5Nf6Ef7Jg7",
            "ca1ad1be1ag1Oa2te2pf2fd3Pc4Ed4Gg5Nf6Ef7Jg7",
            "ca1ad1be1ag1Oa2te2pf2fd3Pc4Ed4Gg5Ag6Ef7Jg7",
            "ca1ad1be1ag1Oa2te2pf2be3Pc4Ed4Gg5Ag6Ef7Jg7",
            "ca1ad1be1ag1Oa2te2pf2be3Pc4Ed4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1Oa2te2pf2be3Pc4Ed4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1Oa2te2pf2be3Ed4Pe4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1Oa2te2pf2rf3Ed4Pe4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1Oa2te2pf2rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1Oa2ld2pf2rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1ld2pf2Ga3rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1ld2te2Ga3rf3Pe4Ef4Gg5Ag6Je7Ef7",
            "ca1be1af1ag1ld2te2Ga3rf3Pe4Uf5Gg5Ag6Je7Ef7",
            "ca1be1af1ag1ld2pf2Ga3rf3Pe4Uf5Gg5Ag6Je7Ef7",
            "ca1be1af1ag1ld2pf2Ga3rf3Pe4Ge5Uf5Ag6Je7Ef7",
            "ca1be1af1ag1te2pf2Ga3rf3Pe4Ge5Uf5Ag6Je7Ef7",
            "ca1be1af1ag1te2pf2Ga3rf3Pe4Ge5Tf6Ag6Je7Ef7",
            "ca1be1af1ag1te2pf2Ga3vg3Pe4Ge5Tf6Ag6Je7Ef7",
            "ca1be1af1ag1te2pf2Ga3vg3Ge5Pe6Tf6Ag6Je7Ef7",
            "ca1be1af1ag1ld2pf2Ga3vg3Ge5Pe6Tf6Ag6Je7Ef7",
            "ca1be1af1ag1ld2pf2Ga3vg3Wf5Pe6Tf6Ag6Je7Ef7",
            "ca1be1af1ag1ld2hg2Ga3vg3Wf5Pe6Tf6Ag6Je7Ef7",
            "ca1be1af1ag1ld2hg2Ga3vg3Wf5Pe6Tf6Je7Ef7Qg7",
            "ca1wd1be1af1ag1hg2Ga3vg3Wf5Pe6Tf6Je7Ef7Qg7",
            "ca1wd1be1af1ag1hg2Ga3vg3Wf5Pe6Tf6Ed7Je7Qg7",
            "ca1gc1be1af1ag1hg2Ga3vg3Wf5Pe6Tf6Ed7Je7Qg7",
            "ca1gc1be1af1ag1hg2Ga3vg3Ge5Pe6Tf6Ed7Je7Qg7",
            "ca1gc1fd1af1ag1hg2Ga3vg3Ge5Pe6Tf6Ed7Je7Qg7",
            "ca1gc1fd1af1ag1hg2Ga3vg3Cd5Pe6Tf6Ed7Je7Qg7",
            "ca1gc1fd1ae1af1hg2Ga3vg3Cd5Pe6Tf6Ed7Je7Qg7",
            "ca1gc1fd1ae1af1hg2Ga3vg3Cd5Pe6Tf6Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Ga3Cd5Pe6Tf6Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Ga3Cd5Tf6Pg6Je7Ef7Qg7",
            "ca1cb1fd1ae1af1vg1hg2Ga3Cd5Tf6Pg6Je7Ef7Qg7",
            "ca1cb1fd1ae1af1vg1hg2Ga3Sc5Tf6Pg6Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Ga3Sc5Tf6Pg6Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Ga3Sc5Le6Pg6Je7Ef7Qg7",
            "gb1gc1fd1ae1af1vg1hg2Ga3Sc5Le6Pg6Je7Ef7Qg7",
            "gb1gc1fd1ae1af1vg1hg2Ga3Sc5Td6Le6Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Ga3Sc5Td6Le6Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Ga3Sc5Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1pf2Ga3Sc5Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1pf2Ga3Kc6Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Ga3Kc6Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "gb1gc1fd1ae1af1vg1hg2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "gb1gc1fd1ae1af1vg1hg2Wb3Kc6Le6Jc7Dd7Ef7Qg7",
            "gb1gc1fd1ae1af1vg1pf2Wb3Kc6Le6Jc7Dd7Ef7Qg7",
            "gb1gc1fd1ae1af1vg1pf2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1pf2Wb3Kc6Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1pf2Lb4Kc6Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1te2Lb4Kc6Le6Dd7Je7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1te2Lb4Kc6Le6Jc7Dd7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1pf2Lb4Kc6Le6Jc7Dd7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1pf2Lb4Le6Df6Jc7Dd7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Lb4Le6Df6Jc7Dd7Ef7Qg7",
            "ca1gc1fd1ae1af1vg1hg2Lb4Le6Og6Jc7Dd7Ef7Qg7",
            "ca1cb1fd1ae1af1vg1hg2Lb4Le6Og6Jc7Dd7Ef7Qg7",
            "ca1cb1fd1ae1af1vg1hg2Lb4Tf6Og6Jc7Dd7Ef7Qg7",
            "ca1cb1fd1ae1af1vg1pf2Lb4Tf6Og6Jc7Dd7Ef7Qg7",
            "ca1cb1fd1ae1af1vg1pf2Lb4Tf6Og6Jc7Dd7Ie7Qg7",
            "ca1cb1vc1ae1af1vg1pf2Lb4Tf6Og6Jc7Dd7Ie7Qg7",
            "ca1cb1vc1ae1af1vg1pf2Lb4Oe6Tf6Jc7Dd7Ie7Qg7",
            "ca1cb1vc1ad1ae1vg1pf2Lb4Oe6Tf6Jc7Dd7Ie7Qg7",
            "ca1cb1vc1ad1ae1vg1pf2Tc4Oe6Tf6Jc7Dd7Ie7Qg7",
            "ca1cb1vc1ad1ae1vg1hg2Tc4Oe6Tf6Jc7Dd7Ie7Qg7",
            "ca1cb1vc1ad1ae1vg1hg2Tc4Oe6Tf6Jc7Dd7Ie7Mf7",
            "ca1cb1vc1ad1ae1rf1hg2Tc4Oe6Tf6Jc7Dd7Ie7Mf7",
            "ca1cb1vc1ad1ae1rf1hg2Tc4Oe6Tf6Db7Jc7Ie7Mf7",
            "ca1cb1vc1ad1ae1rf1xg1Tc4Oe6Tf6Db7Jc7Ie7Mf7",
            "Wa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7",
            "Wb1Wc1Wg1La2Tb2Ld2Wd3ja4ia6ie6vc7vd7vf7vg7",
            "Wc1Se1La2Pc2Ld2Lg2ga3Gc3ia6ed6ie6vd7vf7vg7",
            "ga1Se1Tb2Ld2Lg2Gc3Pa4Jb4vf5eb6ic6ed6ef6vd7",
            "ga1Tb2Ld2cg3Pa4Jb4Mg4Cb5vd5vf5qb6ic6ed6Ga7",
            "wb1Tb2cg3Aa4Mb4jc4Mg4Cb5vf5qb6ic6ed6Ga7Gd7",
            "sc1ca3sf3Mb4jc4td4Qa5Cb5Oc5vf5Wg5qb6Ga7Gd7",
            "sc1ma2if2ca3gc3we3Qc4td4Qa5Cb5Oc5Hf6Wb7We7",
            "ba1wb1sf1if2ca3ub3gc3Qc4Cb5Hf6Oa7Fb7Sc7We7",
            "bc1sf1sg1qe2ca3gc3ud3Sa5Qc6Oa7Fb7Sc7We7Af7",
            "bc1we1sg1oc2od2if2ud3Cb5Ea6Oa7Fb7Sc7Gd7Ne7",
            "ba1gb1wf1db2qc2od2ud3Cb5Ea6Oa7Sc7Fd7Gf7Ng7",
            "ba1tb1wc1sg1da2mb2ud3Cb5Mb6Oa7Wb7Cc7Fd7Ng7",
            "ba1wc1td1wf1mb2od2ne3Sa5Id6Oa7Sc7Fd7Ce7Ng7",
            "ba1wc1ve1wf1pg1mb2jc3Ka6Oa7Fb7Sc7Vd7Ce7Ng7",
            "gb1rd1ve1wf1pg1mb2af3Ka6Oa7Fb7Sc7Sd7Uf7Rg7",
            "va1gb1rd1wf1pg1mb2gg2Ka6Oa7Wb7Fd7Ce7Uf7Rg7",
            "va1gb1rd1wf1pg1mb2cf2Ka6Oa7Wb7Vc7Ce7Uf7Rg7",
            "va1gb1bc1pe1sg1ea2gg2Oc6Oa7Wb7Vc7Sd7Uf7Rg7",
            "va1gb1td1rf1sg1ea2gg2Ka6Oa7Wb7Vc7Sd7Je7Rg7",
            "va1gb1cd1rf1pg1ea2gg2Ka6Oa7Wb7Vc7Ud7Bf7Cg7",
            "gb1vc1cd1rf1pg1ea2gg2Ka6Oa7Wb7Vc7Ud7Ce7Bf7",
            "Wa1Wc1Wd1We1Wf1Wg1Lb2va7vb7vc7vd7ve7vf7vg7",
            "Wa1Wc1Wd1We1Wf1Wg1Lb2ie6va7vb7vc7vd7vf7vg7",
            "Wc1Wd1We1Wf1Wg1La2Lb2ie6va7vb7vc7vd7vf7vg7",
            "Wc1Wd1We1Wf1Wg1La2Lb2ib6ie6va7vc7vd7vf7vg7",
            "Wc1Wd1We1Wf1La2Lb2Lg2ib6ie6va7vc7vd7vf7vg7",
            "Wc1Wd1We1Wf1La2Lb2Lg2ib6ie6va7rb7vd7vf7vg7",
            "Wc1We1Wf1La2Lb2Ld2Lg2ib6ie6va7rb7vd7vf7vg7",
            "Wc1We1Wf1La2Lb2Ld2Lg2ec6ie6va7rb7vd7vf7vg7",
            "Wc1We1Wf1La2Lb2Ld2Hf2ec6ie6va7rb7vd7vf7vg7",
            "Wa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7",
            "Wa1Wb1Wc1We1Wf1Wg1Ld2va7vb7vc7vd7ve7vf7vg7",
            "Wa1Wb1Wc1We1Wf1Wg1Ld2if6va7vb7vc7vd7ve7vg7",
            "Wa1Wb1Wc1Wf1Wg1Lc2Ld2if6va7vb7vc7vd7ve7vg7",
            "Wa1Wb1Wc1Wf1Wg1Lc2Ld2id6if6va7vb7vc7ve7vg7",
            "Wa1Wb1Wc1Wf1Wg1Ld2Bc3id6if6va7vb7vc7ve7vg7",
            "Wa1Wb1Wc1Wf1Wg1Ld2Bc3vf5id6if6va7vc7ve7vg7",
            "Wa1Wb1Wf1Wg1Ld2Le2Bc3vf5id6if6va7vc7ve7vg7",
            "Wa1Wb1Wf1Wg1Ld2Le2Bc3vf5id6if6va7ve7ff7vg7",
            "Wb1Wc1Wf1Wg1Ld2Le2Bc3vf5id6if6va7ve7ff7vg7",
            "Wb1Wc1Wf1Wg1Ld2Le2Bc3if4id6if6va7ve7ff7vg7",
            "Wb1Wc1Wf1Wg1Le2Bc3Bd3if4id6if6va7ve7ff7vg7",
            "Wb1Wc1Wf1Wg1Le2Bc3Bd3ff3if4id6if6va7ve7vg7",
            "Wb1Wc1Ge1Wg1Le2Bc3Bd3ff3if4id6if6va7ve7vg7",
            "Wb1Wc1Ge1Wg1Le2Bc3Bd3ff3if4cd5if6va7ve7vg7",
            "Wb1Ge1Wg1Le2Bc3Bd3ff3Lc4if4cd5if6va7ve7vg7",
            "Wb1Ge1Wg1Le2Bc3Bd3ff3Lc4qe4cd5if6va7ve7vg7",
            "Wb1Ge1Wg1Le2Bc3ff3Rg3Lc4qe4cd5if6va7ve7vg7",
            "Wb1Ge1Wg1Le2Bc3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "Wb1Ge1Wg1Le2Fb3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "Wb1Ge1Wg1Le2Fb3ff3Rg3Lc4qe4pf4if6va7ve7vg7",
            "Sc1Ge1Wg1Le2Fb3ff3Rg3Lc4qe4pf4if6va7ve7vg7",
            "Sc1Ge1Wg1Le2Fb3ff3Rg3Lc4qe4hg4if6va7ve7vg7",
            "Sc1Ge1Wg1Le2Va3ff3Rg3Lc4qe4hg4if6va7ve7vg7",
            "Sc1Ge1Wg1Le2Va3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "Sc1Wg1Le2Va3Ge3ff3Rg3Lc4pd4qe4if6va7ve7vg7",
            "Sc1Wg1pd2Le2Va3Ge3ff3Rg3Lc4qe4if6va7ve7vg7",
            "Wg1Kc2pd2Le2Va3Ge3ff3Rg3Lc4qe4if6va7ve7vg7",
            "Wg1Kc2pd2Le2Va3Ge3ff3Rg3Lc4qe4if6ig6va7vg7",
            "Wg1Kc2pd2Le2Ge3ff3Rg3Pa4Lc4qe4if6ig6va7vg7",
            "Wg1Kc2pd2Le2Ge3ff3Rg3Pa4Lc4qe4rf5if6ig6va7",
            "Wg1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5rf5if6ig6va7",
            "Wg1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5rf5ie6if6va7",
            "Gf1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5rf5ie6if6va7",
            "Gf1Kc2pd2Le2Ge3ff3Rg3Lc4qe4Ca5ce5rf5if6va7",
            "Gf1Kc2pd2Ge3ff3Rg3Lc4Td4qe4Ca5ce5rf5if6va7",
            "Gf1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Ca5ce5rf5if6",
            "Ce1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Ca5ce5rf5if6",
            "Ce1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Ca5rf5cg5if6",
            "Ce1Kc2pd2Ge3ff3Rg3ia4Lc4Td4qe4Gb5rf5cg5if6",
            "Ce1Kc2pd2fd3Ge3Rg3ia4Lc4Td4qe4Gb5rf5cg5if6",
            "Ce1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4Gb5rf5cg5if6",
            "Ce1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4Gb5be5cg5if6",
            "Ce1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4be5cg5Jb6if6",
            "Ce1Xb2pd2fd3Ge3Rg3ia4Lc4Td4qe4sd5be5Jb6if6",
            "Ce1Oa2pd2fd3Ge3Rg3ia4Lc4Td4qe4sd5be5Jb6if6",
            "Ce1Oa2qc2pd2fd3Ge3Rg3ia4Lc4Td4sd5be5Jb6if6",
            "Ce1Oa2qc2pd2fd3Rg3ia4Lc4Td4Je4sd5be5Jb6if6",
            "ac1Ce1Oa2pd2fd3Rg3ia4Lc4Td4Je4sd5be5Jb6if6",
            "ac1Ce1Oa2pd2fd3ia4Lc4Td4Je4Og4sd5be5Jb6if6",
            "fb1ac1Ce1Oa2pd2ia4Lc4Td4Je4Og4sd5be5Jb6if6",
            "fb1ac1Ce1Oa2pd2ia4Lc4Td4Je4Og4sd5be5Aa6if6",
            "fb1ac1Ce1Oa2pd2be3ia4Lc4Td4Je4Og4sd5Aa6if6",
            "fb1ac1Oa2Ic2pd2be3ia4Lc4Td4Je4Og4sd5Aa6if6",
            "fb1ac1sd1Oa2Ic2pd2be3ia4Lc4Td4Je4Og4Aa6if6",
            "fb1ac1sd1Oa2Ic2pd2be3ia4Lc4Td4Og4Re5Aa6if6",
            "fb1sd1ae1Oa2Ic2pd2be3ia4Lc4Td4Og4Re5Aa6if6",
            "fb1sd1ae1Oa2Ic2pd2be3ia4Td4Og4Re5Aa6Le6if6",
            "fb1sd1ae1Oa2Ic2pd2be3ia4Td4Og4cd5Re5Aa6Le6",
            "fb1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Le6",
            "va1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Le6",
            "va1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Hd6",
            "va1sd1ae1Oa2pd2Ie2be3eb4Td4Og4cd5Re5Aa6Hd6",
            "va1sd1ae1Oa2pd2Ie2be3eb4Td4Og4cd5Re5Aa6Ad7",
            "va1sd1ae1Oa2pd2Ie2be3cf3eb4Td4Og4Re5Aa6Ad7",
            "va1sd1ae1Oa2pd2Ie2be3cf3eb4Td4Og4Re5Jb6Ad7",
            "va1sd1ae1Oa2pd2Ie2be3cf3mc4Td4Og4Re5Jb6Ad7",
            "va1sd1ae1Oa2pd2Ie2be3cf3mc4Td4Re5Gg5Jb6Ad7",
            "va1wc1ae1Oa2pd2Ie2be3cf3mc4Td4Re5Gg5Jb6Ad7",
            "va1wc1ae1Oa2pd2Ie2be3cf3mc4Pe4Re5Gg5Jb6Ad7",
            "wc1fd1ae1Oa2pd2Ie2be3cf3mc4Pe4Re5Gg5Jb6Ad7",
            "wc1fd1ae1Oa2pd2Ie2be3cf3mc4Pe4Re5Gg5Jb6Je7",
            "wc1fd1ae1Oa2pd2Ie2qf2be3cf3Pe4Re5Gg5Jb6Je7",
            "wc1fd1ae1Oa2pd2Ie2qf2be3cf3Pe4Gg5Jb6Oe6Je7",
            "wc1fd1ae1af1Oa2pd2Ie2be3cf3Pe4Gg5Jb6Oe6Je7",
            "wc1fd1ae1af1Oa2pd2be3cf3Ed4Pe4Gg5Jb6Oe6Je7",
            "wc1fd1ae1af1Oa2pd2fd3cf3Ed4Pe4Gg5Jb6Oe6Je7",
            "wc1fd1ae1af1Oa2pd2fd3cf3Ed4Hf4Gg5Jb6Oe6Je7",
            "wc1fd1af1ag1Oa2pd2fd3cf3Ed4Hf4Gg5Jb6Oe6Je7",
            "wc1fd1af1ag1Oa2pd2fd3cf3Ed4Hf4Gg5Jb6Dd6Je7",
            "wc1fd1af1ag1Oa2pd2pf2fd3Ed4Hf4Gg5Jb6Dd6Je7",
            "wc1fd1af1ag1Oa2pd2pf2fd3Ed4Hf4Cf5Jb6Dd6Je7",
            "wc1be1af1ag1Oa2pd2pf2fd3Ed4Hf4Cf5Jb6Dd6Je7",
            "wc1be1af1ag1Oa2pd2pf2fd3Pc4Ed4Cf5Jb6Dd6Je7",
            "Wc1We1Wf1La2Lb2Ld2Hf2ec6ef6va7rb7vd7vf7vg7",
            "Wc1We1Wf1Lb2Ld2Hf2Ba3ec6ef6va7rb7vd7vf7vg7",
            "Wc1We1Wf1Lb2Ld2Hf2Ba3ia6ec6ef6rb7vd7vf7vg7",
            "Sd1We1Wf1Lb2Ld2Hf2Ba3ia6ec6ef6rb7vd7vf7vg7",
            "Sd1We1Wf1Lb2Ld2Hf2Ba3ia6ec6ef6rb7vd7re7vg7",
            "Sd1We1Wf1Lb2Hc2Hf2Ba3ia6ec6ef6rb7vd7re7vg7",
            "Sd1We1Wf1Lb2Hc2Hf2Ba3ia6ec6ef6ba7vd7re7vg7",
            "Sd1We1Wf1Ha2Hc2Hf2Ba3ia6ec6ef6ba7vd7re7vg7",
            "Sd1We1Wf1Ha2Hc2Hf2Ba3ia6ec6mg6ba7vd7re7vg7",
            "We1Wf1Ha2Hc2Kd2Hf2Ba3ia6ec6mg6ba7vd7re7vg7",
            "We1Wf1Ha2Hc2Kd2Hf2Ba3ca5ec6mg6ba7vd7re7vg7",
            "We1Wf1Ha2Hc2Kd2Hf2Rb3ca5ec6mg6ba7vd7re7vg7",
            "We1Wf1Ha2Hc2Kd2Hf2Rb3ca5bg5ec6ba7vd7re7vg7",
            "We1Wf1Ha2Hc2Kd2Pe2Rb3ca5bg5ec6ba7vd7re7vg7",
            "We1Wf1Ha2Hc2Kd2Pe2Rb3ca5ff5ec6ba7vd7re7vg7",
            "We1Wf1Ha2Pb2Kd2Pe2Rb3ca5ff5ec6ba7vd7re7vg7",
            "We1Wf1Ha2Pb2Kd2Pe2Rb3ca5ff5ec6ba7vd7vf7vg7",
            "We1Wf1Ha2Pb2Kd2Pe2Ob4ca5ff5ec6ba7vd7vf7vg7",
            "We1Wf1Ha2Pb2Kd2Pe2Ob4ff5ec6ba7vd7vf7vg7",
            "We1Sg1Ha2Pb2Kd2Pe2Ob4ff5ec6ba7vd7vf7vg7",
            "We1Sg1Ha2Pb2Kd2Pe2Ob4kf4ec6ba7vd7vf7vg7",
            "Wa1Wb1Wc1Wd1We1Wf1Lg2va7vb7vc7vd7ve7vf7vg7",
            "Wa1Wb1Wc1Wd1We1Wf1Lg2ic6va7vb7vd7ve7vf7vg7",
            "Wa1Wb1Wc1Wd1We1Sg1Lg2ic6va7vb7vd7ve7vf7vg7",
            "Wa1Wb1Wc1Wd1We1Sg1Lg2qb6va7vb7vd7ve7vf7vg7",
            "Wa1Wb1Wc1We1Sg1Ld2Lg2qb6va7vb7vd7ve7vf7vg7",
            "Wa1Wb1Wc1We1Sg1Ld2Lg2qb6va7vb7rc7ve7vf7vg7",
            "Wa1Wb1Wc1We1Sg1Te2Lg2qb6va7vb7rc7ve7vf7vg7",
            "Wa1Wb1Wc1We1Sg1Te2Lg2qb6va7vb7vd7ve7vf7vg7",
            "Wa1Wb1Wc1We1Sg1Te2Hf2qb6va7vb7vd7ve7vf7vg7",
            "Wa1Wb1Wc1We1Sg1Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "Wa1Wc1We1Sg1Lb2Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "Wa1Wc1We1Sg1Lb2Te2Hf2ic6va7vb7rc7ve7vf7vg7",
            "Wa1Wc1We1Sg1Ha2Te2Hf2ic6va7vb7rc7ve7vf7vg7",
            "Wa1Wc1We1Sg1Ha2Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "Wa1Wc1We1Sg1Lb2Te2Hf2qb6va7vb7rc7ve7vf7vg7",
            "Wa1Wc1We1Sg1Lb2Te2Hf2qb6jc6va7vb7ve7vf7vg7",
            "Wa1Wc1We1Sg1Tc2Te2Hf2qb6jc6va7vb7ve7vf7vg7",
            "Wa1Wc1We1Sg1Tc2Te2Hf2gc5qb6va7vb7ve7vf7vg7",
            "Wa1Wc1We1Sg1Te2Hf2Dc3gc5qb6va7vb7ve7vf7vg7",
            "Wa1Wc1We1Sg1Te2Hf2Dc3gc5qb6va7fc7ve7vf7vg7",
            "Wa1Wc1Gd1Sg1Te2Hf2Dc3gc5qb6va7fc7ve7vf7vg7",
            "Wa1Wc1Gd1Sg1Te2Hf2Dc3gc5qb6va7vb7ve7vf7vg7",
            "Wa1Wc1Sg1Jd2Te2Hf2Dc3gc5qb6va7vb7ve7vf7vg7",
            "Wa1Wc1Sg1Jd2Te2Hf2Dc3gc5qb6ig6va7vb7ve7vf7",
            "Wa1Gb1Sg1Jd2Te2Hf2Dc3gc5qb6ig6va7vb7ve7vf7",
            "Wa1Gb1Sg1Jd2Te2Hf2Dc3gc5qb6ig6va7fc7ve7vf7",
            "Wa1Gb1Sg1Jd2Te2Dc3Af3gc5qb6ig6va7fc7ve7vf7",
            "Wa1Gb1Sg1Jd2Te2Dc3Af3gc5qb6ig6va7bd7ve7vf7",
            "Wa1Gb1Sg1Ac2Te2Dc3Af3gc5qb6ig6va7bd7ve7vf7",
            "Wa1Gb1Sg1Ac2Te2Dc3Af3gc5qb6ig6fb7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Dc3Af3gc5qb6ig6fb7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Dc3Af3gc5qb6ig6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Dc3Jg3gc5qb6ig6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Dc3Jg3gc5cg5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Jg3Ec4gc5cg5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Ec4pg4gc5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Ib4pg4gc5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Ib4pg4wd5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Ec4pg4wd5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Md4pg4se5qb6bc7bd7ve7vf7",
            "Gb1Sg1La2Ac2Te2Md4pg4se5qb6bc7bd7ve7fg7",
            "Gb1Sg1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7fg7",
            "Gb1Sg1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7vf7",
            "Gb1Wf1La2Ac2Te2Ec4pg4se5qb6bc7bd7ve7vf7",
            "Gb1Wf1La2Ac2Te2Ec4pg4se5qb6ie6bc7bd7vf7",
            "Ca1Wf1La2Ac2Te2Ec4pg4se5qb6ie6bc7bd7vf7",
            "Ca1Wf1La2Ac2Te2Ec4pg4se5qb6ie6fb7bd7vf7",
            "Ca1La2Ac2Te2Lf2Ec4pg4se5qb6ie6fb7bd7vf7",
            "Ca1La2Ac2Te2Lf2Ec4pg4se5qb6ie6va7bd7vf7",
            "Ca1La2Ac2Te2Lf2pg4Uc5se5qb6ie6va7bd7vf7",
            "Ca1La2Ac2Te2Lf2ne4pg4Uc5qb6ie6va7bd7vf7",
            "Ca1La2Jd2Te2Lf2ne4pg4Uc5qb6ie6va7bd7vf7"
    };
}
