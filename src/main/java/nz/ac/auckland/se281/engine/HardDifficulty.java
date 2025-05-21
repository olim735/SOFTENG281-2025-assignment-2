package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class HardDifficulty implements AIDifficulty {
  public Colour AIGuess;
  public Colour AIChosen;
  public Colour playerPrev;
  int roundnumber = 1;

  @Override
  public void playResponse(Colour playerChoice) {
    if (roundnumber == 1 || roundnumber == 2) {
      AIChosen = Colour.getRandomColourForAi();
      AIGuess = Colour.getRandomColourForAi();
      MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, AIChosen, AIGuess);

    } else if (roundnumber == 3) {
      AIChosen = Colour.getRandomColourForAi();
      AIGuess = Colour.getRandomColourExcluding(playerPrev);
      MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, AIChosen, AIGuess);

    } else {
    }

    playerPrev = playerChoice;
    roundnumber++;
  }

  public Colour AIGuess() {
    return AIGuess;
  }

  public Colour AIChosen() {
    return AIChosen;
  }
}
