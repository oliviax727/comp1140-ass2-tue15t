package comp1140.ass2.model;

import java.security.InvalidParameterException;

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
    private StepType type; // The type of step involved

    /**
     * Creates a step based on a string
     *
     * @param encoding The string representing the step
     */
    public Step(String encoding) {
        assert stepStringValid(encoding);

        diceLoc = new Location(encoding.substring(0, 2));
        Location endLoc = new Location(encoding.substring(2, 4));

        int xdist = diceLoc.distance(endLoc, true);
        int ydist = diceLoc.distance(endLoc, false);

        switch (xdist) {
            case 0:
                switch (ydist) {
                    case 0 -> type = StepType.END;
                    case 1 -> { type = StepType.TIP; dir = Direction.WEST; }
                    case 2 -> { type = StepType.JUMP; dir = Direction.WEST; }
                    case -1 -> { type = StepType.TIP; dir = Direction.EAST; }
                    case -2 -> { type = StepType.JUMP; dir = Direction.EAST; }
                } break;
            case 1: type = StepType.TIP; dir = Direction.NORTH; break;
            case 2: type = StepType.JUMP; dir = Direction.NORTH; break;
            case -1: type = StepType.TIP; dir = Direction.SOUTH; break;
            case -2: type = StepType.JUMP; dir = Direction.SOUTH; break;
        }
    }

    Step() {
        type = StepType.END;
    }

    /**
     * @return diceLoc; Location of the dice at the dice preceding the step.
     */
    public Location getLoc() {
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
    public Location getEndLocation() {
        int x = diceLoc.x;
        int y = diceLoc.y;
        int move = type.isTip()?1:2;

        switch (dir) {
            case UP, DOWN -> throw new InvalidParameterException(
                    "The tip step class does not allow Direction.UP and Direction.DOWN as directions"
            );
            case NORTH -> x -= move;
            case SOUTH -> x += move;
            case EAST -> y += move;
            case WEST -> y -= move;
        }

        Location newLoc = new Location(x, y);
        assert (newLoc.onBoard());
        return null;
    }

    public static boolean stepStringValid(String str) {
        // FIXME need to account for the fact than only tip/jump steps exist (Olivia)
        return  str != null && str.length() == 4
                && Location.isValidString(str.substring(0, 2))
                && Location.isValidString(str.substring(2, 4));
    }

    /**
     * Returns a step as an encoding string.
     *
     * @return a string that encodes the step
     */
    public String toEncoding() {
        return diceLoc.toEncoding() + getEndLocation().toEncoding();
    }

    @Override
    public String toString() {
        return "Step ("+diceLoc.toEncoding()+" to "+getEndLocation().toEncoding()
                +") with type " + type + " and direction " + dir;
    }
}