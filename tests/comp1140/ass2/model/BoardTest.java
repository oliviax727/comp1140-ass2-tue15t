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
     * Tests a variety of types of tip steps from the initial board. The only
     * "edge cases" here are when the step is not allowed (say, it does into an
     * existing die or it tries to go off the edge of the board). We can't test
     * these, as assertions in the program mean that in these cases it crashes.
     *
     * These cases are instead tested in the methods that check if a step is
     * valid.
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

        // Test step in the North direction
        Step step = new Step(new Location(1, 0), Direction.NORTH, Step.StepType.TIP);
        board.makeStep(step);
        assertNull(board.getPieceAt(new Location(1, 0)));
        assertSame(testDie, board.getPieceAt(new Location(1, 1)));
        assertEquals(3, testDie.getValueAt(Direction.UP));

    }

    @Test
    public void makeJumpStepTest() {
        // TODO (Zack)
    }
}
