package comp1140.ass2.model;

import java.security.InvalidParameterException;
import java.util.Objects;

import static comp1140.ass2.model.Step.StepType.END;
import static comp1140.ass2.model.Step.StepType.JUMP;

// Represents a single step (or the end of a move)
public class Step {

    /**
     * Enum for step types.
     * @author Olivia, modified by Andrew
     */
    public enum StepType {
        TIP, JUMP, END;
        public boolean isEnd() { return this == END; }
        public boolean isTip() { return this == TIP; }
        public boolean isJump() { return this == JUMP; }
    }

    private Location startLoc; // Location of the dice at the dice preceding the step.
    private Direction dir; // The direction the step in made in.
    private final StepType type; // The type of step involved

    /**
     * Creates a step based on a string. This constructor assumes that the step
     * is valid in the context of the wider board (e.g. jump steps actually
     * jump over something), and asserts that it is valid in its own right
     * (e.g. the locations are the right distance apart, and the string is
     * well-formed).
     *
     * @param encoding The string representing the step
     * @author Whole group.
     */
    public Step(String encoding) {
        if (!isStepWellFormed(encoding))
            throw new InvalidParameterException("The encoding "+encoding+" is not well-formed.");

        Location startLoc = new Location(encoding.substring(0, 2));
        Location endLoc = new Location(encoding.substring(2, 4));

        // Because Java is annoying, create another step with the constructor
        //  and copy the values into this step.
        Step step = new Step(startLoc, endLoc);
        this.startLoc = step.startLoc;
        this.dir = step.dir;
        this.type = step.type;
    }

    /**
     * Constructs an ending step.
     * @author Zack
     */
    Step() {
        type = END;
    }

    /**
     * Constructs a non-ending step based on a starting location and a
     * direction.
     * @param startLoc the start location of the step
     * @param dir the direction the step is in
     * @param type TIP or JUMP corresponding to the type of step
     * @author Zack and Andrew
     */
    Step(Location startLoc, Direction dir, StepType type) {
        if (type == END) throw new InvalidParameterException("The 'type' parameter cannot be END.");
        if (!startLoc.onBoard()) throw new InvalidParameterException(
                "The 'startLoc' location is not on the board.");

        this.startLoc = startLoc;
        this.dir = dir;
        this.type = type;

        if (!getEndLoc().onBoard()) throw new InvalidParameterException(
                "The end location is not on the board.");
    }

    /**
     * Constructs a step given a start and ending location. This constructor
     * asserts that the locations are valid in terms of their distance from
     * each other.
     * @param start the start location of the step
     * @param end the end location of the step
     * @author Whole group.
     */
    public Step(Location start, Location end) {

        if (!start.onBoard()) throw new InvalidParameterException(
                "The 'start' location is not on the board.");
        if (!end.onBoard()) throw new InvalidParameterException(
                "The 'end' is not on the board.");

        startLoc = start;

        int xdist = start.distance(end, true);
        int ydist = start.distance(end, false);

        if (xdist != 0 && ydist != 0)
            throw new InvalidParameterException(
                    "Cannot construct a step between the given locations");

        switch (xdist) {
            case 0:
                switch (ydist) {
                    case 0 -> type = END;
                    case 1 -> { type = StepType.TIP; dir = Direction.NORTH; }
                    case 2 -> { type = StepType.JUMP; dir = Direction.NORTH; }
                    case -1 -> { type = StepType.TIP; dir = Direction.SOUTH; }
                    case -2 -> { type = StepType.JUMP; dir = Direction.SOUTH; }
                    default -> throw new InvalidParameterException(
                            "Cannot construct a step between the given locations");
                } break;
            case 1: type = StepType.TIP; dir = Direction.EAST; break;
            case 2: type = StepType.JUMP; dir = Direction.EAST; break;
            case -1: type = StepType.TIP; dir = Direction.WEST; break;
            case -2: type = StepType.JUMP; dir = Direction.WEST; break;
            default: throw new InvalidParameterException(
                    "Cannot construct a step between the given locations");
        }
    }

    /**
     * @return diceLoc; Location of the dice at the dice preceding the step.
     * @author Zack
     */
    public Location getStartLoc() {
        return startLoc;
    }

    /**
     * @return dir; The direction the step in made in.
     * @author Andrew
     */
    public Direction getDir() {
        return dir;
    }

    /**
     * @return type; The step type.
     * @author Olivia
     */
    public StepType getType() {
        return type;
    }

    /**
     * @return end location of the dice after the step is applied.
     * @author Zack and Olivia
     */
    public Location getEndLoc() {

        assert type != END;

        int x = startLoc.x;
        int y = startLoc.y;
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

        return new Location(x, y);
    }

    /**
     * Get the 'middle' location of a JUMP step. This is the location on the
     * board that the move jumps over.
     * @return the middle location
     * @author Zack
     */
    public Location getMidLoc() {

        assert type == JUMP;

        int x = startLoc.x;
        int y = startLoc.y;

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
     * @author Zack
     */
    public static boolean isStepWellFormed(String str) {
        return  str != null &&
                str.length() == 4 &&
                Location.isLocationWellFormed(str.substring(0, 2)) &&
                Location.isLocationWellFormed(str.substring(2, 4));
    }

    /**
     * Returns a step as an encoding string.
     *
     * @return a string that encodes the step
     * @author Olivia, modified by Zack
     */
    public String toEncoding() {
        if (type != END){
            return startLoc.toEncoding() + getEndLoc().toEncoding();
        } else {
            return "";
        }
    }

    /**
     * @return the step represented as string
     * @author Andrew
     */
    @Override
    public String toString() {
        return  (type != END) ? toEncoding() : "End.";

        // Long form below
        /*
        if (type != END) {
            return "Step (" + startLoc.toEncoding() + " to " + getEndLoc().toEncoding()
                    + ") with type " + type + " and direction " + dir;
        } else {
            return "Ending Step";
        }
         */
    }

    /**
     * Hash-code for class.
     * @return hashcode
     * @author Andrew
     */
    @Override
    public int hashCode() {
        return Objects.hash((type != END) ? toEncoding() : "End.");
    }

    /**
     * Equality method
     * @param other other step
     * @return Is equal
     * @author Andrew.
     */
    @Override
    public boolean equals(Object other) {
        if (other instanceof Step)
            return this.toString().equals(other.toString());
        return false;
    }
}