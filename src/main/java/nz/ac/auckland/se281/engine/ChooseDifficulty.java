package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class ChooseDifficulty {
  public static AIDifficulty createAI(Difficulty difficulty) {

    if (difficulty == Difficulty.EASY) {
      return new EasyDifficulty();
    }
    if (difficulty == Difficulty.MEDIUM) {
      return new MediumDifficulty();
    }
    if (difficulty == Difficulty.HARD) {
      return new HardDifficulty();
    } else {
      return null;
    }
  }
}
