package comp1140.ass2.model;

/**
 * Directions on board / sides of die
 * @author Zack and Andrew
 */
public enum Direction {
    UP,
    NORTH,
    EAST,
    SOUTH,
    WEST,
    DOWN;

    /**
     * @return List of directions to the left, right, or ahead of the player.
     * @author Andrew
     */
    public static Direction[] stepDirections(Player player) {
        if (player == Player.BLACK) return new Direction[]{EAST, SOUTH, WEST};
        else return new Direction[]{NORTH, EAST, WEST};
    }
}
