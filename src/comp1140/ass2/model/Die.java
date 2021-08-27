package comp1140.ass2.model;

import java.security.InvalidParameterException;
import java.util.Arrays;

class Die {
    // Black or White Die?
    public Player owner;

    /**
     * Integers on each of the die faces in each direction
     * Indexes:
     * 0 - Top
     * 1 - Right
     * 2 - Back
     * 3 - Left
     * 4 - Front
     * 5 - Bottom
    */
    private int[] dice;

    private final int[][] permutation = new int[][] {
            {0, 4, 1, 2, 3, 5}, // UP     AntiClockwise Horizontal
            {0, 2, 3, 4, 1, 5}, // DOWN   Clockwise Horizontal
            {4, 1, 0, 3, 5, 2}, // NORTH  Forward Rotation
            {1, 5, 2, 0, 4, 3}, // EAST   Right Rotation
            {2, 1, 5, 3, 0, 4}, // SOUTH  Backward Rotation
            {3, 0, 2, 5, 4, 1}  // WEST   Left Rotation
    };

    // Corresponds to each side adding up to 7, in an
    // order equal to what is seen on the Cublino README.
    private static final int[] INITIAL_BLACK = new int[] {6, 5, 4, 2, 3, 1};
    private static final int[] INITIAL_WHITE = new int[] {6, 2, 3, 5, 4, 1};

    // Construct a die with given player and sides
    Die(Player player, int[] values) {
        this.dice = values;
        this.owner = player;
    }

    //Default Starting Die for a player
    Die(Player player) {
        if (player == Player.BLACK) {
            this.dice = INITIAL_BLACK;
        }
        else if (player == Player.WHITE) {
            this.dice = INITIAL_WHITE;
        }
        this.owner = player;
    }

    // Set values of the die
    private void setValues(int[] values) { dice = values; }

    private void setValueAt(Direction dir, int value) { dice[dir.ordinal()] = value; }

    /**
     * Rotate die in direction.
     * @param dir Direction of tipping the die.
     */
    public void tipTo(Direction dir) {
        if (dir == Direction.UP || dir == Direction.DOWN) {
            throw new InvalidParameterException("The tipTo method does not allow Direction.UP and Direction.DOWN as inputs");
        } else {
            rotate(dir);
        }
    }

    public int getValueAt(Direction dir) { return dice[dir.ordinal()]; }

    public int[] getValues() { return dice; }

    @Override
    public String toString() {
        return "Dice with net: " + Arrays.toString(dice);
    }

    /**
     * Rotate given a direction:
     * Any given the direction the dice will rotate 'into'
     * Top and bottom rotations follow right-hand rule
     * e.g. Top = Rotate Anticlockwise
    */
    private void rotate(Direction x) { rotate(x.ordinal()); }

    // Rotate given an integer rotation
    private void rotate(int x) {
        int[] temp = new int[6];
        for (int i = 0; i < 6; i ++) {
            temp[permutation[x][i]] = dice[i];
        }
        dice = temp;
    }

    // Creates a die based on a decoding string
    public static Die decode(String encoding) {
        //TODO Die Decoding
        return null;
    }

    // Returns a die as an encoding string
    public static String encode(Die die) {
        //TODO Die Encoding
        return "";
    }
}
