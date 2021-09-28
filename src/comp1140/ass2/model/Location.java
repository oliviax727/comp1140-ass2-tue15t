package comp1140.ass2.model;

public class Location {
    // Coordinate on Board (Values between 0 and 6 are on-board)
    public int x;
    public int y;

    /**
     * Construct a Location given an x and y coordinate
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @author Olivia
     */
    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Construct a Location given an encoding string.
     * @param str a two-character input string encoding the location, as
     *            described in README.md.
     * @author Zack
     */
    Location(String str) {
        assert (isLocationWellFormed(str));
        this.x = str.charAt(0) - 97;
        this.y = str.charAt(1) - 49;
    }

    /**
     * Determines if a given string is a valid location string. To be valid, it
     * must have length 2 and contain a letter from a-g and then a numeral from
     * 1-7.
     * @param str a string to test
     * @return true if the string is valid, false otherwise
     * @author Zack
     */
    public static boolean isLocationWellFormed(String str) {
        return str != null && str.length() == 2 &&
                str.charAt(0) >= 97 && str.charAt(0) <= 103 &&
                str.charAt(1) >= 49 && str.charAt(1) <= 55;
    }

    /**
     * @return an array of all locations on the board.
     * @author Zack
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
     * @author Andrew
     */
    public boolean onBoard() {
        return x < 7 && x >= 0 && y < 7 && y >= 0;
    }

    /**
     * @param location Other location
     * @return Checks that this location is the same position as the other location.
     * @author Andrew
     */
    public boolean equals(Location location) {
        return location.x == x && location.y == y;
    }

    /**
     * If the value is negative, then the parameterised location is to the east.
     *
     * @param location Other location
     * @param horizontal comparing in the x or y direction
     * @return Returns the distance between two locations, based on their horizontal or vertical distance
     * @author Olivia
     */
    public int distance(Location location, boolean horizontal) {
        return horizontal? location.x - x: location.y - y;
    }

    /**
     * Returns a location as an encoded string.
     *
     * @return The location as an encoded string
     * @author Olivia
     */
    public String toEncoding() {
        return (char)(x+97) + "" + (y+1);
    }

    /**
     * @return a string representing the location
     * @author Andrew
     */
    @Override
    public String toString() {
        return "Location at: ("+x+", "+y+")";
    }
}
