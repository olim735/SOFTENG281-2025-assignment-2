package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class EasyDifficulty implements AIDifficulty {
  public Colour AIGuess;
  public Colour AIChosen;
  public Colour playerChoice;

  @Override
  public void playResponse(Colour playerChoice) {
    AIChosen = Colour.getRandomColourForAi();
    AIGuess = Colour.getRandomColourForAi();
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, AIChosen, AIGuess);
  }

  public Colour AIGuess() {
    return AIGuess;
  }

  public Colour AIChosen() {
    return AIChosen;
  }
}
