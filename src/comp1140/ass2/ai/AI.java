package comp1140.ass2.ai;

public abstract class AI implements MoveMaker {

    /*

      Notes from Zack:

      As per our discussion Olivia, I removed most of the code that was in here
      We can go back and get it if any of it end up being needed.

      But basically when we make a specific AI it can subclass this class here.
      As such, this class is only abstract.

      For an AI to be able to successfully make a move, it needs to implement
      the function defined in the MoveMaker interface. This function takes in
      a game state and a callback. When a move is decided, it should call the
      callback with a Move that has been decided.

      Since this class is abstract, it doesn't need to implement the method
      itself.
     */

}
