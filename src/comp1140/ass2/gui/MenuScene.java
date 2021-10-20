package comp1140.ass2.gui;

import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.util.Duration;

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
    private final List<String> moveMakers;

    private final Group root;
    private final Group setting = new Group();  // Background elements
    private final Group menuOne = new Group(); // Initial menu of viewer + new game
    private final Group menuTwo = new Group(); // Initial menu of viewer + new game
    private final Group loading = new Group(); // Loading Screen.

    // Buttons for changing the player of each colour
    SelectionButton wButton;
    SelectionButton bButton;
    SelectionButton modeButton;

    private final int duration = 500;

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
        this.setFill(Color.rgb(97, 175, 255));
        this.game = game;
        this.root = root;
        this.moveMakers = moveMakers;

        // Pre-load fonts and CSS
        String fontURL = "https://fonts.googleapis.com/css?family=Nunito:ital,wght@0,400;0,700;1,200;1,400;1,700;";
        getStylesheets().add(fontURL);
        getStylesheets().add(getClass().getResource("css/menu.css").toString());

        this.root.getChildren().addAll(setting, menuOne, menuTwo, loading);
        menuTwo.setTranslateX(width);
        loading.setTranslateX(width);

        makeSetting();
        makeLoading();
        makeMenuOne();
        makeMenuTwo();
    }

    /**
     * Creates the setting for the scene by placing background.
     */
    private void makeSetting() {
        ImageView backgroundIV = Game.makeIV("homeBackground");
        backgroundIV.setFitWidth(getWidth());
        backgroundIV.setFitHeight(getHeight());
        backgroundIV.setSmooth(true);
        setting.getChildren().add(backgroundIV);
    }

    private void makeLoading() {
        Label loadingLabel = new Label("Loading...");
        loadingLabel.setStyle("-fx-font-family: Nunito; -fx-font-size: 40; -fx-font-weight: bold;");
        loadingLabel.setTextFill(Color.WHITE);
        loadingLabel.setLayoutX(getWidth()/2.0-80);
        loadingLabel.setLayoutY(getHeight()/2.0);
        loading.getChildren().add(loadingLabel);
    }

    private void shiftView(int k) {
        TranslateTransition shiftOne = new TranslateTransition(Duration.millis(duration), menuTwo);
        shiftOne.setByX(k*getWidth());
        TranslateTransition shiftTwo = new TranslateTransition(Duration.millis(duration), menuOne);
        shiftTwo.setByX(k*getWidth());
        new ParallelTransition(shiftOne, shiftTwo).play();
    }

    /**
     * Setup the buttons on the Scene
     */
    private void makeMenuOne() {

        MenuButton newGameButton = new MenuButton("newGameButton", getWidth()/2.0,360);
        newGameButton.setOnMouseClicked(actionEvent -> {
            shiftView(-1);
        });
        MenuButton viewerButton = new MenuButton("viewerButton", getWidth()/2.0,500);
        viewerButton.setOnMouseClicked(actionEvent -> {
            // TODO @Andrew maybe you can figure out how to make sure this
            //  doesn't look like it's stuck for a few seconds.
            // TODO Add a loading screen!
            //  Horizontal transition to Text that says "Loading"??
            // TODO @Zack make sure this doesn't let the user select an AI for contra
            TranslateTransition shiftOne = new TranslateTransition(Duration.millis(duration), menuOne);
            shiftOne.setByX(-getWidth());
            TranslateTransition shiftLoading = new TranslateTransition(Duration.millis(duration), loading);
            shiftLoading.setByX(-getWidth());
            new Thread(()->{
                new ParallelTransition(shiftOne, shiftLoading).play();
            }).start();

            game.launchViewer();
        });
        menuOne.getChildren().addAll(newGameButton, viewerButton);
    }

    private void makeMenuTwo() {

        MenuButton homeButton = new MenuButton("homeButton", 70, getHeight()-70);
        homeButton.setOnMouseClicked(e -> {
            shiftView(1);
        });

        ImageView options = Game.makeIV("options");
        options.setFitWidth(getWidth());
        options.setFitHeight(getHeight());

        wButton = new SelectionButton(moveMakers, 550, 365);
        bButton = new SelectionButton(moveMakers, 550, 435);
        modeButton = new SelectionButton(Arrays.asList("Pur", "Contra"), 550, 275);
        modeButton.setOnMouseClicked(e -> {
            boolean isContra = modeButton.getText().equals("Contra");
            wButton.setIsContra(isContra);
            bButton.setIsContra(isContra);
        });


        MenuButton playButton = new MenuButton("playButton", getWidth()/2.0, 580);
        playButton.setOnMouseClicked(e -> {
            TranslateTransition shiftTwo = new TranslateTransition(Duration.millis(duration), menuTwo);
            TranslateTransition shiftLoading = new TranslateTransition(Duration.millis(duration), loading);
            shiftTwo.setByX(-getWidth());
            shiftLoading.setByX(-getWidth());
            new Thread(()->{
                new ParallelTransition(shiftTwo, shiftLoading).play();
            }).start();
            game.madeMenuSelection(wButton.getText(), bButton.getText(), modeButton.getText().equals("Pur"));
        });

        menuTwo.getChildren().addAll(homeButton, options, playButton, wButton, bButton, modeButton);
    }
}
