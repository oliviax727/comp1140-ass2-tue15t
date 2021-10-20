package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.Direction;
import comp1140.ass2.model.Player;
import comp1140.ass2.model.Step;
import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

/**
 * UI object for dice.
 *
 * Style can be either:
 * - Classic, looks like a real dice
 * - 123456, has numbers for each face
 * @author Andrew
 */
public class DieUI extends Group {

    private Die die;
    private boolean isViewClassic;
    private final double size;

    private final DieNet net;

    // Whether the die is currently selected
    private boolean isSelected = false;
    // If the die is a potential step, this stores the corresponding step
    // TODO @Zack fix the bug to do with this sometimes staying
    private Step potentialStep = null;
    // Whether or not the die should respond to CLICKS (if this is false, it
    // will still respond to hovering) If you don't want that, make sure no
    // dieUI is assigned
    private boolean isInteractive = false;
    private final boolean isAnimated;

    // The base image view for the die. Change this when modifying the die.
    private final ImageView baseIV;

    // The animation handler. See below
    private final AnimationHandler handler = this.new AnimationHandler();

    /**
     * A private class designed to handle the animation status of the
     * DieUI object.
     */
    private class AnimationHandler {

        // Animation Constants
        private final Duration CLICK_DURATION = new Duration(80);
        private final Duration HOVER_DURATION = new Duration(170);
        private final double HOVER_GROWTH_FACTOR = 1.04;
        private final Duration GROW_IN_DURATION = new Duration(100);
        private final Duration SHRINK_OUT_DURATION = new Duration(200);
        @SuppressWarnings("FieldCanBeLocal")
        private final double SHRINK_OUT_FACTOR = 0.5;


        private boolean mouseDown;
        private boolean mouseOver;
        private Transition transitionInProgress; // The fade in/out animation happening

        /**
         * Responds mouse button being depressed or released over the die
         * @author Zack
         */
        public void setMouseDown(boolean mouseDown) {
            if (this.mouseDown == mouseDown) return;
            this.mouseDown = mouseDown;
            ScaleTransition t = new ScaleTransition(CLICK_DURATION, DieUI.this);
            t.setToX(mouseDown || !mouseOver ? 1 : HOVER_GROWTH_FACTOR);
            t.setToY(mouseDown || !mouseOver ? 1 : HOVER_GROWTH_FACTOR);
            t.play();
        }

        /**
         * Responds to the die being hovered out of or in to
         * @author Zack
         */
        public void setMouseOver(boolean mouseOver) {
            if (this.mouseOver == mouseOver) return;
            this.mouseOver = mouseOver;
            if (this.mouseDown && mouseOver) return; // Cancel if the mouse was already down
            ScaleTransition t = new ScaleTransition(HOVER_DURATION, DieUI.this);
            t.setToX(mouseOver ? HOVER_GROWTH_FACTOR : 1);
            t.setToY(mouseOver ? HOVER_GROWTH_FACTOR : 1);
            t.play();
        }

        /**
         * @return an animation that fades the die in
         */
        private ParallelTransition animateIn() {
            Duration duration = GROW_IN_DURATION;
            FadeTransition fade = new FadeTransition(duration, DieUI.this);
            ScaleTransition scale = new ScaleTransition(duration, DieUI.this);
            fade.setFromValue(0);
            fade.setToValue(1);
            scale.setFromX(SHRINK_OUT_FACTOR); scale.setToX(1);
            scale.setFromY(SHRINK_OUT_FACTOR); scale.setToY(1);
            return new ParallelTransition(fade, scale);
        }

        /**
         * @return an animation that fades the die out
         */
        private ParallelTransition animateOut() {
            Duration duration = SHRINK_OUT_DURATION;
            FadeTransition fade = new FadeTransition(duration, DieUI.this);
            ScaleTransition scale = new ScaleTransition(duration, DieUI.this);
            fade.setFromValue(1);
            fade.setToValue(0);
            scale.setFromX(1); scale.setToX(SHRINK_OUT_FACTOR);
            scale.setFromY(1); scale.setToY(SHRINK_OUT_FACTOR);
            return new ParallelTransition(fade, scale);
        }

    }

