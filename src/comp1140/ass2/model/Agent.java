package comp1140.ass2.model;

import comp1140.ass2.controller.MoveMaker;

public class Agent {
    private final Player player; // Black or white
    private final MoveMaker moveMaker; // Code used to make a move, e.g. AI5, Human...
    private final String name; // Player name
    private int moveTime; // Maximum amount of time per turn. If <= 0, then infinite time is allowed

    /**
     * Given a player, moveMaker, and name, construct the corresponding Agent.
     *
     * @param player Black or white
     * @param moveMaker Part that decides the move
     * @param name Name of the player (e.g. AI)
     */
    Agent(Player player, MoveMaker moveMaker, String name) {
        this.player = player;
        this.moveMaker = moveMaker;
        this.name = name;
    }

    // Set the maximum amount of time the player can decide a move
    public void setMoveTime(int moveTime) { this.moveTime = moveTime; }

    /**
     * @return String representation of Agent
     */
    @Override
    public String toString() { return "Agent "+name+" playing as "+player; }

    /**
     * @return player
     */
    public Player getPlayer() { return player; }

    /**
     * @return Name of player (name)
     */
    public String getName() {
        return name;
    }

    /**
     * Given a current game state, it will return a step (move) for the Agent to play.
     *
     * @param state Current game state
     * @return Step (move) decided by Agent
     */
    public Step getStep(State state) { return moveMaker.getStep(state, moveTime); }


    public static Agent defaultAI(Player player) {
        return new Agent(player, MoveMaker.BASIC_AI, "AI "+player.toString());
    }

    public static Agent defaultPlayer(Player player) {
        return new Agent(player, MoveMaker.DEF_PLAYER, player.toString());
    }
}
