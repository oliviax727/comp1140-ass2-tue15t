package comp1140.ass2.model;

import java.util.*;

/**
 * Describes the outcome of a collection of battles occurring after a Contra
 * turn.
 * @author Zack
 */
public class WarOutcome {

    public List<BattleOutcome> battles = new ArrayList<>();

    /**
     * Describes the outcome of a single battle
     * @author Zack
     */
    public static class BattleOutcome {

        public Location location;
        public int scoreAgainst;
        public boolean didLose;

        BattleOutcome(Location location, int scoreAgainst, boolean didLose) {
            this.location = location;
            this.scoreAgainst = scoreAgainst;
            this.didLose = didLose;
        }

    }

}
