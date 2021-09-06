package comp1140.ass2.model;

// Represents a single step (or the end of a move)
public class Step {

    enum StepType {
        TIP, JUMP, END;
        public boolean isEnd() { return this == END; }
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

    public Location getEndLocation() {
        // Remember to assert it is actually on the board.
        // E.G. // assert (newLoc.onBoard());
        // TODO getEndLocation (whoever needs it first)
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