    /**
     * Constructs new DieUI node
     *
     * @param die Die that the DieUI is based upon
     * @param boardUI the boardUI object that the Die should communicate with
     * @param shadow Whether the DieUI should have a drop-shadow
     * @param size Side-length of the die
     * @param isViewClassic Whether the style should be classic (opposed to 123456)
     * @param net the net to update when this die is hovered over
     * @param isAnimated whether the die should be animated every time it is updated
     */
    DieUI (Die die, BoardUI boardUI, boolean shadow, double size, boolean isViewClassic, DieNet net, boolean isAnimated) {
        super();
        this.die = die;
        this.isViewClassic = isViewClassic;
        this.size = size;
        this.net = net;
        this.isAnimated = isAnimated;

        // Create the ImageView
        baseIV = new ImageView();
        baseIV.setFitWidth(size*2.0);
        baseIV.setFitHeight(size*2.0);
        baseIV.setX(-size);
        baseIV.setY(-size);
        baseIV.setSmooth(true);

        // Create drop-shadow
        if (shadow) baseIV.setEffect(dropShadow());

        this.getChildren().add(baseIV);

        if (boardUI != null) {
            setOnMouseClicked(e -> {
                if (e.getButton() == MouseButton.PRIMARY && isInteractive) {
                    boardUI.dieClicked(this);
                    e.consume();
                }
            });
            setOnMousePressed(e -> {
                if (e.getButton() == MouseButton.PRIMARY && isInteractive)
                    handler.setMouseDown(true);
            });
            setOnMouseReleased(e -> {
                if (e.getButton() == MouseButton.PRIMARY && isInteractive)
                    handler.setMouseDown(false);
            });
            setOnMouseEntered(e -> {
                handler.setMouseOver(true);
                if (this.net != null) this.net.update(this.die);
            });
            setOnMouseExited(e -> {
                handler.setMouseOver(false);
                if (this.net != null) this.net.update(null);
            });
        }

        update();
    }

    /**
     * @return The drop shadow effect for the dice
     * @author Andrew
     */
    private static DropShadow dropShadow() {
        DropShadow dropShadow = new DropShadow();
        dropShadow.setRadius(15);
        dropShadow.setOffsetX(8);
        dropShadow.setOffsetY(8);
        dropShadow.setSpread(0.5);
        dropShadow.setColor(Color.color(52.0/255.0, 26.0/255, 0.0, 0.4));
        return dropShadow;
    }

    /**
     * Returns associated image URL of a die.
     * Note that if isViewClassic is false, then the numbers need to be drawn
     * onto the die face elsewhere. This just returns a blank background.
     *
     * @param die the die to draw
     * @param isViewClassic true if the view should be classic, false otherwise
     * @return Asset URL from the colour, top digit, and orientation type
     */
    private String getAsset(Die die, boolean isViewClassic) {
        String player = die.owner == Player.BLACK ? "black" : "white";
        int top = die.getValueAt(Direction.UP);
        int north = die.getValueAt(Direction.NORTH);
        String orientation = "";
        if (top == 2) orientation = (north == 3 || north == 4) ? "A" : "B";
        if (top == 3) orientation = (north == 1 || north == 6) ? "A" : "B";
        if (top == 6) orientation = (north == 3 || north == 4) ? "A" : "B";
        String name = player + (isViewClassic?top + orientation:"");
        return DieUI.class.getResource("assets/dice/" + name + ".png").toString();
    }

    /**
     * Update the display of the die based on this object's fields
     */
    private void update() {

        // Clear everything except for the ImageView
        this.getChildren().clear();
        this.getChildren().add(baseIV);
        baseIV.setImage(die == null ? null : new Image(getAsset(die, isViewClassic)));

        // Draw digits onto die
        if (!isViewClassic && die != null) {
            // Note, the faces below are indexed by the canonical ordering of the Direction Enum.
            // That is, UP, NORTH, EAST, SOUTH, WEST, DOWN

            double spacing = 17; //Spacing between digits
            double[] dy = new double[]{0.0, -spacing, 0.0, spacing, 0.0}; // y-position of faces
            double[] dx = new double[]{0.0, 0.0, spacing, 0.0, -spacing}; // x-position of faces

            // Loop through faces
            for (int j = 0; j < 5; j++) {
                Direction face = Direction.values()[j];
                Label digit = new Label(""+die.getValueAt(face));

                // Set styling
                digit.setPrefHeight(size);
                digit.setPrefWidth(size);
                digit.setAlignment(Pos.CENTER);
                digit.setTranslateX(-size/2.0+dx[j]);
                digit.setTranslateY(-size/2.0+dy[j]);
                if (j==0) digit.setStyle("-fx-font-family: Nunito; -fx-font-weight: bold; -fx-font-size: 20");
                else digit.setStyle("-fx-font-family: Nunito; -fx-font-weight: bold; -fx-font-size: 12");
                digit.setTextFill(die.owner == Player.BLACK ? Color.WHITE : Color.BLACK);
                this.getChildren().add(digit);
            }

        }

    }

