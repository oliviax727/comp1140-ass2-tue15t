package comp1140.ass2.model;

import java.security.InvalidParameterException;

import static comp1140.ass2.model.Step.StepType.END;
import static comp1140.ass2.model.Step.StepType.JUMP;

// Represents a single step (or the end of a move)
public class Step {

    enum StepType {
        TIP, JUMP, END;
        // TODO Note to @Olivia: I think this should be removed.
        //  imo, it is clearer to directly use the "==" where required.
        public boolean isEnd() { return this == END; }
        public boolean isTip() { return this == TIP; }
    }

    private Location diceLoc; // Location of the dice at the dice preceding the step.
    private Direction dir; // The direction the step in made in.
    private final StepType type; // The type of step involved

    /**
     * Creates a step based on a string. This constructor assumes that the step
     * is valid in the context of the wider board (e.g. jump steps actually
     * jump over something), and asserts that it is valid in its own right
     * (e.g. the locations are the right distance apart, and the string is
     * well-formed).
     *
     * Note that this also does not check whether that the end location is on
     * the board (the start one is, as this is part of asserting
     * isStepWellFormed).
     *
     * TODO eventually this will need to be changed. We will have a Step
     *  constructor that takes in a start and end location, and then this
     *  current one (where the String is used) can call that one.
     *
     * @param encoding The string representing the step
     */
    public Step(String encoding) {

        assert isStepWellFormed(encoding);

        diceLoc = new Location(encoding.substring(0, 2));
        Location endLoc = new Location(encoding.substring(2, 4));

        int xdist = diceLoc.distance(endLoc, true);
        int ydist = diceLoc.distance(endLoc, false);

        if (xdist != 0 && ydist != 0)
            throw new InvalidParameterException("Encoding is invalid");

        switch (xdist) {
            case 0:
                switch (ydist) {
                    case 0 -> type = END;
                    case 1 -> { type = StepType.TIP; dir = Direction.NORTH; }
                    case 2 -> { type = StepType.JUMP; dir = Direction.NORTH; }
                    case -1 -> { type = StepType.TIP; dir = Direction.SOUTH; }
                    case -2 -> { type = StepType.JUMP; dir = Direction.SOUTH; }
                    default -> throw new InvalidParameterException("Encoding is invalid");
                } break;
            case 1: type = StepType.TIP; dir = Direction.EAST; break;
            case 2: type = StepType.JUMP; dir = Direction.EAST; break;
            case -1: type = StepType.TIP; dir = Direction.WEST; break;
            case -2: type = StepType.JUMP; dir = Direction.WEST; break;
            default: throw new InvalidParameterException("Encoding is invalid");
        }
    }

    Step() {
        type = END;
    }

    /**
     * @return diceLoc; Location of the dice at the dice preceding the step.
     */
    public Location getStartLoc() {
        return diceLoc;
    }

    /**
     * @return dir; The direction the step in made in.
     */
    public Direction getDir() {
        return dir;
    }

    /**
     * @return type; The step type.
     */
    public StepType getType() {
        return type;
    }

    /**
     * @return end location of the dice after the step is applied.
     */
    public Location getEndLoc() {

        assert type != END;

        int x = diceLoc.x;
        int y = diceLoc.y;
        int move = type.isTip()?1:2;

        switch (dir) {
            case UP, DOWN -> throw new InvalidParameterException(
                    "The Step class does not allow Direction.UP and Direction.DOWN as directions"
            );
            case WEST -> x -= move;
            case EAST -> x += move;
            case NORTH -> y += move;
            case SOUTH -> y -= move;
        }

        Location newLoc = new Location(x, y);

        return newLoc;
    }

    /**
     * Get the 'middle' location of a JUMP step. This is the location on the
     * board that the move jumps over.
     * @return the middle location
     */
    public Location getMidLoc() {

        assert type == JUMP;

        int x = diceLoc.x;
        int y = diceLoc.y;

        switch (dir) {
            case WEST -> x -= 1;
            case EAST -> x += 1;
            case NORTH -> y += 1;
            case SOUTH -> y -= 1;
        }

        return new Location(x, y);
    }

    /**
     * Determines whether a step is well formed. This means it is of the form
     * [position][position], where the [position] substring is a two character
     * string encoding a position on the board.
     * @param str the String to check
     * @return true if the String is valid, false otherwise
     */
    public static boolean isStepWellFormed(String str) {
        return  str != null &&
                str.length() == 4 &&
                Location.isLocationWellFormed(str.substring(0, 2)) &&
                Location.isLocationWellFormed(str.substring(2, 4));
    }

    // TODO Note to @Olivia: You had assigned isStepValid
    //  to yourself but I've now done it in a different class.
    //  It also had to be done in the State class as steps are only valid
    //  in the context of the board.

    /**
     * Returns a step as an encoding string.
     *
     * @return a string that encodes the step
     */
    public String toEncoding() {
        return diceLoc.toEncoding() + getEndLoc().toEncoding();
    }

    /**
     * @return the step represented as string
     */
    @Override
    public String toString() {
        return "Step ("+diceLoc.toEncoding()+" to "+ getEndLoc().toEncoding()
                +") with type " + type + " and direction " + dir;
    }
}