package comp1140.ass2.gui;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.Arrays;
import java.util.List;

/**
 * Menu for the start of the Cublino game
 * TODO @Andrew - make it pretty :) (and update the author tag(s))
 *   If you make the UI more complicated, it also might be worth putting
 *   some of these things in separate classes.
 * TODO make it possible to make player names too.
 * @author Zack
 */
public class MenuScene extends Scene {

    private final Game game;
    private final Group root;
    private final List<String> moveMakers;

    // Buttons for changing the player of each colour
    Button wButton;
    Button bButton;
    Button modeButton;

    /**
     * Constructs a MenuScene to display a menu where a player can chose
     * how they will play a game.
     * @param root the root Group of the scene
     * @param width the width of the scene
     * @param height the height of the scene
     * @param moveMakers a list of strings corresponding to the available
     *                   MoveMakers
     * @param game the Game object that this object should notify about
     *             selections
     */
    public MenuScene(Group root, double width, double height, List<String> moveMakers, Game game) {
        super(root, width, height);
        this.game = game;
        this.root = root;
        this.moveMakers = moveMakers;

        setupLabels();
        setupButtons();
    }

    /**
     * Set up the labels on the Scene
     */
    private void setupLabels() {

        Label wHeading = new Label("White Player");
        wHeading.setStyle("-fx-font-family: Nunito; -fx-font-size: 30; -fx-font-weight: 200;");
        wHeading.setLayoutX(100);
        wHeading.setLayoutY(90);
        root.getChildren().add(wHeading);

        Label bHeading = new Label("Black Player");
        bHeading.setStyle("-fx-font-family: Nunito; -fx-font-size: 30; -fx-font-weight: 200;");
        bHeading.setLayoutX(600);
        bHeading.setLayoutY(90);
        root.getChildren().add(bHeading);

    }

    /**
     * Setup the buttons on the Scene
     */
    private void setupButtons() {

        wButton = new SelectionButton(moveMakers, 100, 190);
        bButton = new SelectionButton(moveMakers, 600, 190);
        modeButton = new SelectionButton(Arrays.asList("Pur", "Contra"), 300, 100);
        root.getChildren().addAll(wButton, bButton, modeButton);

        Button confirmButton = new Button("Play Game");
        confirmButton.setLayoutX(300);
        confirmButton.setLayoutY(300);
        confirmButton.setOnAction(actionEvent -> {
            game.madeMenuSelection(wButton.getText(), bButton.getText(), modeButton.getText().equals("Pur"));
        });
        root.getChildren().add(confirmButton);

        Button viewerButton = new Button("Use Viewer");
        viewerButton.setLayoutX(300);
        viewerButton.setLayoutY(500);
        viewerButton.setOnAction(actionEvent -> {
            // TODO @Andrew maybe you can figure out how to make sure this
            //  doesn't look like it's stuck for a few seconds.
            // TODO @Zack make sure this doesn't let the user select an AI for contra
            game.launchViewer();
        });
        root.getChildren().add(viewerButton);

    }

}
