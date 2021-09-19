# Structure Outline

This document outlines some detail of how the solution architecture is structured.

The architecture is loosely based on the Model-View-Controller design pattern, but with some modifications.

Out **model** package serves the purpose of the model. That is, it defines classes which we use to store the data of the project. These classes also enforce the business logic relating to the specific objects of the Cublino game, such as the dice themselves.

Our **gui** package serves the purpose of both the View and Controller roles in the Model-View-Controller design pattern. It stores the two JavaFX applications themselves, and contains subclasses of relevant JavaFX classes that are used by the two `Application`s.

Our **ai** package contains all the code relevant to the ai player in addition to the `MoveMaker` interface.