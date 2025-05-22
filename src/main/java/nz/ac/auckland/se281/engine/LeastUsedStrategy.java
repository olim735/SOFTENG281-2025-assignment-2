package nz.ac.auckland.se281.engine;

import java.util.List;
import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements AIStrategy {
  @Override
  @SuppressWarnings("unchecked")
  public void strategise(AIDifficulty context, Object data) {

    List<Colour> humanHistory = (List<Colour>) data;

    int[] counts = new int[Colour.values().length];
    for (Colour c : humanHistory) {
      counts[c.ordinal()]++;
    }

    // Find the index with the minimum count (ties resolved by order)
    int minIndex = 0;
    for (int i = 1; i < counts.length; i++) {
      if (counts[i] < counts[minIndex]) {
        minIndex = i;
      }
    }
    Colour aiGuess = Colour.values()[minIndex];
    Colour aiChosen = Colour.getRandomColourForAi();

    context.setAIChosen(aiChosen);
    context.setAIGuess(aiGuess);
  }
}
