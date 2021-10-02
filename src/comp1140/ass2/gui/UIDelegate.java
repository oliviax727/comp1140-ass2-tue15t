package comp1140.ass2.gui;

import comp1140.ass2.model.Die;
import comp1140.ass2.model.State;

/**
 * A class which implements this is able to respond to events which are passed
 * to it from the UI.
 * @author Zack
 */
public interface UIDelegate {

    /**
     * This is called when a die would like to notify the UIDelegate that it
     * has been hovered into.
     * @param die the die that got hovered into
     */
    void enteredDie(Die die);

    /**
     * This is called when a die would like to notify the UIDelegate that it
     * has been hovered out of.
     */
    void exitedDie();

    /**
     * Called when the UIDelegate should update the game board.
     */
    void update();

    State getState();

    boolean isViewClassic();
}
