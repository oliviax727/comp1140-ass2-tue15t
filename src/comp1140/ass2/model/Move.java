package comp1140.ass2.model;
package java.util.*;

public class Move {
    Location diceLoc;
    List<Step> steps;

    static class Step {
        boolean finishMoveAfterStep;
        Direction dir;
    }
    static class TipStep extends Step {}
    static class JumpStep extends Step {}
    static class Pass extends Step {}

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
