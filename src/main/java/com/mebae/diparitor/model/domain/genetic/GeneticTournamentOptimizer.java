package com.mebae.diparitor.model.domain.genetic;

import com.mebae.diparitor.model.domain.genetic.fitness.FitnessScoreEvaluator;
import com.mebae.diparitor.model.domain.genetic.mutation.Tournament;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.Objects;
import java.util.logging.Logger;

import static com.mebae.diparitor.utils.RandomUtils.getSeed;

public class GeneticTournamentOptimizer {
  private static final Logger LOGGER = Logger.getLogger(GeneticTournamentOptimizer.class.getName());
  private static final Dotenv DOTENV = Dotenv.load();

  public Tournament optimize(Tournament initialTournament) {
    var bestTournament = initialTournament;
    var bestFitnessScore = FitnessScoreEvaluator.evaluate(bestTournament);
    var failedMutationStreak = 0;

    while (failedMutationStreak < computeMaxFailedMutation(initialTournament.participationCount())) {
      var mutatedTournament = bestTournament.computeRandomViablePlayerSwap();
      var mutatedFitnessScore = FitnessScoreEvaluator.evaluate(mutatedTournament);
      if (mutatedFitnessScore.compareTo(bestFitnessScore) < 0) {
        bestTournament = mutatedTournament;
        bestFitnessScore = mutatedFitnessScore;
        failedMutationStreak = 0;
        LOGGER.info("Fitness score improvement : " + bestFitnessScore);
      } else {
        failedMutationStreak++;
      }
    }

    LOGGER.info("Optimization complete. Final fitness score : " + bestFitnessScore);
    LOGGER.info("Seed used : " + getSeed());
    LOGGER.info("Failed Mutation Streak : " + failedMutationStreak);

    return bestTournament;
  }

  // TODO Stocker les mutations déjà tentées
  private int computeMaxFailedMutation(int nbPlayers) {
    var maxFailedMutations = Integer.parseInt(Objects.requireNonNull(DOTENV.get("FAILED_MUTATIONS_LIMIT")));
    var maxSwapPossible = nbPlayers * (nbPlayers - 1) / 2;
    if (maxSwapPossible < maxFailedMutations) {
      maxFailedMutations = maxSwapPossible;
    }
    return maxFailedMutations;
  }
}
