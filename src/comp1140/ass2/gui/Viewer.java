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
 */
public class Viewer extends Application {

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
    private DieNetUI dieNetUI = new DieNetUI(); // Dice net on panel
    private StateTextUI stateTextUI = new StateTextUI(); // Group of text that is state-sensitive.
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button

    /* Viewer state */
    protected State state = new State("CGb1Sg1La2Ac2Te2Dc3Jg3gc5cg5qb6bc7bd7ve7vf7"); // Example placement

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
    protected void updateBoard() {
        root.getChildren().remove(boardUI);
        if (state == null) boardUI = new BoardUI();
        else boardUI = new BoardUI(state.getBoard(), BOARD_X, BOARD_Y, viewModeButton.getIsViewClassic());
        root.getChildren().add(boardUI);
    }

    /**
     * Refreshes the state-sensitive text (stateTextUI) on the board using the Viewer's current state.
     */
    private void updateStateText() {
        root.getChildren().remove(stateTextUI);
        stateTextUI = state == null ? new StateTextUI() : new StateTextUI(state);
        root.getChildren().add(stateTextUI);
    }

    /**
     * Refreshes dice net base on the current die under the mouse.
     *
     * @param die die under the mouse
     */
    private void updateDieNet(Die die) {
        root.getChildren().remove(dieNetUI);
        dieNetUI = (die == null) ? new DieNetUI() : new DieNetUI(die);
        root.getChildren().add(dieNetUI);
    }

    /**
     * Creates the setting for the scene by placing background.
     */
    private void makeSetting() {
        Image backgroundImage = new Image(getClass().getResource("assets/background.png").toString());
        ImageView backgroundIV = new ImageView(backgroundImage);
        backgroundIV.setFitWidth(933.0);
        backgroundIV.setFitHeight(700.0);
        backgroundIV.setSmooth(true);
        setting.getChildren().add(backgroundIV);
    }

    /**
     * Create a basic text field for input and a refresh button.
     */
    private void makeControls() {
        controls.getChildren().add(new PlacementUI(this));
        controls.getChildren().add(viewModeButton);
        controls.getChildren().add(new PanelHeadingUI("View Mode", 125));
    }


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
        root.getChildren().addAll(setting, controls, boardUI, dieNetUI, stateTextUI);

        // Set-up scene
        makeSetting();
        updateBoard();
        updateStateText();
        makeControls();

        // Updates the net for the dice under the cursor.
        scene.setOnMouseMoved(mouseEvent -> {
            Die dieUnderMouse = boardUI.getDieAt(mouseEvent.getSceneX(), mouseEvent.getSceneY());
            updateDieNet(dieUnderMouse);
        });

        // Deselects placement textfield when clicking elsewhere
        scene.setOnMousePressed(mouseEvent -> root.requestFocus());

        primaryStage.setScene(scene);
        primaryStage.show();

        // Deselects placement textfield
        root.requestFocus();
    }
}
