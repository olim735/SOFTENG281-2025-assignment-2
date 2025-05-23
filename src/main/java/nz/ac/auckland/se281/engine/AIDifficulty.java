package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public interface AIDifficulty {
  void playResponse(Colour playerChoice);

  void setAiGuess(Colour guess);

  void setAiChosen(Colour chosen);

  Colour aiGuess();

  Colour aiChosen();

  void setLastPoints(int points);
}
