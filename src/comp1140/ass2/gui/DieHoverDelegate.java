package comp1140.ass2.gui;

import comp1140.ass2.model.Die;

public interface DieHoverDelegate {
    void entered(Die die);
    void exited(Die die);
}
