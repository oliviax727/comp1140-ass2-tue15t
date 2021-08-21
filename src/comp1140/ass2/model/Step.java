package comp1140.ass2.model;

public class Step {
    Location diceLoc;
    Direction dir;
    boolean finishMoveAfterStep;

    static class TipStep extends Step {}
    static class JumpStep extends Step {}
    static class EndMove extends Step {}

    public Location getLoc() {
        return null;
    }

    public Direction getDir() {
        return null;
    }

    @Override
    public String toString() {
        return "";
    }
}