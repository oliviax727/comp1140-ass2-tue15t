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
     * Called when the UIDelegate should update the game board.
     */
    void update();

    State getState();

    void setIsClassic(boolean isClassic);
    boolean isViewClassic();
}
