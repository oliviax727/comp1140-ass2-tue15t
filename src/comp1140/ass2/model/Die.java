package comp1140.ass2.model;

class Die {
    // Black or White Die?
    public Player owner;

    // Integers on each of the die faces in each direction
    private int topValue;
    private int bottomValue;
    private int northValue;
    private int eastValue;
    private int southValue;
    private int westValue;

    public static final Die initialBlackDie = null;
    public static final Die initialWhiteDie = null;

    // Construct a die with given player and sides
    Die(Player player, int top, int bottom, int north, int east, int south, int west) {}

    Die(Player player) {} //Default Starting Die for a player

    private void setValues(int topValue, int bottomValue, int northValue, int eastValue, int southValue, int westValue)
    { }

    /**
     * Rotate die in direction.
     * @param dir Direction of tipping the die.
     */
    // Top and bottom should not be passed into this (make an assertion in the
    // actual program)
    public void tipTo(Direction dir) {}
    public void jumpIn(Direction dir) {}

    public int getValueAt(Direction dir) { return 0; }

    @Override
    public String toString() {
        return "";
    }
}
