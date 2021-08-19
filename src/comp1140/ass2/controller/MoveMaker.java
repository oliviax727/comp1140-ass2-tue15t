package comp1140.ass2.controller;

import comp1140.ass2.model.Move;
import comp1140.ass2.model.State;

public interface MoveMaker {
    Move getMove(State state);
}
