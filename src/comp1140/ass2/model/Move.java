package comp1140.ass2.model;

public class Move {
    int x;
    int y;
    Direction dir;

    static class TipMove extends Move {}
    static class JumpMove extends Move {}

}
