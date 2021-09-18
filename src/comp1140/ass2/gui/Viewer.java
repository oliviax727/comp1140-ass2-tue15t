package comp1140.ass2.gui;

import comp1140.ass2.model.*;
import comp1140.ass2.model.Board;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import comp1140.ass2.model.Player;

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

    private static final String URI_BASE = "assets/";

    private final Group root = new Group();
    private final Group controls = new Group();
    private final Group setting = new Group();
    private TextField textField;
    private State state = null;
    private BoardUI boardUI = new BoardUI();
    private DieNetUI dieNetUI = new DieNetUI();
    private StateTextUI stateTextUI = new StateTextUI();
    private Image backgroundImage;
    private boolean isViewModeClassic = true;

    /**
     * Draw a placement in the window, removing any previously drawn one
     *
     * @param placement A valid placement string
     * @return Whether placement is valid.
     */
    boolean makePlacement(String placement) {
        boolean valid = State.isValid(placement);
        state = valid ? new State(placement) : null;
        updateBoard();
        updateStateText();
        return valid;
    }

    void updateBoard() {
        root.getChildren().remove(boardUI);
        boardUI = state == null ? new BoardUI() : new BoardUI(state.getBoard(), BOARD_X, BOARD_Y, isViewModeClassic);
        root.getChildren().add(boardUI);
    }

    void updateStateText() {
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
        // Label label1 = new Label("Placement");
        // label1.setStyle("-fx-font-family: Nunito; -fx-font-size: 28;"); //-fx-font-size: 16;
        textField = new TextField();
        textField.setPrefWidth(470);
        textField.setStyle("-fx-font-family: Nunito; -fx-font-size: 16;"); //-fx-font-size: 16;
        textField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                makePlacement(textField.getText());
                textField.clear();
            }
        });

        Button refresh = new Button("Refresh");
        refresh.setStyle("-fx-font-family: Nunito; -fx-font-size: 16; /*-fx-font-weight: 700;*/ -fx-background-color: white;"); //-fx-font-size: 16;
        refresh.setOnAction(actionEvent -> {
            makePlacement(textField.getText());
            textField.clear();
        });

        HBox hb = new HBox();
        hb.getChildren().addAll(/*label1, */textField, refresh);
        hb.setSpacing(30);
        hb.setLayoutX(260);
        hb.setLayoutY(VIEWER_HEIGHT - 90);
        hb.setAlignment(Pos.CENTER);
        controls.getChildren().add(hb);

        Button viewModeButton = new Button(isViewModeClassic ? "Classic" : "123");
        viewModeButton.setPrefWidth(100);
        viewModeButton.setLayoutX(765);
        viewModeButton.setPrefHeight(20);
        viewModeButton.setLayoutY(138);
        //viewMode.setStyle("-fx-font-family: Nunito; -fx-font-size: 16; -fx-background-color: white;");
        viewModeButton.setStyle(
                "-fx-alignment: center-right;" +
                "-fx-font-family: Nunito; " +
                "-fx-font-size: 19; -fx-font-weight: 400; " +
                "-fx-background-color: transparent; " +
                "-fx-text-fill: white;" + ""
        );
        viewModeButton.setOnAction(actionEvent -> {
            isViewModeClassic = !isViewModeClassic;
            viewModeButton.setText(isViewModeClassic ? "Classic" : "123");
            updateBoard();
        });
        controls.getChildren().add(viewModeButton);
    }


    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Cublino Viewer");
        primaryStage.setResizable(false);

        Scene scene = new Scene(root, VIEWER_WIDTH, VIEWER_HEIGHT);

        //Load assets
        scene.getStylesheets().add("https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;");
        scene.getStylesheets().add(getClass().getResource("assets/button.css").toExternalForm());
        backgroundImage = new Image(Viewer.class.getResource(URI_BASE+"/background.png").toString());
        // TODO declare assets and wood texture

        // pWa1va7Wb1vb7Wc1vc7Wd1vd7We1ve7Wf1vf7Wg1vg7
        // Pva1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Le6
        // TODO invalid states, error message


        root.getChildren().addAll(setting, controls, boardUI, dieNetUI, stateTextUI);



//        viewMode.setStyle(
//                "-fx-alignment: center-right;" +
//                "-fx-font-family: Nunito; " +
//                "-fx-font-size: 19; -fx-font-weight: 400; " +
//                "-fx-background-color: blue; " +
//                "-fx-text-fill: white;"
//        );
        //viewMode


        root.getChildren().addAll(new PanelHeadingUI("View Mode", 125));

        makeControls();
        makeSetting();






        scene.setOnMouseMoved(mouseEvent -> {
            Die dieUnderMouse = boardUI.getDieAt(mouseEvent.getSceneX(), mouseEvent.getSceneY());
            updateDieNet(dieUnderMouse);
        });

        makePlacement("Pva1sd1ae1Oa2pd2Ie2be3ia4Td4Og4cd5Re5Aa6Le6");


        primaryStage.setScene(scene);
        primaryStage.show();
    }



}
