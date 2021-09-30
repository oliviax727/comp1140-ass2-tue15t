package comp1140.ass2.gui;

import comp1140.ass2.model.*;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 * A very simple viewer for piece placements in the Cublino game.
 *
 * NOTE: This class is separate from your main game class.  This
 * class does not play a game, it just illustrates various piece
 * placements.
 * @author Andrew, some modifications by Zack
 */
public class Viewer extends Application implements UIDelegate {

    /* Viewer dimensions */
    private static final int VIEWER_WIDTH = 933;
    private static final int VIEWER_HEIGHT = 700;
    private static final int BOARD_X = 60;
    private static final int BOARD_Y = 40;

    /* Viewer visual objects */
    private final Group root = new Group();
    private final Scene scene = new Scene(root, VIEWER_WIDTH, VIEWER_HEIGHT);
    private final Group controls = new Group(); // Contains the placement controls, and the view mode controls
    private final Group setting = new Group();  // Background elements
    private BoardUI boardUI = new BoardUI(); // Contains dice on board
    private DieNet dieNet = new DieNet(); // Dice net on panel
    private StateText stateText = new StateText(); // Group of text that is state-sensitive.
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button

    /* Viewer state */
    protected State state = new State("CGb1Sg1La2Ac2Te2Dc3Jg3gc5cg5qb6bc7bd7ve7vf7"); // Example placement

    /**
     * Start method for this Viewer application.
     *
     * @param primaryStage Stage (window)
     */
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cublino Viewer");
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

        // Deselects placement textfield when clicking elsewhere
        scene.setOnMousePressed(mouseEvent -> root.requestFocus());

        primaryStage.setScene(scene);
        primaryStage.show();

        // Deselects placement textfield
        root.requestFocus();
    }

    /**
     * Draw a placement in the window, removing any previously drawn one.
     *
     * @param placement A valid placement string
     */
    protected void makePlacement(String placement) {
        state = State.isValid(placement) ? new State(placement) : null;
        updateBoard();
        updateStateText();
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
        backgroundIV.setFitWidth(VIEWER_WIDTH);
        backgroundIV.setFitHeight(VIEWER_HEIGHT);
        backgroundIV.setSmooth(true);
        setting.getChildren().add(backgroundIV);
    }

    /**
     * Create a basic text field for input and a refresh button.
     */
    private void makeControls() {
        controls.getChildren().add(new PlacementBox(this));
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
