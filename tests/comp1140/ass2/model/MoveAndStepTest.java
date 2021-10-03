package comp1140.ass2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

@Timeout(value = 1000, unit = MILLISECONDS)
public class MoveAndStepTest {

    /**
     * @author Olivia
     */
    @Test
    public void isWellFormedTest() {
        // FIXME need to account for the fact than only tip/jump steps exist (Olivia)
        Location x; Location y;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = 0; k < 7; k++) {
                    for (int l = 0; l < 7; l++) {
                        x = new Location(i, j); y = new Location(k, l);
                        assertTrue(Step.isStepWellFormed(x.toEncoding() + y.toEncoding()));
                    }
                }
            }
        }
        // Should not account for off-board locations
        String[] falses = new String[]{null, "", "2", "1212", "a2b3c4", "$1a3"};
        for (String f:falses) {
            assertFalse(Step.isStepWellFormed(f));
        }
    }

    /**
     * @author Olivia
     */
    @Test
    public void stepEncodingTest() {
        Location x; Location y; Location z;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = -2; k <= 2; k++) {
                    x = new Location(i, j); y = new Location(i + k, j); z = new Location(i, j + k);
                    if (k != 0 && y.onBoard() && z.onBoard()) {
                        assertEquals(x.toEncoding() + y.toEncoding(), new Step(x, y).toEncoding());
                        assertEquals(x.toEncoding() + z.toEncoding(), new Step(x, z).toEncoding());
                    }
                }
            }
        }
    }

    /**
     * The move doesn't have to be valid, just well-formed and on-board.
     * This is not a big set, but it covers every edge case.
     * @author Olivia, modified by Andrew
     */
    String[] pass = {
            "a1b1b2c2c3d3d4e4e5f5f6g6g7",
            "a1b1",
            "a1b1a1b1a1b1a1b1a1b1a1b1a1b1a1b1a1b1"
    };

    /**
     * @author Olivia
     */
    @Test
    // Since from the previous tests we know that step encoding is valid, we don't need to exhaustively test
    public void moveEncodingTest() {
        for (String p: pass) {
            assertEquals(p, new Move(p).toEncoding());
        }
    }

    /**
     * @author Olivia
     */
    @Test
    public void getEndingLocTest() {
        Location x; Location y; Location z;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = -2; k <= 2; k++) {
                    x = new Location(i, j); y = new Location(i + k, j); z = new Location(i, j + k);
                    if (k != 0 && y.onBoard() && z.onBoard()) {
                        assertTrue(y.equals(new Step(x, y).getEndLoc()));
                        assertTrue(z.equals(new Step(x, z).getEndLoc()));
                    }
                }
            }
        }
    }

    /**
     * @author Olivia, modified by Andrew
     */
    @Test
    public void addStepTest() {
        for (String p: pass) {
            Move m = new Move(p); m.addStep(new Step(pass[1]));
            assertEquals(p+pass[1].substring(2, 4), m.toEncoding());
        }
    }

    /**
     * Test the well-formed checker by testing all the cases and edge cases.
     * @author Zack
     */
    @Test
    public void moveWellFormedTest() {
        List<String> valid = Arrays.asList("a1a1", "g7g7", "a1a2a3a4a5a6", "b5c5g2");
        List<String> invalid = Arrays.asList("", "1", "a", "a1", "a0a0", "h1h1", "a1a2a", "1a1a1");
        for (String str : valid) assertTrue(Move.isWellFormed(str));
        for (String str : invalid) assertFalse(Move.isWellFormed(str));
    }

}