    /**
     * Sets the die for this view to display. It animates the die into and out
     * of the screen if this die object has the isAnimated property. If that
     * is the case, it returns the Transition object so that it can be
     * optionally called and played at another time by the caller. Generally,
     * this shouldn't be done. It may be necessary if the caller wants to
     * synchronise transitions.
     *
     * @param die the die to display
     * @param callback code to run when the transition is done
     * @return the transition object
     */
    public Transition setDie(Die die, Runnable callback) {

        if (this.die == null && die == null ||
                this.die != null && die != null && this.die.representsSame(die))
            return new PauseTransition();

        if (!isAnimated) {
            this.die = die;
            update();
            callback.run();
            return null;
        } else {

            // Set the starting state for the animation
            if (handler.transitionInProgress != null &&
                    handler.transitionInProgress.getStatus() != Animation.Status.STOPPED) {
                handler.transitionInProgress.getOnFinished().handle(new ActionEvent());
                handler.transitionInProgress.stop();
            }

            // For fade out, the update happens after, for a fade in, the update
            //  happens before
            Transition t;
            this.die = die;
            if (die == null) {
                t = handler.animateOut();
                t.setOnFinished(e -> {
                    update();
                    callback.run();
                });
            } else {
                t = handler.animateIn();
                t.setOnFinished(e -> { callback.run(); });
                update();
            }
            handler.transitionInProgress = t;
            t.play();
            return t;

        }
    }

    /**
     * Wrapper around setDie that doesn't do anything afterwards (see above)
     * @param die the die to display
     * @return the transition object
     */
    public Transition setDie(Die die) {
        return setDie(die, () -> {});
    }

