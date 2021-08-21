package comp1140.ass2.model;

public class State {

    private Board board;
    private Turn currentTurn;
    private final Agent blackAgent = null;
    private final Agent whiteAgent = null;
    private boolean isFirstStep; //useful for deciding if you are allowed to jump step, or finish your move

    private static Board initialBoard;

    State(Agent blackAgent, Agent whiteAgent) {

    }

    public Board getBoard() {
        return null;
    }

    public Turn getCurrentTurn() {
        return null;
    }

    public Agent getBlackAgent() {
        return null;
    }

    public Agent getWhiteAgent() {
        return null;
    }

    public void applyStep(Step step) {}

    public Step[] getLegalMoves() { return null; }

    public boolean isGameOver() {
        return false;
    }

    public Result getResult() {
        assert isGameOver();
        return null;
    }

    public boolean isDraw() { return false; }

    public Player getWinner() { return null; }

    public int getScore() {
        return 0;
    }

    @Override
    public String toString() {
        return "";
    }
}
