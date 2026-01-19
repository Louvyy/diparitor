package com.mebae.diparitor.model.domain.genetic.fitness;

import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Objects;

/**
 * Represents the fitness score of a tournament configuration.
 * <p>
 * The fitness score is composed of three components:
 * <ul>
 *   <li>{@code powerDiversityScore} – measures how diverse the powers assigned to players are,
 *       between 0 and {@link Long#MAX_VALUE}.</li>
 *   <li>{@code opponentDiversityScore} – measures how diverse the opponents each player faces are,
 *       between 0 and {@link Long#MAX_VALUE}.</li>
 *   <li>{@code powerBalanceScore} – measures how balanced the difficulty of powers is across players,
 *       between 0 and {@link Double#MAX_VALUE}.</li>
 * </ul>
 * <p>
 * Instances of this record are comparable using {@link #compareTo(FitnessScore)},
 * which compares first by {@code powerDiversityScore}, then by {@code opponentDiversityScore},
 * and finally by {@code powerBalanceScore}.
 *
 * @param powerDiversityScore       the diversity score of powers
 * @param opponentDiversityScore    the diversity score of opponents
 * @param powerBalanceScore         the balance score of power difficulties
 */
public record FitnessScore(long powerDiversityScore, long opponentDiversityScore, double powerBalanceScore)
  implements Comparable<FitnessScore> {

  @Override
  public int compareTo(@NotNull FitnessScore other) {
    Objects.requireNonNull(other);
    return Comparator
      .comparingDouble(FitnessScore::powerDiversityScore)
      .thenComparingDouble(FitnessScore::opponentDiversityScore)
      .thenComparingDouble(FitnessScore::powerBalanceScore)
      .compare(this, other);
  }
}
