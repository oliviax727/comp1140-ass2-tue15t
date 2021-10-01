package comp1140.ass2.gui;

import comp1140.ass2.ai.MoveMaker;
import comp1140.ass2.model.Agent;
import comp1140.ass2.model.Die;
import comp1140.ass2.model.Move;
import comp1140.ass2.model.State;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.function.Consumer;

/**
 * @author Zack and Andrew
 * TODO make abstract class BoardScene
 */
public class GameScene extends Scene implements MoveMaker, UIDelegate {

    private static final int BOARD_X = 60;
    private static final int BOARD_Y = 40;

    private final Group root;

    /* UI elements */
    private final Group setting = new Group();  // Background elements
    private BoardUI boardUI = new BoardUI(); // Contains dice on board
    private DieNet dieNet = new DieNet(); // Dice net on panel
    private StateText stateText = new StateText(); // Group of text that is state-sensitive.
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button

    private final State state;
    private final Agent whiteAgent;
    private final Agent blackAgent;

    /**
     * Construct a GameScene. Takes the same arguments as the superclass, but
     * also has functionality to draw the game on the board.
     * @param root the root Group of the scene
     * @param width the width of the scene
     * @param height the height of the scene
     * @param whiteAgent the agent for the white player
     * @param blackAgent the agent for the black player
     * @param isPur true if the game is of the Pur variant, false otherwise
     */
    public GameScene(Group root, int width, int height, Agent whiteAgent, Agent blackAgent, boolean isPur) {
        super(root, width, height);

        this.root = root;
        this.whiteAgent = whiteAgent;
        this.blackAgent = blackAgent;
        this.state = new State(isPur);

        // Pre-load fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        getStylesheets().add(fontURL);
        getStylesheets().add(getClass().getResource("css/viewer.css").toString());

        // Add UI elements
        root.getChildren().addAll(setting, boardUI, dieNet, stateText);

        // Set-up scene
        makeSetting();
        updateBoard();
        updateStateText();
    }

    /**
     * Refreshes the dice on the board (boardUI) using the Viewer's current state.
     */
    private void updateBoard() {
        root.getChildren().remove(boardUI);
        if (state == null) boardUI = new BoardUI();
        else boardUI = new BoardUI(state.getBoard(), BOARD_X, BOARD_Y, viewModeButton.getIsViewClassic(), this);
        root.getChildren().add(boardUI);
    }

    /**
     * Refreshes the state-sensitive text (stateText) on the board using the Viewer's current state.
     */
    private void updateStateText() {
        root.getChildren().remove(stateText);
        stateText = state == null ? new StateText() : new StateText(state);
        root.getChildren().add(stateText);
    }

    /**
     * Creates the setting for the scene by placing background.
     */
    private void makeSetting() {
        Image backgroundImage = new Image(getClass().getResource("assets/gameBackground.png").toString());
        ImageView backgroundIV = new ImageView(backgroundImage);
        backgroundIV.setFitWidth(getWidth());
        backgroundIV.setFitHeight(getHeight());
        backgroundIV.setSmooth(true);
        setting.getChildren().add(backgroundIV);
    }

    /**
     * Handles a die being hovered over. Displays the net of this die in the
     * relevant UI element.
     *
     * @param die die under the mouse
     */
    @Override
    public void enteredDie(Die die) {
        root.getChildren().remove(dieNet);
        dieNet = new DieNet(die);
        root.getChildren().add(dieNet);
    }

    /**
     * Handles a die being hovered out of. Displays the empty "net" in the
     * relevant UI element
     */
    @Override
    public void exitedDie() {
        root.getChildren().remove(dieNet);
        dieNet = new DieNet();
        root.getChildren().add(dieNet);
    }

    /**
     * Update the UI for the game
     */
    @Override
    public void update() {
        updateBoard();
        updateStateText();
    }

    /**
     * Called when the UI needs to prompt the user for a move
     * @param gameState the state to make the move based on
     * @param callback the function to call with the completed move
     */
    @Override
    public void requestMove(State gameState, Consumer<Move> callback) {
        // TODO
    }
}
