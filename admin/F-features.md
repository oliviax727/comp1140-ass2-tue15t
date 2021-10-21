In addition to the features that are auto-graded, the graphical user interface
of our project implements the following features:

 - A simple placement viewer (Task 4)
 - A basic playable Pur game
 - A basic playable Pur game only allows valid games to be played (Task 9)
 - Generates simple Pur moves (Task 10)
 - Generates smart Pur moves (Task 12)
 - A basic playable Contra game only allows valid games to be played (Task 9)
 - Generates simple Contra moves (Task 13)
 - Generates smart Contra moves (Task 13) (although they are not optimised to the Contra game, so they are not really that smart)
 - An interactive menu which allows the user to choose whether to play a game or use the viewer. It also allows them to select the game mode and whether they would like to play with the AIs or not
 - Two modes for viewing the dice in both the viewer and the playable game:
    - A "classic" view where the dice appear like physical dice. The user can hover to see the other sides of the dice
    - A "123456" view where the dice have the number on all the non-bottom sides written on the die graphic
 - **For our "Task 15: variants"**, animations are integrated seamlessly throughout the user interface:
    - Buttons in the main menu and game UI animate when they are hovered over or clicked
    - The die objects on the board animate when they are hovered over or clicked by growing and shrinking
    - When a move is made or when a user selects a die to make a move, the action of the move on the board is animated as the die fades out of one position and fades in to another.
    - The same fade in/out animation is present in the "Dice Net" on the right of the game view
    - When an AI makes a move, the move is animated on the user interface so that the user can see the full move
    - **Most impressively**, in the Contra game mode, when a battle occurs, the UI plays a fully descriptive sequence of animations which clarifies the outcome and scores involved in the battle.