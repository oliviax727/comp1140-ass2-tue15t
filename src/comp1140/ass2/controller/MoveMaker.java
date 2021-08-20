package comp1140.ass2.controller;

import comp1140.ass2.model.Step;
import comp1140.ass2.model.State;

public interface MoveMaker {
    Step getStep(State gameState);
}
