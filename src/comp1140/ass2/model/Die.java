package comp1140.ass2.model;

import java.security.InvalidParameterException;

public class Die {
    // Black or White Die?
    public Player owner;

    /**
     * Integers on each of the die faces in each direction
     * Indexes:
     * 0 - Top
     * 1 - North
     * 2 - East
     * 3 - South
     * 4 - West
     * 5 - Bottom
    */
    private int[] values;

    // An array of dice-rolling permutations
    private static final int[][] permutations = new int[][] {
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
     * Construct a die with given owner and sides. This also makes sure that
     * a new array is created, so the existing array can be reused without
     * issues.
     *
     * @param owner The owner of the die
     * @param values The initial net of the die
      */
    Die (Player owner, int[] values) {
        this.values = values.clone();
        this.owner = owner;
    }


    /**
     * @return a deep copy of the die object
     */
    public Die deepCopy() {
        // Note that this array is deep copied by the constructor above
        return new Die(owner, values);
    }

    /**
     * Construct a default starting die for the owner given.
     *
     * @param owner The Die's owner
     */
    public Die (Player owner) {
        this.values = owner == Player.BLACK ? INITIAL_BLACK : INITIAL_WHITE;
        this.owner = owner;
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
    public int getValueAt(Direction dir) { return values[dir.ordinal()]; }



    @Override
    public String toString() {
        String valueString = "{";
        for (Direction dir : Direction.values()) {
            valueString += dir + ": " + values[dir.ordinal()] + ", ";
        }
        return  owner +
                " die with values " +
                valueString.substring(0, valueString.length() - 2) +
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
            temp[permutations[x][i]] = values[i];
        }
        values = temp;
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
     * Returns asset name of the die. E.g. "black2B"
     * An image of each dice asset can be found in gui.assets.dice. under their respective asset name.
     *
     * @return Asset name giving the colour, top digit, and orientation type
     */
    public String getAssetName() {
        String player = this.owner == Player.BLACK ? "black" : "white";
        int top = this.getValueAt(Direction.UP);
        int north = this.getValueAt(Direction.NORTH);
        String orientation = "";
        if (top == 2) orientation = (north == 3 || north == 4) ? "A" : "B";
        if (top == 3) orientation = (north == 1 || north == 6) ? "A" : "B";
        if (top == 6) orientation = (north == 3 || north == 4) ? "A" : "B";
        return  player + Integer.toString(top) + orientation;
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
