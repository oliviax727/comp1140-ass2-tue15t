package comp1140.ass2.model;

import java.util.Objects;

public class Location {
    // Coordinate on Board (Values between 0 and 6 are on-board)
    public int x;
    public int y;

    /**
     * Construct a Location given an x and y coordinate
     * @param x the x-coordinate
     * @param y the y-coordinate
     */
    Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Construct a Location given an encoding string.
     * @param str a two-character input string encoding the location, as
     *            described in README.md.
     */
    Location(String str) {
        assert (isValidString(str));
        this.x = str.charAt(0) - 97;
        this.y = str.charAt(0) - 49;
    }

    /**
     * Determines if a given string is a valid location string. To be valid, it
     * must have length 2 and contain a letter from a-g and then a numeral from
     * 1-7.
     * @param str a string to test
     * @return true if the string is valid, false otherwise
     */
    public static boolean isValidString(String str) {
        return str != null && str.length() == 2 &&
                str.charAt(0) >= 97 && str.charAt(0) <= 103 &&
                str.charAt(1) >= 49 && str.charAt(1) <= 55;
    }

    /**
     * @return an array of all locations on the board.
     */
    public static Location[] allLocations() {
        Location[] locs = new Location[49];
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                locs[x*7+y] = new Location(x, y);
            }
        }
        return locs;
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
