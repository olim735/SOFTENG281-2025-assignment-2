package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private AIDifficulty AI;
  public Colour playerChose;
  public Colour playerGuess;
  private int pointsEarnable = 1;
  private Colour powerColour = Colour.BLUE;
  private boolean gameActive;
  private int playerTotalPoints;
  private int aiTotalPoints;
  private int numRounds;
  private String name;
  private int counter;
  private String[] colourArray;

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Defining variables
    AI = ChooseDifficulty.createAi(difficulty);
    this.numRounds = numRounds;
    name = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(name);
    counter = 1;
    gameActive = true;
    playerTotalPoints = 0;
    aiTotalPoints = 0;
  }

  public void play() {
    // Check if a game is active
    if (gameActive) {
      MessageCli.START_ROUND.printMessage(String.valueOf(counter), String.valueOf(numRounds));
      MessageCli.ASK_HUMAN_INPUT.printMessage();
      // Check round number for power round
      if (counter % 3 == 0) {
        powerColour = Colour.getRandomColourForPowerColour();
        MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour.toString());
      }
      // Until valid answer is given
      while (true) {
        colourArray = new String[0];
        String input = Utils.scanner.nextLine().trim();
        colourArray = input.split("\\s+");
        // Split answer into array and check if answer is long enough
        if (colourArray.length != 2) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        playerChose = Colour.fromInput(colourArray[0]);
        playerGuess = Colour.fromInput(colourArray[1]);
        // Check if answer is valid

        if (playerChose == null || playerGuess == null) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        MessageCli.PRINT_INFO_MOVE.printMessage(name, playerChose, playerGuess);
        break;
      }
      AI.playResponse(playerChose);
      // Check for AI bs player response
      if (playerGuess.equals(AI.aiChosen())) {
        pointsEarnable = 1;
        if (counter % 3 == 0 & (powerColour.equals(playerGuess))) {
          pointsEarnable = 3;
        }
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(name, pointsEarnable);
        playerTotalPoints = playerTotalPoints + pointsEarnable;
      } else {
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(name, "0");
      }

      //////////////////////

      if (playerChose.equals(AI.aiGuess())) {
        pointsEarnable = 1;
        if (counter % 3 == 0 & (powerColour.equals(AI.aiGuess()))) {
          pointsEarnable = 3;
        }
        AI.setLastPoints(pointsEarnable);
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, pointsEarnable);
        aiTotalPoints = aiTotalPoints + pointsEarnable;
      } else {
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, "0");
        AI.setLastPoints(0);
      }
      counter++;
      // end game messages
      if (counter == numRounds + 1) {
        MessageCli.PRINT_END_GAME.printMessage();
        MessageCli.PRINT_PLAYER_POINTS.printMessage(name, playerTotalPoints);
        MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiTotalPoints);
        if (playerTotalPoints > aiTotalPoints) {
          MessageCli.PRINT_WINNER_GAME.printMessage(name);
        } else if (aiTotalPoints > playerTotalPoints) {
          MessageCli.PRINT_WINNER_GAME.printMessage(AI_NAME);

        } else {
          MessageCli.PRINT_TIE_GAME.printMessage();
        }
        gameActive = false;
      }

    } else {
      // if game is not active
      MessageCli.GAME_NOT_STARTED.printMessage();
    }
  }

  public void showStats() {
    if (gameActive) {
      MessageCli.PRINT_PLAYER_POINTS.printMessage(name, playerTotalPoints);
      MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiTotalPoints);
    } else {
      MessageCli.GAME_NOT_STARTED.printMessage();
    }
  }
}
