package comp1140.ass2.ai;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.State;

import java.util.function.Consumer;

public abstract class AI {

    /**
     * Get a move for a particular state
     * @param state the state to get a move for
     * @param callback the function to call when the move has been found.
     */
    public abstract void getMoveForState(State state, Consumer<Move> callback);

    /*

      Notes from Zack:

      As per our discussion Olivia, I removed most of the code that was in here
      We can go back and get it if any of it end up being needed.

      But basically when we make a specific AI it can subclass this class here.
      As such, this class is only abstract.

      For an AI to be able to successfully make a move, it needs to implement
      a function that will be called by the GameScene. Since this class is
      abstract, it doesn't need to implement the method itself. This is the
      getMoveForState method above.
     */

}
