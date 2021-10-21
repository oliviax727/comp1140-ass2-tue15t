package comp1140.ass2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.List;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Olivia
 */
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

    /**
     * @author Zack
     */
    @Test
    public void adjacentTest() {
        // Test error handling
        Location offBoard = new Location(-1, -1);
        assertThrows(IllegalStateException.class, offBoard::adjacentLocations);

        // Test middle of the board
        Location middleLoc = new Location(3, 3);
        List<Location> adj = middleLoc.adjacentLocations();
        assertEquals(4, adj.size());
        assertTrue(adj.contains(new Location(2, 3)));
        assertTrue(adj.contains(new Location(3, 2)));
        assertTrue(adj.contains(new Location(3, 4)));
        assertTrue(adj.contains(new Location(4, 3)));

        // Test edge of the board
        Location edgeLoc = new Location(5, 0);
        adj = edgeLoc.adjacentLocations();
        assertEquals(3, adj.size());
        assertTrue(adj.contains(new Location(4, 0)));
        assertTrue(adj.contains(new Location(6, 0)));
        assertTrue(adj.contains(new Location(5, 1)));

        // Test corner of the board
        Location cornerLoc = new Location(6, 0);
        adj = cornerLoc.adjacentLocations();
        assertEquals(2, adj.size());
        assertTrue(adj.contains(new Location(5, 0)));
        assertTrue(adj.contains(new Location(6, 1)));
    }
}
