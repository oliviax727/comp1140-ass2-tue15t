package comp1140.ass2.model;

import java.util.Objects;


public class Location {
    // Coordinate on Board
    public int x;
    public int y;

    // Constructor given x and y position
    Location(int x, int y) {}

    /**
     * @return Is location on the 7x7 board.
     */
    public boolean onBoard() {
        return false;
    }

    /**
     * @param location Other location
     * @return Checks that this location is the same position as the otther location.
     */
    public boolean equals(Location location) {
        return false;
    }

    @Override
    public String toString() {
        return "";
    }
}
