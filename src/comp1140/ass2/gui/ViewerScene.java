package comp1140.ass2.gui;

import comp1140.ass2.model.Board;
import comp1140.ass2.model.Die;
import comp1140.ass2.model.State;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * A subclass of scene that displays the viewer
 * @author Andrew, but the code was moved to this class and refactored by Zack
 */
public class ViewerScene extends Scene implements UIDelegate {

    private static final int BOARD_X = 60;
    private static final int BOARD_Y = 40;

    private final Group root;

    /* UI elements */
    private final Group controls = new Group(); // Contains the placement controls, and the view mode controls
    private final Group setting = new Group();  // Background elements
    private final BoardUI boardUI; // Contains dice on board
    private DieNet dieNet = new DieNet(); // Dice net on panel
    private StateText stateText = new StateText(); // Group of text that is state-sensitive.
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button

    // Default state
    protected State state = new State("CGb1Sg1La2Ac2Te2Dc3Jg3gc5cg5qb6bc7bd7ve7vf7");

    /**
     * Construct a ViewerScene. Takes the same arguments as the superclass, but
     * also has functionality to draw the game on the board.
     * @param root the root Group of the scene
     * @param width the width of the scene
     * @param height the height of the scene
     */
    public ViewerScene(Group root, int width, int height) {
        super(root, width, height);

        this.root = root;

        // Pre-load fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        getStylesheets().add(fontURL);
        getStylesheets().add(getClass().getResource("css/viewer.css").toString());

        boardUI = new BoardUI(state.getBoard(), viewModeButton.getIsViewClassic(), this, BOARD_X, BOARD_Y);

        // Add UI elements
        root.getChildren().addAll(setting, controls, boardUI, dieNet, stateText);

        // Set-up scene
        makeSetting();
        updateBoard();
        updateStateText();
        makeControls();

        // Deselects placement text field when clicking elsewhere
        setOnMousePressed(mouseEvent -> root.requestFocus());

        // Deselects placement text field from the start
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
    private void updateBoard() {
        if (state == null) boardUI.setBoard(new Board());
        else boardUI.setBoard(state.getBoard());
        boardUI.setIsViewClassic(viewModeButton.getIsViewClassic());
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
        backgroundIV.setFitWidth(getWidth());
        backgroundIV.setFitHeight(getHeight());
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

    @Override
    public void update() {
        updateBoard();
        updateStateText();
    }
}
