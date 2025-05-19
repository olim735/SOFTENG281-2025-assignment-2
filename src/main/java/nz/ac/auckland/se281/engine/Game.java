package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;

public class Game {
  int numRounds;
  Difficulty difficulty;
  String name;
  int counter;
  public static String AI_NAME = "HAL-9000";

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    this.numRounds = numRounds;
    MessageCli.WELCOME_PLAYER.printMessage(options);
    counter = 1;
  }

  public void play() {

    MessageCli.START_ROUND.printMessage(String.valueOf(counter), String.valueOf(numRounds));
    counter++;
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    String input = Utils.scanner.nextLine();
  }

  public void showStats() {}
}
