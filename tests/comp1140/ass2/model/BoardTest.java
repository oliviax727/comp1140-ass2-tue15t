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

    @Test
    public void makeTipStepTest() {

        // TODO Fix this (Zack) - first need to make the Step class have a
        //  proper constructor
//        // Tests a variety of types of tip steps from the initial board
//        Board board = Board.initialBoard();
//        Die testDie = board.getPieceAt(new Location(1, 0));
//
//        // Test normal tip step
//        Step step = new Step(new Location(1, 0))
//        board.makeStep();
//        assertEquals(null, );

    }

    @Test
    public void makeJumpStepTest() {
        // TODO (Zack)
    }
}
