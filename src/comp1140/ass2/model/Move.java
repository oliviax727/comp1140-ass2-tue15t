package comp1140.ass2.model;
package java.util.List;

public class Move {
    Location diceLoc;
    List<Step> steps;

    class Step {
        boolean finishMoveAfterStep;
        Direction dir;

        static class TipStep extends Step {}
        static class JumpStep extends Step {}
        static class Pass extends Step {}

        public Direction getDir() {
            return null;
        }
    }
    

    public Location getLoc() {
        return null;
    }

    @Override
    public String toString() {
        return "";
    }

}
