package comp1140.ass2.gui;

import comp1140.ass2.model.Die;

// TODO Rename this so that it is also an interface for ViewMode Button
public interface UIDelegate {
    void enteredDie(Die die);
    void exitedDie();
    void updateBoard();
}
