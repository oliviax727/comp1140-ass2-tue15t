package comp1140.ass2.controller;

import comp1140.ass2.model.Step;
import comp1140.ass2.model.State;

public interface MoveMaker {
    /**
     * Given a current game state, it will return a step (move) for an Agent to play.
     *
     * @param gameState Current game state
     * @return Step (move) decided by Agent
     */

    Step getStep(State gameState, int maxTime);
}
