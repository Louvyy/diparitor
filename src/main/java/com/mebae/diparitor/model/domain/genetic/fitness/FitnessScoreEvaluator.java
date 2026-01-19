package com.mebae.diparitor.model.domain.genetic.fitness;

import com.mebae.diparitor.model.domain.genetic.mutation.Tournament;

import java.util.*;
import java.util.stream.Gatherer;

// TODO JAVADOC
public final class FitnessScoreEvaluator {
  private FitnessScoreEvaluator() {
  }

  public static FitnessScore evaluate(Tournament tournament) {
    Objects.requireNonNull(tournament);
    var playerPowerList = tournament.computePlayerPowerList();

    var powerDiversityScore = evaluateDiversity(playerPowerList.values());
    var opponentDiversityScore = evaluateDiversity(tournament.computePlayerOpponentList().values());
    var powerBalanceScore = tournament.powerBalanceEvaluator().evaluate(playerPowerList);

    return new FitnessScore(powerDiversityScore, opponentDiversityScore, powerBalanceScore);
  }

  private static <T> long evaluateDiversity(Collection<List<T>> playerElements) {
    return playerElements
      .stream()
      .mapToLong(FitnessScoreEvaluator::sumDuplicatePenalties)
      .sum();
  }

  private static <T> long sumDuplicatePenalties(Collection<T> elements) {
    return elements.stream()
      .gather(countDuplicateElements())
      .mapToLong(FitnessScoreEvaluator::computeDuplicatePenalties)
      .sum();
  }

  private static <T> Gatherer<T, Map<T, Long>, Long> countDuplicateElements() {
    return Gatherer.of(
      HashMap::new, // Initializer
      Gatherer.Integrator.ofGreedy( // Integrator
        (state, element, _) -> {
          state.merge(element, 1L, Long::sum);
          return true;
        }
      ),
      (map1, map2) -> { // Combiner
        map1.forEach((key, value) -> map2.merge(key, value, Long::sum));
        return map2;
      },
      (state, downstream) -> state.forEach((_, value) -> { // Finisher
        if (value > 1) {
          downstream.push(value);
        }
      })
    );
  }

  /**
   * Computes a penalty for duplicate occurrences of an element.
   * <p>
   * The penalty is calculated as the square of (count - 1).
   * This means that a single occurrence (count = 1) incurs no penalty,
   * two occurrences incur a penalty of 1, three occurrences a penalty of 4, and so on.
   * </p>
   *
   * @param count the number of occurrences of the element; must be >= 1
   * @return the penalty associated with the given number of duplicates
   */
  private static long computeDuplicatePenalties(long count) {
    return (count - 1) * (count - 1);
  }
}
