package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy implements AIStrategy {
  @Override
  public void strategise(AIDifficulty context, Object playerPrevChoice) {
    Colour aiChosen = Colour.getRandomColourForAi();
    Colour aiGuess = Colour.getRandomColourForAi();
    context.setAiChosen(aiChosen);
    context.setAiGuess(aiGuess);
  }
}
