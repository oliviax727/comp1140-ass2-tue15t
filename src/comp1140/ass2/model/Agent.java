package comp1140.ass2.model;

import comp1140.ass2.ai.AI;

/**
 * Stores an AI and the player that they are playing as.
 * @author everyone
 */
public class Agent {
    private final Player player; // Black or white
    private final AI ai; // Code used to make a move, e.g. AI5, or null if the player is human

    /**
     * Given a player, moveMaker, and name, construct the corresponding Agent.
     *
     * @param player Black or white
     * @param ai AI class that decides the move
     * @author Olivia
     */
    public Agent(Player player, AI ai) {
        this.player = player;
        this.ai = ai;
    }

    /**
     * @return String representation of Agent
     * @author Olivia
     */
    @Override
    public String toString() { return "Agent playing as "+player; }

    /**
     * @return player
     * @author Olivia
     */
    public Player getPlayer() { return player; }

    /**
     * @return The AI of the agent
     * @author Zack
     */
    public AI getAi() {
        return ai;
    }
}
