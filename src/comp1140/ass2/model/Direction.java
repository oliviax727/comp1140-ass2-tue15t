package comp1140.ass2.model;

// Directions on board / sides of die
public enum Direction {
    UP,
    NORTH,
    EAST,
    SOUTH,
    WEST,
    DOWN;

    /**
     * @return List of directions in the horizontal plane.
     */
    public static Direction[] flatDirections() {
        return new Direction[]{NORTH, EAST, SOUTH, WEST};
    }
}
