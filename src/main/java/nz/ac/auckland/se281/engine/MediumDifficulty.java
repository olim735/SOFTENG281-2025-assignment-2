package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class MediumDifficulty implements AIDifficulty {
  private Colour aiGuess;
  private Colour aiChosen;
  private Colour playerPrev;
  private int roundNumber = 1;
  private AIStrategy strategy;

  @Override
  public void playResponse(Colour playerChoice) {
    // set strategy based on round number
    if (roundNumber == 1) {
      strategy = new RandomStrategy();
    } else {
      strategy = new AvoidLastStrategy();
    }
    // use current strategy
    strategy.strategise(this, playerPrev);
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, aiChosen, aiGuess);
    // print outcome
    playerPrev = playerChoice;
    roundNumber++;
    // increment round number
  }

  @Override
  public void setAiGuess(Colour guess) {
    aiGuess = guess;
  }

  @Override
  public void setAiChosen(Colour chosen) {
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

  @Override
  public void setLastPoints(int points) {}
}
