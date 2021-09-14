package comp1140.ass2.controller;

import comp1140.ass2.model.Step;
import comp1140.ass2.model.State;
import comp1140.ass2.model.Move;

import java.lang.reflect.Method;
import java.util.Map;

//TODO Prepare the AI class for development (Olivia - may need help)
// Yeah, Olivia, I (Zack) would like to design the interface between the AI/game
// and the rest of the program. See notes in MoveMaker about callbacks.

// Not sure what you're trying to do here Olivia, but I think different types
// should be subclasses, not different methods within this class. That
// goes against what an "object" is, I guess.
public class AI implements MoveMaker {

    Method aiType;

    AI(String aiType) {
        Class<?>[] args = new Class<?>[]{State.class, Integer.class};
        // this.aiType = this.getClass().getMethod("noMove", args);
    }

    /**
     * Given a current game state, it will return a step (move) for the AI to play.
     *
     * @param gameState Current game state
     * @return Step (move) decided by AI
     */
    @Override
    public Step getStep(State gameState, int maxTime) {
        final long start = System.currentTimeMillis();
        long end;
        do {
            end = System.currentTimeMillis();

        } while (end - start < maxTime);
        return null;
    }

    private Step runAI(State gameState, int generation) {
        return null;
    }

    private Step noMove() {
        return null;
    }

}
