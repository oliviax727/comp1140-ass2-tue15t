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
 * <p>
 * NOTE: This class is separate from your main game class.  This
 * class does not play a game, it just illustrates various piece
 * placements.
 */
public class Viewer extends Application {

    /* board layout */
    private static final int VIEWER_WIDTH = 933;
    private static final int VIEWER_HEIGHT = 700;
    private static final int BOARD_X = 60;
    private static final int BOARD_Y = 40;

    private final Group root = new Group();
    private final Scene scene = new Scene(root, VIEWER_WIDTH, VIEWER_HEIGHT);
    private final Group controls = new Group();
    private final Group setting = new Group();
    protected State state = new State("CGb1La2Jd2Te2Lf2pg4Uc5ie6va7bd7vf7");
    private BoardUI boardUI = new BoardUI();
    private DieNetUI dieNetUI = new DieNetUI();
    private StateTextUI stateTextUI = new StateTextUI();
    private final ViewModeButton viewModeButton = new ViewModeButton(true, this);
    private Image backgroundImage;

    /**
     * Draw a placement in the window, removing any previously drawn one
     *
     * @param placement A valid placement string
     */
    protected void makePlacement(String placement) {
        state = State.isValid(placement) ? new State(placement) : null;
        updateBoard();
        updateStateText();
    }

    protected void updateBoard() {
        root.getChildren().remove(boardUI);
        boardUI = state == null ? new BoardUI() : new BoardUI(state.getBoard(), BOARD_X, BOARD_Y, viewModeButton.getIsViewClassic());
        root.getChildren().add(boardUI);
    }

    private void updateStateText() {
        root.getChildren().remove(stateTextUI);
        stateTextUI = state == null ? new StateTextUI() : new StateTextUI(state);
        root.getChildren().add(stateTextUI);
    }

    private void updateDieNet(Die die) {
        root.getChildren().remove(dieNetUI);
        dieNetUI = (die == null) ? new DieNetUI() : new DieNetUI(die);
        root.getChildren().add(dieNetUI);
    }


    private void makeSetting() {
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


    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cublino Viewer");
        primaryStage.setResizable(false);

        //Load Background, Fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        scene.getStylesheets().add(fontURL);
        scene.getStylesheets().add(getClass().getResource("css/viewer.css").toString());
        backgroundImage = new Image(getClass().getResource("assets/background.png").toString());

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
        scene.setOnMousePressed(mouseEvent -> {
            root.requestFocus();
        });

        primaryStage.setScene(scene);
        primaryStage.show();

        // Deselects placement textfield
        root.requestFocus();
    }



}
