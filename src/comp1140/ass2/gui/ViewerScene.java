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

    /* Viewer dimensions */
    private static final int VIEWER_WIDTH = 933;
    private static final int VIEWER_HEIGHT = 700;

    /* UI elements */
    private final Group root;
    private final Group controls = new Group(); // Contains the placement controls, and the view mode controls
    private final Group setting = new Group();  // Background elements
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button
    private final BoardUI boardUI = new BoardUI(this, 60, 40); // Contains dice on board
    private final DieNet dieNet = new DieNet(); // Dice net on panel
    private final StateText stateText = new StateText(); // Group of text that is state-sensitive.

    // Default state
    private State state = new State("CGb1Sg1La2Ac2Te2Dc3Jg3gc5cg5qb6bc7bd7ve7vf7");

    /**
     * Construct a ViewerScene. Takes the same arguments as the superclass, but
     * also has functionality to draw the game on the board.
     * @param root the root Group of the scene
     */
    public ViewerScene(Group root) {
        super(root, VIEWER_WIDTH, VIEWER_HEIGHT);
        this.root = root;

        // Pre-load fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        getStylesheets().add(fontURL);
        getStylesheets().add(getClass().getResource("css/viewer.css").toString());

        // Add UI elements
        root.getChildren().addAll(setting, controls, boardUI, dieNet, stateText);

        // Set-up scene
        makeSetting();
        update();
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
        update();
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
    public void enteredDie(Die die) { dieNet.update(die); }

    /**
     * Handles a die being hovered out of. Displays the empty "net" in the
     * relevant UI element
     */
    @Override
    public void exitedDie() {
        dieNet.update(null);
    }

    @Override
    public void update() {
        boardUI.update();
        stateText.update(state);
    }

    @Override
    public State getState() {
        return state;
    }

    @Override
    public boolean isViewClassic() {
        return viewModeButton.getIsViewClassic();
    }
}
