package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class EasyDifficulty implements AIDifficulty {

  @Override
  public void playResponse() {
    MessageCli.PRINT_INFO_MOVE.printMessage(
        Game.AI_NAME, Colour.getRandomColourForAi(), Colour.getRandomColourForAi());
  }
}
