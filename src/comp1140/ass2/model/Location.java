package comp1140.ass2.model;

import java.util.Objects;

public class Location {
    // Coordinate on Board (Values between 0 and 6 are on-board)
    public int x;
    public int y;

    // Constructor given x and y position
    Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @return Is location on the 7x7 board.
     */
    public boolean onBoard() {
        return x < 7 && x >= 0 && y < 7 && y >= 0;
    }

    /**
     * @param location Other location
     * @return Checks that this location is the same position as the other location.
     */
    public boolean equals(Location location) {
        return location.x == x && location.y == y;
    }

    @Override
    public String toString() {
        return "Location at: ("+x+", "+y+")";
    }
}
