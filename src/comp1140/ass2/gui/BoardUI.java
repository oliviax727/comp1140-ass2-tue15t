package comp1140.ass2.gui;

import comp1140.ass2.model.*;
import javafx.application.Platform;
import javafx.scene.Group;

import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Group for the dice on the board. However, this does not render the 'board' itself,
 * which is instead apart of the background.
 * @author Andrew and Zack
 */
public class BoardUI extends Group {
    /* Board dimensions */
    private static final int HOLE_SIZE = 58;
    private static final int BOARD_EDGE = 17;
    private static final int HOLE_SPACING = 10;
    private static final int DIE_SIZE = 50;

    private final UIDelegate delegate;

    private final DieUI[][] pieces = new DieUI[7][7];

    /**
     * Constructs a board that contains dice on it.
     * @param x the x-coordinate to place the board
     * @param y the y-coordinate to place the board
     * @param delegate the delegate to call when die events happen
     * @param net the DieNet that the dice should update
     * @author Andrew, modified by Zack
     */
    BoardUI (UIDelegate delegate, int x, int y, DieNet net) {
        super();
        this.delegate = delegate;

        // Set up the dice
        for (int col = 0; col < 7; col++) {
            for (int row = 0; row < 7; row++) {
                DieUI dieUI = new DieUI(null, this, true, DIE_SIZE, true, net, true);
                dieUI.setTranslateX(BOARD_EDGE + HOLE_SIZE/2.0 + col*(HOLE_SIZE+HOLE_SPACING)+x);
                dieUI.setTranslateY(BOARD_EDGE + HOLE_SIZE/2.0 + (6-row)*(HOLE_SIZE+HOLE_SPACING)+y);
                pieces[col][row] = dieUI;
                getChildren().add(dieUI);
            }
        }
        update();
    }

