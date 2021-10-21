package comp1140.ass2.gui;

import comp1140.ass2.model.*;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

import java.util.Stack;

/**
 * @author Zack and Andrew
 */
public class GameScene extends Scene implements UIDelegate {

    private final Game game;

    /* Viewer dimensions */
    private static final int GAME_WIDTH = 933;
    private static final int GAME_HEIGHT = 700;

    /* UI elements */
    private final Group setting = new Group();  // Background elements
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button
    private final DieNet dieNet = new DieNet(); // Dice net on panel
    private final BoardUI boardUI = new BoardUI(this, 60, 40, dieNet); // Contains dice on board
    private final StateText stateText = new StateText(); // Group of text that is state-sensitive.
    private final StatusLabel statusLabel = new StatusLabel(null); // Label that displays the status of the turn
    private final DoneButton doneButton = new DoneButton(this);
    public final UndoButton undoButton = new UndoButton(this);

    private State state;
    private final Agent whiteAgent;
    private final Agent blackAgent;
    private final Stack<State> history = new Stack<>(); // A record of the previous states

    /**
     * Construct a GameScene. Takes the same arguments as the superclass, but
     * also has functionality to draw the game on the board.
     * @param root the root Group of the scene
     * @param whiteAgent the agent for the white player
     * @param blackAgent the agent for the black player
     * @param isPur true if the game is of the Pur variant, false otherwise
     */
    public GameScene(Group root, Agent whiteAgent, Agent blackAgent, boolean isPur, Game game) {
        super(root, GAME_WIDTH, GAME_HEIGHT);
        this.setFill(Color.rgb(97, 175, 255));
        this.game = game;
        root.getChildren().add(setting);
        makeSetting();

        this.whiteAgent = whiteAgent;
        this.blackAgent = blackAgent;
        this.state = new State(isPur);

        // Pre-load fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        getStylesheets().add(fontURL);
        getStylesheets().add(getClass().getResource("css/viewer.css").toString());

        // Add UI elements
        root.getChildren().addAll(boardUI, dieNet, stateText,
                statusLabel, doneButton, viewModeButton,
                new PanelHeadingLabel("View Mode", 125),
                undoButton);

        // Set-up scene
        update();

        // If a click is not consumed and reaches this point, deselect everything
        setOnMouseClicked(e -> boardUI.deselectAll());

        doneButton.setText(isPur ? "Done" : "Pass");

        enactTurn();
    }

    /**
     * Creates the setting for the scene by placing background.
     */
    private void makeSetting() {
        Image backgroundImage = new Image(getClass().getResource("assets/gameBackground2.png").toString());
        ImageView backgroundIV = new ImageView(backgroundImage);
        backgroundIV.setFitWidth(getWidth());
        backgroundIV.setFitHeight(getHeight());
        backgroundIV.setSmooth(true);

        MenuButton homeButton = new MenuButton("homeButton", 70, getHeight()-70);
        homeButton.setOnMouseClicked(e -> {
            game.launchHome();
        });

        setting.getChildren().addAll(backgroundIV, homeButton);
    }

    /**
     * Enact the next turn of the game. This will either involve setting up
     * BoardUI to receive a move or getting a move from the AI and enacting
     * it on the board.
     */
    private void enactTurn() {

        if (state.getCurrentTurn() == Turn.GAMEOVER)
            throw new IllegalArgumentException("Cannot enact a turn; the game is over.");

        Agent agent = agentForTurn(state.getCurrentTurn());
        statusLabel.updateForAgent(agent);

        if (agent.getAi() == null) { // Human player
            if (state.getLegalSteps().size() == 0) {
                doneButton.setText("Pass");
                doneButton.setDisable(false);
            }
            boardUI.setInteractive(true);
            undoButton.setDisable(history.size() == 0);
        } else { // AI player
            new Thread(() -> {
                Move move = agent.getAi().getMoveForState(state);
                Die die = move.isPass() ? null : state.getBoard().getPieceAt(move.startLoc());
                WarOutcome outcome = state.applyMove(move);
                Platform.runLater(() -> boardUI.playMove(move, () -> {
                    if (state.getCurrentTurn() != Turn.GAMEOVER) enactTurn();
                    else {
                        // TODO Make a better GameOver display, maybe include scores
                        //  and an option to exit (needs to be refactored to do this
                        //  in both places)
                        statusLabel.updateForResult(state.getResult());
                    }
                }, die, outcome));
            }).start();
        }

    }

    private Agent agentForTurn(Turn turn) {
        if (turn == Turn.GAMEOVER) throw new IllegalArgumentException("The game is over.");
        return turn == Turn.WHITE_TURN ? whiteAgent : blackAgent;
    }

    /**
     * Called when the user has selected the done button on the scene or when
     * the UI automatically finishes a move for the user. In this case, the
     * user is either passing (if they haven't made a move yet) or finishing
     * a move with the END step.
     */
    public void finishMove() {
        save();
        boardUI.setInteractive(false);
        undoButton.setDisable(true);
        if (state.isFirstStep()) state.applyMove(Move.PASS);
        else state.applyStep(new Step());
        smallUpdate();
        if (state.getCurrentTurn() != Turn.GAMEOVER) enactTurn();
        else {
            // TODO Make a better GameOver display, maybe include scores
            //  and an option to exit (needs to be refactored to do this
            //  in both places)
            statusLabel.updateForResult(state.getResult());
        }
    }

    /**
     * Update the full UI for the game.
     */
    @Override
    public void update() {
        boardUI.update();
        smallUpdate();
    }

    /**
     * Update the UI for the game, but avoid refreshing the whole board.
     * This is used because it is less costly than a full update.
     */
    public void smallUpdate() {
        stateText.update(state);
        doneButton.setDisable(!state.canEnd());
        doneButton.setText(state.isPur ? "Done" : "Pass");
    }

    /**
     * Saves the current state to the history stack and updates the done button
     */
    public void save() {
        history.push(state.deepCopy());
    }

    /**
     * Undo and go back to the previously saved state on the stack
     */
    public void undo() {
        boardUI.setInteractive(false);
        state = history.pop();
        while (!state.isFirstStep())
            state = history.pop();
        undoButton.setDisable(true);
        update();
        enactTurn();
    }

    @Override
    public State getState() {
        return state;
    }

    @Override
    public boolean isViewClassic() {
        return viewModeButton.getIsViewClassic();
    }

    @Override
    public void setIsClassic(boolean isClassic) {
        stateText.update(state);
        boardUI.setIsClassic(isClassic);
    }
}
