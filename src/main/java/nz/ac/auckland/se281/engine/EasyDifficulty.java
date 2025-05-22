package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class EasyDifficulty implements AIDifficulty {
  private Colour aiGuess;
  private Colour aiChosen;
  private final AIStrategy strategy = new RandomStrategy();
  private int lastPoints = 0;

  @Override
  public void playResponse(Colour playerChoice) {
    strategy.strategise(this, null); // No previous player move needed for easy
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, aiChosen, aiGuess);
  }

  @Override
  public void setAIGuess(Colour guess) {
    this.aiGuess = guess;
  }

  @Override
  public void setAIChosen(Colour chosen) {
    this.aiChosen = chosen;
  }

  @Override
  public Colour aiGuess() {
    return aiGuess;
  }

  @Override
  public Colour aiChosen() {
    return aiChosen;
  }

  public void setLastPoints(int points) {
    this.lastPoints = points;
  }
}
