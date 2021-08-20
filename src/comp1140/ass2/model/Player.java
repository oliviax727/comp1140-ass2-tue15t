package comp1140.ass2.model;

public enum Player implements Turn {
    BLACK,
    WHITE;
    Player otherPlayer() { return null; }
}
