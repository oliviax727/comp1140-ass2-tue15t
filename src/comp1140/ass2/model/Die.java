package comp1140.ass2.model;

import java.security.InvalidParameterException;
import java.util.*;
import java.util.stream.IntStream;

import static comp1140.ass2.model.Direction.*;
import static comp1140.ass2.model.Player.BLACK;
import static comp1140.ass2.model.Player.WHITE;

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
    private static final int[] INITIAL_ALL = new int[] {1, 2, 4, 5, 3, 6};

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
        else if (player == WHITE) {
            this.dice = INITIAL_WHITE;
        }
        this.owner = player;
    }

    /**
     * Constructs a dice object based on a character given. See README.md for
     * details of this encoding.
     * @param value the character to be converted into a die
     */
    public Die(char value) {
        /*
         * Our die decode function only cares about its permutation
         * state. The position is dealt with at a higher level.
         */

        // Start with the initial die coloured white.
        this(WHITE, INITIAL_ALL);

        // Make sure the character is valid.
        assert isValidCharacter(value);

        // Set the owner to black if required, and change the value to be
        // in the range 0-23.
        if (value >= 97) {
            owner = BLACK;
            value -= 32;
        }
        value -= 65;

        // Value of the top of the die.
        int top = (value / 4) + 1;

        // Rotate the dice so the correct value is facing up
        switch (top) {
            case 1: break;
            case 2: rotate(WEST); break;
            case 3: rotate(SOUTH); break;
            case 4: rotate(NORTH); break;
            case 5: rotate(EAST); break;
            case 6: rotate(NORTH); rotate(NORTH); break;
        }

        // Create a list of the die's side values so that it can be sorted and
        // the one that should be at the front can be determined.
        ArrayList<Integer> sides = new ArrayList<Integer>();
        sides.add(dice[1]);
        sides.add(dice[2]);
        sides.add(dice[3]);
        sides.add(dice[4]);
        Collections.sort(sides);
        int front = sides.get(value % 4);

        // Rotate the die until the correct face is seen in front
        while (getValueAt(Direction.NORTH) != front) {
            rotate(UP);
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
    public char encode() {
        int front = getValueAt(Direction.NORTH); int top = getValueAt(Direction.UP);

        int state = (top - 1) * 4;
        int substate = 1;

        if (front > top) { substate++; }
        if (front > 7-top) { substate++; }

        state += front - substate;
        return (char)(state+65);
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
