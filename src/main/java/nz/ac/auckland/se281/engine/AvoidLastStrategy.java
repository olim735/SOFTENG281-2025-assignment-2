package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLastStrategy implements AIStrategy {
  @Override
  public void strategise(AIDifficulty context, Object data) {
    Colour prevColour = (Colour) data;
    Colour aiChosen = Colour.getRandomColourForAi();
    Colour aiGuess = Colour.getRandomColourExcluding(prevColour);
    context.setAiChosen(aiChosen);
    context.setAiGuess(aiGuess);
  }
}
