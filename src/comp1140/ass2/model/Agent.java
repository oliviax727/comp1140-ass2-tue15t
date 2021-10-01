package comp1140.ass2.model;

import comp1140.ass2.ai.MoveMaker;

public class Agent {
    private final Player player; // Black or white
    private MoveMaker moveMaker; // Code used to make a move, e.g. AI5, Human...
    private final String name; // Player name
    private int moveTime; // Maximum amount of time per turn. If <= 0, then infinite time is allowed

    /**
     * Given a player, moveMaker, and name, construct the corresponding Agent.
     *
     * @param player Black or white
     * @param moveMaker Part that decides the move
     * @param name Name of the player (e.g. AI)
     * @author Olivia
     */
    public Agent(Player player, MoveMaker moveMaker, String name) {
        this.player = player;
        this.moveMaker = moveMaker;
        this.name = name;
    }

    /**
     * Set the maximum amount of time the player can decide a move
     * @param moveTime the amount of time
     * @author Olivia
     */
    public void setMoveTime(int moveTime) { this.moveTime = moveTime; }

    /**
     * @return String representation of Agent
     * @author Olivia
     */
    @Override
    public String toString() { return "Agent "+name+" playing as "+player; }

    /**
     * @return player
     * @author Olivia
     */
    public Player getPlayer() { return player; }

    /**
     * @return Name of player (name)
     * @author OLivia
     */
    public String getName() {
        return name;
    }

    public void setMoveMaker(MoveMaker moveMaker) {
        this.moveMaker = moveMaker;
    }
}
