package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import java.util.List;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class HardDifficulty implements AIDifficulty {
  private Colour aiGuess;
  private Colour aiChosen;
  private List<Colour> humanHistory = new ArrayList<>();
  private final AIStrategy randomStrategy = new RandomStrategy();
  private final AIStrategy avoidLastStrategy = new AvoidLastStrategy();
  private final AIStrategy leastUsedStrategy = new LeastUsedStrategy();
  private AIStrategy currentStrategy;
  private int roundNumber = 1;
  private int lastPoints = 0;

  public HardDifficulty() {
    currentStrategy = randomStrategy;
  }

  @Override
  public void playResponse(Colour playerChoice) {
    if (roundNumber == 1 || roundNumber == 2) {
      currentStrategy = randomStrategy;
    } else if (roundNumber == 3) {
      currentStrategy = leastUsedStrategy;
    } else {
      // From round 4 onward
      if (lastPoints == 0) {
        // Switch between AvoidLast and LeastUsed
        if (currentStrategy == leastUsedStrategy) {
          currentStrategy = avoidLastStrategy;
        } else {
          currentStrategy = leastUsedStrategy;
        }
      }
      // else: keep currentStrategy as is
    }

    // Call the chosen strategy
    if (currentStrategy == leastUsedStrategy) {
      // Pass human history up to previous round
      currentStrategy.strategise(this, new ArrayList<>(humanHistory));
    } else if (currentStrategy == avoidLastStrategy && !humanHistory.isEmpty()) {
      // Pass previous human move
      Colour prevHuman = humanHistory.get(humanHistory.size() - 1);
      currentStrategy.strategise(this, prevHuman);
    } else {
      // For random or no previous human move
      currentStrategy.strategise(this, null);
    }

    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, aiChosen, aiGuess);

    humanHistory.add(playerChoice);
    roundNumber++;
  }

  // Call this after each round, before the next round's playResponse
  public void setLastPoints(int points) {
    this.lastPoints = points;
  }

  @Override
  public void setAIGuess(Colour guess) {
    this.aiGuess = guess;
  }

  @Override
  public void setAIChosen(Colour chosen) {
    this.aiChosen = chosen;
  }

  @Override
  public Colour aiGuess() {
    return aiGuess;
  }

  @Override
  public Colour aiChosen() {
    return aiChosen;
  }

  public List<Colour> getHumanHistory() {
    return humanHistory;
  }
}
