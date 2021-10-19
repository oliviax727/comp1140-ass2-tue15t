package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.State;

public abstract class TimedAI extends AI {

    StandardHeuristic heuristic = new StandardHeuristic();
    final int timeout = 2000;

    public abstract Move getMoveForState(State state);

}
