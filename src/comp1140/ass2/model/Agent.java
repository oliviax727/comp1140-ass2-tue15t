package comp1140.ass2.model;

import comp1140.ass2.controller.MoveMaker;

public class Agent {
    private final Player player = null;
    private final MoveMaker moveMaker = null;
    private final String name = null;

    /**
     * Given a player, moveMaker, and name, construct the corresponding Agent.
     *
     * @param player Black or white
     * @param moveMaker Part that decides the move
     * @param name Name of the player (e.g. AI)
     */
    Agent(Player player, MoveMaker moveMaker, String name) {}

    /**
     * @return String representation of Agent
     */
    @Override
    public String toString() {
        return "";
    }

    /**
     * @return player
     */
    public Player getPlayer() {
        return null;
    }

    /**
     * @return Name of player (name)
     */
    public String getName() {
        return null;
    }

    /**
     * Given a current game state, it will return a step (move) for the Agent to play.
     *
     * @param state Current game state
     * @return Step (move) decided by Agent
     */
    public Step getStep(State state) {
        return null;
    }
}
