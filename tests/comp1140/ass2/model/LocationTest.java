package comp1140.ass2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

//TODO Location Testing (Olivia)
@Timeout(value = 1000, unit = MILLISECONDS)
public class LocationTest {

    /**
     * @author Olivia, modified by Zack
     */
    @Test
    public void isValidTest() {
        for (int i = 0; i < 7; i++) {
            for (int j = 1; j < 8; j++) {
                assertTrue(Location.isLocationWellFormed((char) (i + 97) + "" + j));
            }
        }
        String[] falses = new String[]{"e!", "%2", "aa", "1a", "11", "a11", "a", "", null};
        for (String f:falses) {
            assertFalse(Location.isLocationWellFormed(f));
        }
    }

    /**
     * @author Olivia
     */
    @Test
    public void offBoardTest() {
        for (int i = 0; i < 7; i++) {
            for (int j = 1; j < 8; j++) {
                assertTrue(new Location((char) (i + 97) + "" + j).onBoard());
            }
        }
        Location[] falses =
                new Location[]{ new Location(4, 8), new Location(9, 1), new Location(-1, -2) };
        for (Location f:falses) {
            assertFalse(f.onBoard());
        }
    }

    /**
     * @author Olivia
     */
    @Test
    public void distanceTest() {
        Location base = new Location(3, 3);
        for (int i = -7; i < 8; i++) {
            Location currX = new Location(base.x + i, base.y);
            Location currY = new Location(base.x, base.y + i);
            assertEquals(i, base.distance(currX, true));
            assertEquals(i, base.distance(currY, false));
        }
    }

    /**
     * @author Olivia
     */
    @Test
    public void encodingTest() {
        for (int i = 0; i < 7; i++) {
            for (int j = 1; j < 8; j++) {
                String exp = (char) (i + 97) + "" + j;
                assertEquals(exp, new Location(exp).toEncoding());
            }
        }
    }
}
