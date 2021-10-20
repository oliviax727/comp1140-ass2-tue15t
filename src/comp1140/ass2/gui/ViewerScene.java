package comp1140.ass2.gui;

import comp1140.ass2.model.State;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

/**
 * A subclass of scene that displays the viewer
 * @author Andrew, but the code was moved to this class and refactored by Zack
 */
public class ViewerScene extends Scene implements UIDelegate {

    private final Game game;

    /* Viewer dimensions */
    private static final int VIEWER_WIDTH = 933;
    private static final int VIEWER_HEIGHT = 700;

    /* UI elements */
    private final Group controls = new Group(); // Contains the placement controls, and the view mode controls
    private final Group setting = new Group();  // Background elements
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this); // View-mode button
    private final DieNet dieNet = new DieNet(); // Dice net on panel
    private final BoardUI boardUI = new BoardUI(this, 60, 40, dieNet); // Contains dice on board
    private final StateText stateText = new StateText(); // Group of text that is state-sensitive.

    // Default state
    private State state = new State("CGb1Sg1La2Ac2Te2Dc3Jg3gc5cg5qb6bc7bd7ve7vf7");

    /**
     * Construct a ViewerScene. Takes the same arguments as the superclass, but
     * also has functionality to draw the game on the board.
     * @param root the root Group of the scene
     */
    public ViewerScene(Group root, Game game) {
        super(root, VIEWER_WIDTH, VIEWER_HEIGHT);
        this.setFill(Color.rgb(120, 188, 253));
        this.game = game;
        root.getChildren().add(setting);
        makeSetting();

        // Pre-load fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        getStylesheets().add(fontURL);
        getStylesheets().add(getClass().getResource("css/viewer.css").toString());

        // Add UI elements
        root.getChildren().addAll(controls, boardUI, dieNet, stateText);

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
        Image backgroundImage = new Image(getClass().getResource("assets/gameBackground2.png").toString());
        ImageView backgroundIV = new ImageView(backgroundImage);
        backgroundIV.setFitWidth(getWidth());
        backgroundIV.setFitHeight(getHeight());
        backgroundIV.setSmooth(true);

        MenuButton homeButton = new MenuButton("homeButton", 70, getHeight()-70);
        homeButton.setOnMouseClicked(e -> {
            if (game != null) game.launchHome();
        });

        setting.getChildren().addAll(backgroundIV, homeButton);
    }

    /**
     * Create a basic text field for input and a refresh button.
     */
    private void makeControls() {
        controls.getChildren().add(new PlacementBox(this));
        controls.getChildren().add(viewModeButton);
        controls.getChildren().add(new PanelHeadingLabel("View Mode", 125));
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

    @Override
    public void setIsClassic(boolean isClassic) {
        stateText.update(state);
        boardUI.setIsClassic(isClassic);
    }
}
