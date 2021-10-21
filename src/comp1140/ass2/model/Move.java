package comp1140.ass2.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * A series of steps that comprise a move
 * @author everyone
 */
@SuppressWarnings({"unused", "StringConcatenationInLoop"})
public class Move {
    // List of steps comprising the move
    // If this has no steps in it, that means that the Move is a pass move
    protected ArrayList<Step> steps;

    /**
     * Constructor given a series of steps.
     *
     * @param steps a series of steps given in array form
     * @author Olivia
     */
    Move(Step[] steps) { this.steps = new ArrayList<>(Arrays.asList(steps)); }

    /**
     * Constructor given a series of steps.
     *
     * @param steps a series of steps given in array-list form
     * @author Olivia
     */
    Move(ArrayList<Step> steps) { this.steps = steps; }

    /**
     * Constructor given a series of steps.
     *
     * @param steps a series of steps given in list form
     * @author Olivia
     */
    Move(List<Step> steps) { this.steps = new ArrayList<>(steps); }

    /**
     * Creates a move based on a decoding string.
     *
     * @param move the encoded move string
     * @author Olivia, modified by Andrew and Zack
     */
    public Move(String move) {
        assert isWellFormed(move);

        ArrayList<Step> steps = new ArrayList<>();
        for (int i = 0; i < move.length()-2; i+=2) {
            steps.add(new Step(move.substring(i, i+4)));
        }
        steps.add(new Step());
        this.steps = steps;
    }

    /**
     * Construct an empty move. Note that technically this is the same as
     * Move.PASS, but semantically different. It also returns a new object
     * each time, which is important if steps are going to be added.
     * @author Zack
     */
    public Move() {
        this(new Step[0]);
    }

    /**
     * Determines if a move string is well formed according to the readme. That
     * is, it is made up of a sequence of valid steps.
     * @param move the string to check
     * @return true if the move is valid, false otherwise
     * @author Zack
     */
    public static boolean isWellFormed(String move) {
        if (move.length() < 4) return false;
        if (move.length() % 2 != 0) return false;
        for (int i = 0; i < move.length() - 2; i += 2)
            if (!Step.isStepWellFormed(move.substring(i, i+4))) return false;
        return true;
    }

    public static Move PASS = new Move(new Step[0]);

    /**
     * @return true if the move represents a pass, false otherwise
     */
    public boolean isPass() {
        return steps.size() == 0;
    }

    /**
     * @return whether the move is complete or not
     */
    public boolean isComplete() {
        if (isPass()) return true;
        return steps.get(steps.size() - 1).getType().isEnd();
    }

    /**
     * @return A step at a specified point
     * @author Zack
     */
    public Step getStep(int index) {
        return steps.get(index);
    }

    /**
     * @return The size of the move, including the ending step
     * @author Zack
     */
    public int getMoveLength() {
        return steps.size();
    }

    /**
     * @return the start location of the move
     * @author Zack
     */
    public Location startLoc() {
        return getStep(0).getStartLoc();
    }

    /**
     * @return the end location of the move
     * @author Zack
     */
    public Location endLoc() {
        // This is -2 because we don't want the END step
        return getStep(getMoveLength() - 2).getEndLoc();
    }

    /**
     * Appends a new step to the end.
     *
     * @param step the new step to be added
     * @author Zack
     */
    public void addStep(Step step) {
        steps.add(step);
    }

    /**
     * Reverses the list of moves
     *
     * @author Olivia
     */
    public void reverseSteps() {
        Collections.reverse(steps);
    }

    /**
     * Creates an encoding string based on the move.
     *
     * @return encoding; the encoded move string
     * @author Olivia, modified by Andrew
     */
    public String toEncoding() {

        String encoding = steps.get(0).getStartLoc().toEncoding();
        for (Step step: steps) {
            if (!step.getType().isEnd())
                encoding += step.getEndLoc().toEncoding();
        }
        return encoding;
    }

    @Override
    public String toString() {
        String str = "";
        for (Step s: steps) {
            str += s.toString();
        }
        return "Move with Steps: " + str;
    }
}