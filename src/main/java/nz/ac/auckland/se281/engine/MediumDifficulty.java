package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class MediumDifficulty implements AIDifficulty {
  private Colour aiGuess, aiChosen, playerPrev;
  private int roundNumber = 1;
  private AIStrategy strategy;
  private int lastPoints = 0;

  @Override
  public void playResponse(Colour playerChoice) {
    if (roundNumber == 1) {
      strategy = new RandomStrategy();
    } else {
      strategy = new AvoidLastStrategy();
    }
    strategy.strategise(this, playerPrev);
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, aiChosen, aiGuess);
    playerPrev = playerChoice;
    roundNumber++;
  }

  @Override
  public void setAIGuess(Colour guess) {
    aiGuess = guess;
  }

  @Override
  public void setAIChosen(Colour chosen) {
    aiChosen = chosen;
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
