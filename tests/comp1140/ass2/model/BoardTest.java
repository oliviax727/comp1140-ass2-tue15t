package comp1140.ass2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

//TODO Board Testing (Zack/Andrew)
@Timeout(value = 1000, unit = MILLISECONDS)
public class BoardTest {

    @Test
    public void encodingTest() {

    }

    /**
     * Tests all the cases where attempting to make a step should fail.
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
}
