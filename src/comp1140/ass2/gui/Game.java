package comp1140.ass2.gui;

import comp1140.ass2.model.*;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.util.function.Consumer;

public class Game extends Application implements UIDelegate {

    /* Game dimensions */
    private static final int GAME_WIDTH = 933;
    private static final int GAME_HEIGHT = 700;
    private static final int BOARD_X = 60;
    private static final int BOARD_Y = 40;

    /* Game visual objects */
    private final Group root = new Group();
    private final Scene scene = new Scene(root, GAME_WIDTH, GAME_HEIGHT);
    private final Group controls = new Group(); // Contains the the view mode controls
    private final Group setting = new Group();  // Background elements
    private BoardUI boardUI = new BoardUI(); // Contains dice on board
    private DieNet dieNet = new DieNet(); // Dice net on panel
    private StateText stateText = new StateText(); // Group of text that is state-sensitive.
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button
    boolean isPur = true;

    /* Viewer state */
    protected State state = new State(isPur); // Example placement


    //  FIXME Task 9 (CR): Implement a basic playable Cublino game in JavaFX that only allows valid moves to be played

    // TODO Add undo/redo buttons for move so you only have to commit to a move at the end move

    /**
     * Start method for this Game application.
     *
     * @param primaryStage Stage (window)
     */
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cublino");
        primaryStage.setResizable(false);

        //Pre-load fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        scene.getStylesheets().add(fontURL);
        scene.getStylesheets().add(getClass().getResource("css/viewer.css").toString());

        // Add elements
        root.getChildren().addAll(setting, controls, boardUI, dieNet, stateText);

        // Set-up scene
        makeSetting();
        updateBoard();
        updateStateText();
        makeControls();

        primaryStage.setScene(scene);
        primaryStage.show();
    }


    /**
     * Refreshes the dice on the board (boardUI) using the Viewer's current state.
     */
    public void updateBoard() {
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
        Image backgroundImage = new Image(getClass().getResource("assets/viewerBackground.png").toString());
        ImageView backgroundIV = new ImageView(backgroundImage);
        backgroundIV.setFitWidth(GAME_WIDTH);
        backgroundIV.setFitHeight(GAME_HEIGHT);
        backgroundIV.setSmooth(true);
        setting.getChildren().add(backgroundIV);
    }

    /**
     * Create a basic text field for input and a refresh button.
     */
    private void makeControls() {
        controls.getChildren().add(viewModeButton);
        controls.getChildren().add(new PanelHeadingLabel("View Mode", 125));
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
}

/*
  Zack: Plan discussed with Andrew.
  1. This class should handle the overall gameplay and interaction between the
        agents, but not be concerned with the actual visual display, etc.
  2. We should subclass GameScene extends Scene, making this the class that
        handles the actual UI information, but also the functionality of getting
        moves from the user, etc.
  3. This GameScene class should be a MoveMaker, implementing the required
        function below:

    /**
     * Asks the board to prompt the user to make a move for a given state.
     * @param gameState the state to make the move based on
     * @param callback the function to call with the completed move
     * /
    public void requestMove(State gameState, Consumer<Move> callback) {
        // When this function is called, the Board needs to:
        //  - Store the callback somewhere in an instance variable
        //  - Update it's UI to display the state that was given to it
        //  - Let the user chose a move through a series of interactions
        //   - Note that one of these might be ending the move, which will
        //      probably be an event handled by the Game class, so that should
        //      be passed here.
        //  - Once the move is chosen, call callback(move) with the move that
        //     has been chosen.
    }
*/
