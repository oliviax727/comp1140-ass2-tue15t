package comp1140.ass2.model;

class Die {

    public Player owner;
    private int topValue;
    private int bottomValue;
    private int northValue;
    private int eastValue;
    private int southValue;
    private int westValue;

    public static final Die initialBlackDie = null;
    public static final Die initialWhiteDie = null;

    Die(Player player, int top, int bottom, int north, int east, int south, int west) {}

    Die(Player player) {} //Default Die

    private void setValues(int topValue, int bottomValue, int northValue, int eastValue, int southValue, int westValue) {}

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