    /**
     * Update every die on the board by looping through the locations.
     * This will also remove any current selection by calling deselectAll()
     * @author Andrew, modified by Zack
     */
    public void update() {
        deselectAll();
        State state = delegate.getState();
        Board board = state == null ? new Board() : state.getBoard();
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                pieces[x][y].setDie(board.getPieceAt(new Location(x, y)));
                if (pieces[x][y].isViewClassic() != delegate.isViewClassic())
                    pieces[x][y].setIsViewClassic(delegate.isViewClassic());
            }
        }
    }

    /**
     * Deselects all the dice and then updates the interactivity of the dice.
     * @param interactive true if the board should be interactive, false
     *                    otherwise
     * @author Zack
     */
    public void setInteractive(boolean interactive) {
        deselectAll();
        updateInteractivity(interactive);
    }

    /**
     * Sets whether or not the dice on the board should respond to clicks
     * from the user. This will set all the dice to be interactive that
     * are owned by the player who's turn it is if the value passed is true.
     * If it is false, then all the dice will be made non-interactive
     * @param interactive true if the dice with the right owners should be
     *                    interactive, false otherwise
     */
    private void updateInteractivity(boolean interactive) {
        State state = delegate.getState();
        for (int x = 0; x < 7; x++)
            for (int y = 0; y < 7; y++)
                if (pieces[x][y].getDie() != null)
                    pieces[x][y].setInteractive(
                            interactive &&
                                    pieces[x][y].getDie().owner == Player.toPlayer(state.getCurrentTurn())
                    );
    }

    /**
     * Called when a die has been clicked. This will only
     * be called by an interactive die. Different things will happen
     * depending on the state of the UI.
     * @param dieUI the DieUI object that has been clicked
     */
    public void dieClicked(DieUI dieUI) {

        State state = delegate.getState();

        if (dieUI.isSelected()) { // If the die is already selected, deselect everything
            deselectAll();
        } else if (dieUI.isPotential()) { // They have selected a step to make

            // Save the current state so that the user can undo
            ((GameScene) delegate).save();

            // Apply the step to the state
            Step step = dieUI.getPotentialStep();
            WarOutcome outcome = delegate.getState().applyStep(step);

            // Make the potential die an actual die
            dieUI.setPotentialStep(null);

            // Remove the die where the move originated and add the one where it
            //  ended.
            Location initialLoc = step.getStartLoc();
            pieces[initialLoc.x][initialLoc.y].setDie(null);

            deselectAll(); // Reset all the board's contents

            if (outcome != null) {
                setInteractive(false);
                ((GameScene) delegate).undoButton.setDisable(true);
                // Update the adjacent and moved dice for when Contra battles happen
                new Thread(() -> {
                    try { TimeUnit.MILLISECONDS.sleep(500); }
                    catch (InterruptedException e) { e.printStackTrace(); }
                    Platform.runLater(() -> showWar(outcome, ((GameScene) delegate)::finishMove));
                }).start();
            } else {
                // Update the GameScene, noting that the board has already been updated
                // The cast is safe because ViewerScene will never make the board interactive
                ((GameScene) delegate).smallUpdate();

                if (delegate.getState().getLegalSteps().size() == 1)
                    // If there is only the END step left, apply it automatically
                    // The cast is safe because ViewerScene will never make the board interactive
                    ((GameScene) delegate).finishMove();
                else
                    // If there are more steps left, then automatically "click" the
                    //  die again to be ready for another move.
                    dieClicked(dieUI);
            }

        } else { // They have picked a new die to move

            deselectAll(); // Deselect everything first

            // Get the steps from that location
            Location clickedLoc = getLocationOfDie(dieUI);
            Set<Step> steps = state.getLegalStepsFromLoc(clickedLoc);

            // Remove the END steps
            steps.removeIf(step -> step.getType().isEnd());

            // Don't do anything if they can't make any steps
            if (steps.size() == 0) return;

            // Select the die
            dieUI.setSelected(true);

            // For each possible step, display it on the board as a possibility
            for (Step step : steps) {
                Location loc = step.getEndLoc();
                Die dieCopy = dieUI.getDie().deepCopy();
                if (step.getType() == Step.StepType.TIP) dieCopy.tipTo(step.getDir());
                pieces[loc.x][loc.y].setDie(dieCopy);
                pieces[loc.x][loc.y].setPotentialStep(step);
            }

            // This sets all the dice that have just been created to be interactive.
            // This just refreshes the status. Note that the board must have been
            // in interactive mode as one of the dice got clicked.
            updateInteractivity(true);

        }

    }

    /**
     * Get the location of a die by searching through the array.
     * @param die the die to determine the location of
     * @return the location of the die
     * @author Zack
     */
    private Location getLocationOfDie(DieUI die) {
        for (int x = 0; x < 7; x++)
            for (int y = 0; y < 7; y++)
                if (pieces[x][y] == die)
                    return new Location(x, y);
        throw new RuntimeException("Could not find the requested DieUI object");
    }

    /**
     * Deselects all the dice on the board and removes the "potential" dice
     */
    public void deselectAll() {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                if (pieces[x][y].isPotential()) {
                    // The die needs to be set first so that the opacity change
                    //  gets done after the animation - see the EDGE CASE
                    // comment in setPotentialStep.
                    pieces[x][y].setDie(null);
                    pieces[x][y].setPotentialStep(null);
                }
                pieces[x][y].setSelected(false);
            }
        }
    }

    /**
     * @param isClassic true if the dice should be classic, false otherwise
     */
    public void setIsClassic(boolean isClassic) {
        for (int x = 0; x < 7; x++)
            for (int y = 0; y < 7; y++)
                pieces[x][y].setIsViewClassic(isClassic);
    }

    /**
     * Animate the action of a move on the board by updating the pieces at
     * the location of each step in the move sequentially.
     * @param move the move to play
     * @param callback a function to call after the move is done
     * @param die the die to animate as making the move
     * @param outcome the outcome of a Contra battle, if one occurred
     */
    public void playMove(Move move, Runnable callback, Die die, WarOutcome outcome) {

        if (move.isPass()) {
            callback.run();
            return;
        }

        if (outcome == null)
            playMoveFromStep(move, callback, 0, die);
        else
            playMoveFromStep(move,() -> showWar(outcome, callback), 0, die);

    }

    /**
     * Display the outcome of a series of Contra battles in the UI
     * @param outcome the WarOutcome object corresponding to the battle that happened
     * @param callback a Runnable to call after the animation is done
     */
    private void showWar(WarOutcome outcome, Runnable callback) {
        for (int i = 0; i < outcome.battles.size(); i++) {
            WarOutcome.BattleOutcome battle = outcome.battles.get(i);
            Location loc = battle.location;
            pieces[loc.x][loc.y].showBattle(
                    battle.scoreAgainst,
                    battle.didLose,
                    // On one of the battles, we need to finish
                    //  the move after it's done
                    i == 0 ? callback : () -> {}
            );
        }
    }

    /**
     * Play the move from a given step number as described in the function above.
     * If the step is an END step, this will simply call the callback.
     * @param move the move to play
     * @param callback the callback to call after the move is done
     * @param stepNum the step number to play the move from
     * @param die the die to animate in after each step
     */
    private void playMoveFromStep(Move move, Runnable callback, int stepNum, Die die) {

        Step step = move.getStep(stepNum);

        if (step.getType().isEnd()) {
            callback.run();
            return;
        }

        Location start = step.getStartLoc();
        Location end = step.getEndLoc();
        pieces[end.x][end.y].setDie(die);
        pieces[start.x][start.y].setDie(null, () -> {
            try { TimeUnit.MILLISECONDS.sleep(400); }
            catch (InterruptedException e) { e.printStackTrace(); }
            playMoveFromStep(move, callback, stepNum + 1, die);
        });

    }

}