    /**
     * Display a series of animations on a particular die that represents a
     * contra battle happening.
     *
     * First, the score will be displayed in a graphic above the die.
     *
     * If the die has won the battle, after a delay, the score will be removed.
     *
     * If the die has lost the battle, after a delay, the score will turn red
     * and the die will be removed with setDie(null) along with the graphic
     * being removed.
     *
     * @param score the score to display
     * @param didLose true if the die looses the battle, false otherwise
     * @param onCompletion a Runnable to call after the animation
     */
    public void showBattle(int score, boolean didLose, Runnable onCompletion) {

        Group scoreDisplay = new Group();
        getChildren().add(scoreDisplay);

        Color backColour = die.owner == Player.WHITE ? Color.WHITE : Color.rgb(59, 59, 59);
        Color textColour = die.owner == Player.WHITE ? Color.BLACK : Color.WHITE;

        Circle back = new Circle(0, 0, size/2);
        back.setFill(backColour);
        back.setEffect(new GaussianBlur());
        scoreDisplay.getChildren().add(back);

        Label scoreLabel = getScoreLabel(score, size, textColour);
        scoreDisplay.getChildren().add(scoreLabel);

        SequentialTransition animation = new SequentialTransition();

        ParallelTransition growIn = new ParallelTransition();
        animation.getChildren().add(growIn);

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.3), scoreDisplay);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        growIn.getChildren().add(fadeIn);

        ScaleTransition scaleIn = new ScaleTransition(Duration.seconds(0.3), scoreDisplay);
        scaleIn.setFromX(0.7); scaleIn.setFromY(0.7);
        scaleIn.setToX(1); scaleIn.setToY(1);
        growIn.getChildren().add(scaleIn);

        animation.getChildren().add(new PauseTransition(Duration.seconds(1)));

        ImageView redDie = new ImageView(new Image(DieUI.class.getResource("assets/dice/red.png").toString()));;
        redDie.setFitWidth(size*2.0);
        redDie.setFitHeight(size*2.0);
        redDie.setX(-size);
        redDie.setY(-size);
        redDie.setSmooth(true);

        if (didLose) {
            Group redGroup = new Group();
            FadeTransition redTrans = new FadeTransition(Duration.seconds(0.3), redGroup);
            redTrans.setFromValue(0);
            redTrans.setToValue(1);
            Label newLabel = getScoreLabel(score, size, Color.WHITE);
            redGroup.getChildren().addAll(redDie, newLabel);
            scoreDisplay.getChildren().add(redGroup);
            animation.getChildren().add(redTrans);
        }
        else animation.getChildren().add(new PauseTransition(Duration.seconds(0.3)));

        animation.getChildren().add(new PauseTransition(Duration.seconds(0.75)));

        animation.setOnFinished((e) -> {
            if (didLose) setDie(null, () -> {
                getChildren().remove(scoreDisplay);
                onCompletion.run();
            });
            else {
                ParallelTransition shrinkOut = new ParallelTransition();

                FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.4), scoreDisplay);
                fadeOut.setToValue(0);
                shrinkOut.getChildren().add(fadeOut);

                ScaleTransition scaleOut = new ScaleTransition(Duration.seconds(0.4), scoreDisplay);
                scaleOut.setToX(0.7); scaleOut.setToY(0.7);
                shrinkOut.getChildren().add(scaleOut);

                shrinkOut.setOnFinished((e1) -> {
                    getChildren().remove(scoreDisplay);
                    onCompletion.run();
                });

                shrinkOut.play();
            }
        });

        animation.play();
    }

    static Label getScoreLabel(int score, double size, Color textColour) {
        Label scoreLabel = new Label(""+score);
        scoreLabel.setPrefHeight(size);
        scoreLabel.setPrefWidth(size);
        scoreLabel.setAlignment(Pos.CENTER);
        scoreLabel.setTranslateX(-size/2.0);
        scoreLabel.setTranslateY(-size/2.0);
        scoreLabel.setStyle("-fx-font-family: Nunito; -fx-font-weight: bold; -fx-font-size: 30");
        scoreLabel.setTextFill(textColour);
        return scoreLabel;
    }

    /**
     * @return the die this view is displaying
     */
    public Die getDie() {
        return die;
    }

    /**
     * Set whether the die should be displayed in classic view or 123456 view
     * @param isViewClassic true if the view should be classic, false otherwise
     */
    public void setIsViewClassic(boolean isViewClassic) {
        this.isViewClassic = isViewClassic;
        update();
    }

    /**
     * @return true if the view is classic, false otherwise
     */
    public boolean isViewClassic() {
        return isViewClassic;
    }

    /**
     * @return true if the die is selected, false otherwise
     */
    public boolean isSelected() {
        return isSelected;
    }

    /**
     * Set whether or not the die is selected by the user. This changes the
     * appearance.
     * @param selected true if the die should appear selected, false otherwise
     */
    public void setSelected(boolean selected) {
        // TODO @Andrew make this something nicer - perhaps like a yellow border?
        baseIV.setEffect(selected ? new Glow(die.owner == Player.WHITE ? 0.7 : 0.4) : dropShadow());
        isSelected = selected;
    }

    /**
     * @return true if the die is a placeholder for a potential step, false
     * otherwise
     */
    public boolean isPotential() {
        return potentialStep != null;
    }

    /**
     * Set the die to be a placeholder for a potential step
     * @param potentialStep the potential step, or null if the die is not
     *                      a potential step
     */
    public void setPotentialStep(Step potentialStep) {
        // TODO @Andrew probably make this nicer
        this.potentialStep = potentialStep;
        if (handler.transitionInProgress.getStatus() == Animation.Status.RUNNING && !isPotential()) {
            /*
             EDGE CASE: We don't want this to mess with an animation that is in progress
              In the case that we are making the die opaque. Otherwise, this
              makes the dice briefly flash. This is a way to get around that -
              it sets a new handler which calls the existing handler and then
              does the change.
            */
            Transition transition = handler.transitionInProgress;
            EventHandler<ActionEvent> current = transition.getOnFinished();
            transition.setOnFinished(e -> {
                if (current != null) current.handle(e);
                baseIV.setOpacity(isPotential() ? 0.5 : 1.0);
            });
        } else
            baseIV.setOpacity(isPotential() ? 0.5 : 1.0);
    }

    /**
     * @return The potential Step
     * @throws IllegalStateException if this object is not a potential step display
     */
    public Step getPotentialStep() {
        if (!isPotential())
            throw new IllegalStateException("Cannot get the potential step" +
                    "because this DieUI object is not a placeholder for a step.");
        return potentialStep;
    }

    public void setInteractive(boolean interactive) {
        isInteractive = interactive;
    }
}