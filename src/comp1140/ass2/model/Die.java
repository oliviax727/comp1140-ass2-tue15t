package comp1140.ass2.model;

import java.security.InvalidParameterException;
import java.util.Arrays;
import java.util.Map;

class Die {
    // Black or White Die?
    public Player owner;

    /**
     * Integers on each of the die faces in each direction
     * Indexes:
     * 0 - Top
     * 1 - North
     * 2 - East
     * 3 - South
     * 4 - East
     * 5 - Bottom
    */
    private int[] dice;

    // An array of dice-rolling permutations
    private final int[][] permutation = new int[][] {
            {0, 2, 3, 4, 1, 5}, // UP     Anti-Clockwise Horizontal
            {1, 5, 2, 0, 4, 3}, // NORTH  Forward Rotation
            {2, 1, 5, 3, 0, 4}, // EAST   Right Rotation
            {3, 0, 2, 5, 4, 1}, // SOUTH  Backward Rotation
            {4, 1, 0, 3, 5, 2}, // WEST   Left Rotation
            {0, 4, 1, 2, 3, 5}  // DOWN   Clockwise Horizontal

    };

    // Corresponds to each side adding up to 7, in an
    // order equal to what is seen on the Cublino README.
    private static final int[] INITIAL_BLACK = new int[] {6, 3, 5, 4, 2, 1};
    private static final int[] INITIAL_WHITE = new int[] {6, 4, 2, 3, 5, 1};

    // A standard die arrangement used to decode die strings.
    private static final int[] INITIAL_ALL = new int[] {1, 2, 4, 5, 3, 6};

    /**
     * Construct a die with given player and sides.
     *
     * @param player The player of the die
     * @param values The initial net of the die
      */
    Die(Player player, int[] values) {
        this.dice = new int[6];
        System.arraycopy(values, 0, this.dice, 0, 6);
        this.owner = player;
    }

    /**
     * Construct a die by cloning a die
     *
     * @param die The other die
     */
    Die (Die die) {
        this.dice = new int[6];
        System.arraycopy(die.getDice(), 0, this.dice, 0, 6);
        this.owner = die.owner;
    }

    /**
     * Construct a default starting die for the player.
     *
     * @param player The Die's owner
     */
    Die(Player player) {
        if (player == Player.BLACK) {
            this.dice = INITIAL_BLACK;
        }
        else if (player == Player.WHITE) {
            this.dice = INITIAL_WHITE;
        }
        this.owner = player;
    }

    /**
     * Constructs a die based on a decoding string - asserts that the encoding is valid.
     *
     * @param character The Die encoding - contains information about both it's state and owner
     */
    public Die(char character) {
        /*
         * Our die decode function only cares about its permutation
         * state. The position is dealt with at a higher level.
         */
        this(Player.BLACK, INITIAL_ALL);
        assert (isValidCharacter(character));

        int state;

        if (Character.isUpperCase(character)) {
            this.owner = Player.WHITE;
            state = character - 65;
        } else {
            state = character - 97;
        }

        int top = (state / 4) + 1;

        switch (top) {
            case 1: break;
            case 2: rotate(Direction.SOUTH); break;
            case 3: rotate(Direction.EAST); break;
            case 4: rotate(Direction.WEST); break;
            case 5: rotate(Direction.NORTH); break;
            case 6: rotate(Direction.NORTH); rotate(Direction.NORTH); break;
        }

        // Rotate the die so that the second number is facing north
        // PART 1 - Finding the correct value of the second number
        int addOn = 2;
        int cropTop = (top > 3 ? 7 - top: top) - 1;
        if (state % 4 < cropTop) { addOn = 1; }
        else if (state % 4 >= 4 - cropTop) { addOn = 3; }

        int front = (state % 4) + addOn;

        //System.out.println(cropTop);
        // PART 2 - Rotate the die until the correct face is seen in front
        while (this.getValueAt(Direction.NORTH) != front) {
            this.rotate(Direction.UP);
        }
    }

    /**
     * Sets the values of each die face.
     *
     * @param values The values of the die faces
     */
    private void setValues(int[] values) { dice = values; }

    /**
     * Sets the values of each die face.
     *
     * @param dir The specified die face
     * @param value The new value
     */
    private void setValueAt(Direction dir, int value) { dice[dir.ordinal()] = value; }

    /**
     * Get the array of values of the die faces.
     */
    public int[] getDice() {
        return dice;
    }

    /**
     * Rotate die in direction.
     *
     * @param dir Direction of tipping the die
     */
    public void tipTo(Direction dir) {
        if (dir == Direction.UP || dir == Direction.DOWN) {
            throw new InvalidParameterException("The tipTo method does not allow Direction.UP and Direction.DOWN as inputs");
        } else {
            rotate(dir);
        }
    }

    /**
     * Get the value of a die face.
     *
     * @param dir Direction of the die face
     * @return the value of the dice face in the given direction
     */
    public int getValueAt(Direction dir) { return dice[dir.ordinal()]; }

    @Override
    public String toString() {
        String values = "{";
        for (Direction dir : Direction.values()) {
            values += dir + ": " + dice[dir.ordinal()] + ", ";
        }
        return  owner +
                " die with values " +
                values.substring(0, values.length() - 2) +
                "} (" + toEncoding() + ")";
    }

    /**
     * Rotate given a direction:
     * - Any given direction the dice will rotate 'into'
     * - Top and bottom rotations follow right-hand rule e.g. Top = Rotate Anticlockwise
     *
     * @param dir the direction of rotation
    */
    private void rotate(Direction dir) { rotate(dir.ordinal()); }

    /**
     * Rotate given an integer rotation.
     * Method is protected for testing purposes.
     *
     * @param x the direction of rotation as an int
     */
    protected void rotate(int x) {
        int[] temp = new int[6];
        for (int i = 0; i < 6; i ++) {
            temp[permutation[x][i]] = dice[i];
        }
        dice = temp;
    }

    /**
     * Returns a die as an encoding character.
     *
     * @return a character that encodes the Die object
     */
    public char toEncoding() {
        int front = getValueAt(Direction.NORTH); int top = getValueAt(Direction.UP);

        int state = (top - 1) * 4;
        int substate = 1;

        if (front > top) { substate++; }
        if (front > 7-top) { substate++; }

        state += front - substate;
        return (char)(owner == Player.WHITE?state+65:state+97);
    }

    /**
     * Determines if a character is a valid character to construct a die out of.
     * To be a valid character, it must be either a-x or A-X.
     *
     * @param character the character to check
     * @return true if the character is valid, false otherwise
     */
    public static boolean isValidCharacter(char character) {
        return (character >= 65 && character <= 88) || // A-X
                (character >= 97 && character <= 120); // a-x
    }

}
