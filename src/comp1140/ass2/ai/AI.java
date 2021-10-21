package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.State;

/**
 * @author Zack
 */
public abstract class AI {

    /**
     * Get a move for a particular state
     * @param state the state to get a move for
     */
    public abstract Move getMoveForState(State state);

}
