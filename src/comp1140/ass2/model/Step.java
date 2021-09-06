package comp1140.ass2.model;

import java.security.InvalidParameterException;

// Represents a single step (or the end of a move)
public class Step {

    enum StepType {
        TIP, JUMP, END;
        public boolean isEnd() { return this == END; }
        public boolean isTip() { return this == TIP; }
    }

    private Location diceLoc; // Location of the dice at the dice preceding the step.
    private Direction dir; // The direction the step in made in.
    private StepType type;

    public Step(String encoding) {
        // TODO Step Decoding (Olivia)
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

    // Returns a step as an encoding string
    public String toEncoding() {
        // TODO Step Encoding (Olivia)
        return "";
    }

    // toString() for debugging
    @Override
    public String toString() {
        return "";
    }
}