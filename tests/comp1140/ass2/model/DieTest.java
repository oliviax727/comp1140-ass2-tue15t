package comp1140.ass2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Olivia
 */
@Timeout(value = 1000, unit = MILLISECONDS)
public class DieTest {

    @Test
    public void testValid () {
        for (int i = 0; i < 24; i++) {
            assertTrue(Die.isValidCharacter((char)(i+65)));
            assertTrue(Die.isValidCharacter((char)(i+97)));
        }
        char[] fails = new char[]{' ', '&', 'z', 'Z'};
        for (char c: fails) {
            assertFalse(Die.isValidCharacter(c));
        }
    }

    private static final int[] ROTATE_STATES = {1, 4, 5, 2, 3, 1};

    @Test
    public void testDieRotations () {
        for (int i = 0; i < 6; i++) {
            Die d = new Die(Player.WHITE, new int[]{1, 2, 3, 4, 5, 6});
            d.rotate(i);
            assertEquals(ROTATE_STATES[i], d.getValueAt(Direction.UP));
        }
    }

    private static final int[] FRONT_STATES = {
            2, 3, 4, 5,
            1, 3, 4, 6,
            1, 2, 5, 6,
            1, 2, 5, 6,
            1, 3, 4, 6,
            2, 3, 4, 5
    };

    @Test
    public void testDieDecoding () {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 4; j++) {
                char p1 = (char)(4*i + j + 65);
                Die pd1 = new Die(p1);
                assertEquals(i+1, pd1.getValueAt(Direction.UP));
                assertEquals(FRONT_STATES[4*i + j], pd1.getValueAt(Direction.NORTH));
            }
        }
        assertEquals(Player.WHITE, new Die((char)65).owner);
        assertEquals(Player.BLACK, new Die((char)97).owner);
    }

    @Test
    // Requires decoding to work
    public void testDieEncoding () {
        for (int i = 0; i < 24; i++) {
            assertEquals((char)(i+65), new Die((char)(i+65)).toEncoding());
            assertEquals((char)(i+97), new Die((char)(i+97)).toEncoding());
        }
    }
}
