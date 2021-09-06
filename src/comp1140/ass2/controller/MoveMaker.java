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

    // Zack has ideas for this design.
    // This should (eventually) be changed to
    // void makeStep(State gameState, (void (Step step)) callback)
    // See https://www.baeldung.com/java-8-functional-interfaces for how we make the callback type
    Step getStep(State gameState, int maxTime);

    MoveMaker BASIC_AI = new AI("nomove");
    MoveMaker DEF_PLAYER = new Person();
}
