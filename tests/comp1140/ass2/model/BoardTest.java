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
     * As such, we just do a tipStep test for 3 normal cases moving a die around
     * and check that it ends up at the right spot.
     */
    @Test
    public void makeTipStepTest() {

        Board board = Board.initialBoard();
        Die testDie = board.getPieceAt(new Location(1, 0));

        // Test normal tip step and some properties of it
        Step step = new Step(new Location(1, 0), Direction.NORTH, Step.StepType.TIP);
        board.makeStep(step);
        assertNull(board.getPieceAt(new Location(1, 0)));
        assertSame(testDie, board.getPieceAt(new Location(1, 1)));
        assertEquals(3, testDie.getValueAt(Direction.UP));

        // Test step in the West direction
        step = new Step(new Location(1, 1), Direction.WEST, Step.StepType.TIP);
        board.makeStep(step);
        assertNull(board.getPieceAt(new Location(1, 1)));
        assertSame(testDie, board.getPieceAt(new Location(0, 1)));
        assertEquals(2, testDie.getValueAt(Direction.UP));

        // Test step in the East direction
        step = new Step(new Location(1, 1), Direction.WEST, Step.StepType.TIP);
        board.makeStep(step);
        assertNull(board.getPieceAt(new Location(1, 1)));
        assertSame(testDie, board.getPieceAt(new Location(0, 1)));
        assertEquals(2, testDie.getValueAt(Direction.UP));

    }

    @Test
    public void makeJumpStepTest() {
        // TODO (Zack)
    }
}
