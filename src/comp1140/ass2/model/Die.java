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

    // A standard die arrangement used to decode die strings
    private static final int[] INITIAL_ALL = new int[] {1, 2, 3, 5, 4, 6};
    private static final Map<Integer, Direction> DECODE_MAP = Map.of(
            2, Direction.EAST,
            3, Direction.SOUTH,
            4, Direction.NORTH,
            5, Direction.WEST,
            6, Direction.UP
            );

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

    // Constructs a die based on a decoding string - asserts that the encoding is valid
    public Die(char character) {
        /*
         * Our die decode function only cares about its permutation
         * state. The position is dealt with at a higher level.
         */

        this(Player.BLACK, INITIAL_ALL);

        assert (isValidCharacter(character));

        // TODO @Olivia: I didn't want to mess with the internals of your function,
        //  but if you agree with this being a char, then there are probably cleaner
        //  ways to implement this back. For now I've just converted it back to a string.
        //  I have also made some other changes, so could you please make sure
        //  you're okay with them?
        String encoding = Character.toString(character);

        int state = (int)encoding.toUpperCase().charAt(0) - 64;

        if (encoding.toUpperCase().charAt(0) == encoding.charAt(0)) {
            this.owner = Player.WHITE;
        }

        int top = (state / 4) + 1;

        switch (top) {
            // Rotate the initial die so that the first number is up top
            case 6:
                this.rotate(Direction.NORTH);
                this.rotate(Direction.NORTH);
            case 2: case 3: case 4: case 5:
                this.rotate(DECODE_MAP.get(top));
            default:
                // Rotate the die so that the second number is facing north
                // PART 1 - Finding the correct value of the second number
                int addOn = 2;
                int cropTop = (top > 3 ? 7 - top: top) - 1;
                if (state % 4 < cropTop) { addOn = 1; }
                else if (state % 4 > 4 - cropTop) { addOn = 3; }

                int front = top + (state % 4) + addOn;

                // PART 2 - Rotate the die until the correct face is seen in front
                while (this.getValueAt(Direction.NORTH) != front) {
                    this.rotate(Direction.UP);
                }
        }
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

    // Returns a die as an encoding string
    // TODO @Olivia: Could you check that the changes to this function are also fine
    public char encode() {
        int front = getValueAt(Direction.NORTH); int top = getValueAt(Direction.UP);

        int state = (top - 1) * 4;
        int substate = 1;

        if (front > top) { substate++; }
        if (front > 7-top) { substate++; }

        state += front - substate;
        return (char)(state+64);
    }

    /**
     * Determines if a character is a valid character to construct a die out of.
     * To be a valid character, it must be either a-x or A-X.
     * @param character the character to check
     * @return true if the character is valid, false otherwise
     */
    public static boolean isValidCharacter(char character) {
        return (character >= 65 && character <= 88) || // A-X
                (character >= 97 && character <= 120); // a-x
    }

}
