package comp1140.ass2.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Move {
    // List of steps comprising the move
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
        assert move.length() % 2 == 0;

        ArrayList<Step> steps = new ArrayList<>();
        for (int i = 0; i < move.length()-2; i+=2) {
            steps.add(new Step(move.substring(i, i+4)));
        }
        steps.add(new Step());
        this.steps = steps;
    }

    /**
     * @return A step at a specified point
     * @author Zack
     */
    public Step getStep(int index) {
        return steps.get(index);
    }

    /**
     * @return The size of the move
     * @author Zack
     */
    public int getMoveLength() {
        return steps.size();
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
}