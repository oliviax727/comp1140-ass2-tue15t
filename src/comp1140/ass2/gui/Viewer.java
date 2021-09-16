package comp1140.ass2.gui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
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

    private static final String URI_BASE = "assets/";

    private final Group root = new Group();
    private final Group controls = new Group();
    private final Group dice = new Group();
    private TextField textField;

    /**
     * Draw a placement in the window, removing any previously drawn one
     *
     * @param placement A valid placement string
     */
    void makePlacement(String placement) {
        // FIXME Task 4 (CR): implement the simple game state viewer (Andrew)
        //  To Andrew: public State(String encoding) should be used here.
    }

    /**
     * Create a basic text field for input and a refresh button.
     */
    private void makeControls() {
        Label label1 = new Label("Placement");
        label1.setStyle("-fx-font-family: Nunito; -fx-font-size: 20;"); //-fx-font-size: 16;
        textField = new TextField();
        textField.setPrefWidth(400);
        textField.setStyle("-fx-font-family: Nunito; "); //-fx-font-size: 16;
        Button refresh = new Button("Refresh");
        refresh.setStyle("-fx-font-family: Nunito; -fx-font-size: 14;"); //-fx-font-size: 16;
        refresh.setOnAction(actionEvent -> {
                makePlacement(textField.getText());
                //textField.clear();
        });
        HBox hb = new HBox();
        hb.getChildren().addAll(label1, textField, refresh);
        hb.setSpacing(30);
        hb.setLayoutX(170);
        hb.setLayoutY(VIEWER_HEIGHT - 50);
        hb.setAlignment(Pos.CENTER);
        controls.getChildren().add(hb);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Cublino Viewer");
        primaryStage.setResizable(false);

        Scene scene = new Scene(root, VIEWER_WIDTH, VIEWER_HEIGHT);
        scene.getStylesheets().add("https://fonts.googleapis.com/css?family=Nunito");

        root.getChildren().add(controls);
//        root.getChildren().add(board);
        root.getChildren().add(dice);

        makeControls();

        primaryStage.setScene(scene);
        primaryStage.show();
    }

}
