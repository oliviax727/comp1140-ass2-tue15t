package comp1140.ass2.gui;

import javafx.animation.ScaleTransition;
import javafx.animation.Transition;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.List;

/**
 * Menu for the start of the Cublino game
 * TODO @Andrew - make it pretty :) (and update the author tag(s))
 *   If you make the UI more complicated, it also might be worth putting
 *   some of these things in separate classes.
 * @author Zack
 */
public class MenuScene extends Scene {

    private final Game game;
    private final Group root;
    private final List<String> moveMakers;

    private int whiteMMIndex = 0;
    private int blackMMIndex = 0;
    private boolean isPur = false;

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

        wButton = new Button(moveMakers.get(whiteMMIndex));
        wButton.setLayoutX(100);
        wButton.setLayoutY(190);
        wButton.setOnAction(actionEvent -> {
            whiteMMIndex = (whiteMMIndex + 1) % moveMakers.size();
            updateButtons();
        });
        root.getChildren().add(wButton);

        bButton = new Button(moveMakers.get(whiteMMIndex));
        bButton.setLayoutX(600);
        bButton.setLayoutY(190);
        bButton.setOnAction(actionEvent -> {
            blackMMIndex = (blackMMIndex + 1) % moveMakers.size();
            updateButtons();
        });
        root.getChildren().add(bButton);

        modeButton = new Button(isPur ? "Pur" : "Contra");
        modeButton.setLayoutX(300);
        modeButton.setLayoutY(100);
        modeButton.setOnAction(actionEvent -> {
            isPur = !isPur;
            updateButtons();
        });
        root.getChildren().add(modeButton);

        Button confirmButton = new Button("Play Game");
        confirmButton.setLayoutX(300);
        confirmButton.setLayoutY(300);
        confirmButton.setOnAction(actionEvent -> {
            game.madeMenuSelection(moveMakers.get(whiteMMIndex), moveMakers.get(blackMMIndex), isPur);
        });
        root.getChildren().add(confirmButton);

        Button viewerButton = new Button("Use Viewer");
        viewerButton.setLayoutX(300);
        viewerButton.setLayoutY(500);
        viewerButton.setOnAction(actionEvent -> {
            // TODO @Andrew maybe you can figure out how to make sure this
            //  doesn't look like it's stuck for a few seconds.
            game.launchViewer();
        });
        root.getChildren().add(viewerButton);

    }

    /**
     * Update the text on the buttons depending on the MoveMaker selections
     */
    private void updateButtons() {
        wButton.setText(moveMakers.get(whiteMMIndex));
        bButton.setText(moveMakers.get(blackMMIndex));
        modeButton.setText(isPur ? "Pur" : "Contra");
    }

}
