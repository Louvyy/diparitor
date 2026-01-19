package com.mebae.diparitor.model.domain.generator;

import com.mebae.diparitor.model.domain.configuration.TournamentConfiguration;
import com.mebae.diparitor.model.domain.genetic.mutation.Tournament;

/**
 * Functional interface representing a strategy for generating an initial genetic tournament.
 *
 * <p>
 * Implementations of this interface define how to create an initial {@link Tournament}
 * from a given {@link TournamentConfiguration}.
 *
 * @see Tournament
 * @see TournamentConfiguration
 */
@FunctionalInterface
public interface RandomTournamentGenerator {
  /**
   * Generates an initial tournament based on a specific strategy.
   *
   * @param tournamentConfiguration the configuration of the tournament, including the list of players,
   *                        number of games, powers, and participation constraints.
   * @return an initial {@link Tournament} ready for evaluation or optimization.
   */
  Tournament generate(TournamentConfiguration tournamentConfiguration);
}
