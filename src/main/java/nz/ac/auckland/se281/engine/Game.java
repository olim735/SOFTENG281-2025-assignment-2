package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  int numRounds;
  Difficulty difficulty;
  String name;
  int counter;
  String[] colourArray;
  public static String AI_NAME = "HAL-9000";

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    this.numRounds = numRounds;
    name = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(name);
    counter = 1;
  }

  public void play() {
    MessageCli.START_ROUND.printMessage(String.valueOf(counter), String.valueOf(numRounds));
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    if (counter % 3 == 0) {
      Colour powerColour = Colour.getRandomColourForPowerColour();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour.toString());
    }
    while (true) {
      colourArray = new String[0];
      String input = Utils.scanner.nextLine().trim();
      colourArray = input.split("\\s+");

      if (colourArray.length != 2) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      }

      Colour colour1 = Colour.fromInput(colourArray[0]);
      Colour colour2 = Colour.fromInput(colourArray[1]);

      if (colour1 == null || colour2 == null) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      }

      MessageCli.PRINT_INFO_MOVE.printMessage(name, colour1, colour2);
      counter++;
      break;
    }
  }

  public void showStats() {}
}
