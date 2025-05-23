package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class EasyDifficulty implements AIDifficulty {
  private Colour aiGuess;
  private Colour aiChosen;
  private final AIStrategy strategy = new RandomStrategy();

  @Override
  public void playResponse(Colour playerChoice) {
    strategy.strategise(this, null); // No previous player move needed for easy
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, aiChosen, aiGuess);
  }

  @Override
  public void setAiGuess(Colour guess) {
    this.aiGuess = guess;
  }

  @Override
  public void setAiChosen(Colour chosen) {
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

  @Override
  public void setLastPoints(int points) {}
}
