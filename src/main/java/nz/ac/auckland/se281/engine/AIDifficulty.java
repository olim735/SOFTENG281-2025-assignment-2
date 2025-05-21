package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public interface AIDifficulty {
  void playResponse(Colour playerChoice);

  public Colour AIGuess();

  public Colour AIChosen();
}
