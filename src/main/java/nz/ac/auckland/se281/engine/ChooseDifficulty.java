package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class ChooseDifficulty {
  public static AIDifficulty createAi(Difficulty difficulty) {

    if (difficulty == Difficulty.EASY) {
      return new EasyDifficulty();
      // if difficulty is easy, make the ai easy
    }
    if (difficulty == Difficulty.MEDIUM) {
      return new MediumDifficulty();
      // if difficulty is medium, make the ai medium
    }
    if (difficulty == Difficulty.HARD) {
      return new HardDifficulty();
      /// if difficulty is hard, make the ai hard
    } else {
      return null;
      /// if difficulty is unknown, return null
    }
  }
}
