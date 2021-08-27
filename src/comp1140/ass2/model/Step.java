package comp1140.ass2.model;

// Represents a single step (or the end of a move)
public class Step {
    Location diceLoc; // Location of the dice at the dice preceding the step.
    Direction dir; // The direction the step in made in.
    // boolean finishMoveAfterStep; // Whether they will finish their move after the current step. (possible field)

    // A tipping step
    static class TipStep extends Step {}

    // A jumping step
    static class JumpStep extends Step {}

    // Ending the current move
    static class EndMove extends Step {}

    /**
     * @return diceLoc; Location of the dice at the dice preceding the step.
     */
    public Location getLoc() {
        return null;
    }

    /**
     * @return dir; The direction the step in made in.
     */
    public Direction getDir() {
        return null;
    }

    // toString() for debugging
    @Override
    public String toString() {
        return "";
    }

    // Creates a step based on a decoding string
    public static Step decode(Step encoding) {
        //TODO Step Decoding
        return null;
    }

    // Returns a step as an encoding string
    public static String encode(Step step) {
        //TODO Step Encoding
        return "";
    }
}