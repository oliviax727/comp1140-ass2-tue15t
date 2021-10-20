package comp1140.ass2.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Tally {
    Map<String, Integer> tally = new LinkedHashMap<>();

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
            if (tally.get(key) < 3) {
                tally.replace(key, tally.get(key) + 1);
            } else {
                state.autoDraw();
                return true;
            }
        } else {
            tally.put(key, 1);
        }
        return false;
    }
}
