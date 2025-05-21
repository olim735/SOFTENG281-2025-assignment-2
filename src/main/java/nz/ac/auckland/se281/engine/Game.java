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
  private AIDifficulty AI;
  public Colour playerChose, playerGuess;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    AI = ChooseDifficulty.createAI(difficulty); // This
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

      playerChose = Colour.fromInput(colourArray[0]);
      playerGuess = Colour.fromInput(colourArray[1]);

      if (playerChose == null || playerGuess == null) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      }

      MessageCli.PRINT_INFO_MOVE.printMessage(name, playerChose, playerGuess);
      counter++;
      break;
    }
    AI.playResponse();
    System.out.println(AI.AIChosen());

    if (playerGuess.equals(AI.AIChosen())) {
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(name, "1");
    } else {
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(name, "0");
    }

    //////////////////////

    if (playerChose.equals(AI.AIGuess())) {
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, "1");
    } else {
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, "0");
    }
  }

  public void showStats() {}
}
