package comp1140.ass2.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Keeps track of states that have been reached so that a draw can be made.
 * Used by the State class.
 * @author Olivia, small additions by Zack
 */
public class Tally {
    private final Map<String, Integer> tally;

    public Tally() { tally = new LinkedHashMap<>(); }

    public Tally(Tally tally) { this.tally = new LinkedHashMap<>(tally.tally); }

    /**
     * Adds a state to the tally and checks if the same state has been reached.
     *
     * @param state the state to be added to the tally
     * @return whether the state in question has been reached multiple times
     * @author Olivia
     */
    public boolean addState(State state) {
        String key = state.toEncoding();
        if (tally.containsKey(key)) {
            if (tally.get(key) < 2) {
                tally.replace(key, tally.get(key) + 1);
            } else {
                return true;
            }
        } else {
            tally.put(key, 1);
        }
        return false;
    }
}
