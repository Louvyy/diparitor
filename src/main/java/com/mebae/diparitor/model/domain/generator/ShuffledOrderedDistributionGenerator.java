package com.mebae.diparitor.model.domain.generator;

import com.mebae.diparitor.model.domain.configuration.TournamentConfiguration;
import com.mebae.diparitor.model.domain.genetic.mutation.Match;
import com.mebae.diparitor.model.domain.genetic.mutation.Tournament;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import static com.mebae.diparitor.utils.RandomUtils.newShuffledList;

/**
 * Generates an initial {@link Tournament} by distributing players to games in order of
 * descending participation count, then shuffling each game's players.
 *
 * <p>
 * This approach attempts to balance player assignments while adding randomness within each game to
 * reduce potential local minima in the genetic algorithm.
 *
 * <p>
 * Note: Because of the deterministic ordered distribution, this method may consistently produce
 * similar initial configurations, increasing the risk of the algorithm getting trapped in the same
 * local optima on repeated runs.
 */
public final class ShuffledOrderedDistributionGenerator implements RandomTournamentGenerator {
  /**
   * Generates a viable tournament setup by cyclically assigning players across games sorted by
   * participation count, then shuffling each game's player list.
   *
   * @param tournamentConfiguration the tournament setup including players and powers
   * @return a {@link Tournament} instance with players distributed and shuffled
   */
  @Override
  public Tournament generate(TournamentConfiguration tournamentConfiguration) {

    var gameCount = tournamentConfiguration.getMatchCount();
    var games = Stream.generate(() -> new ArrayList<String>()).limit(gameCount).toList();
    var powers = tournamentConfiguration.getPowers();
    var currentIndex = new AtomicInteger();
    tournamentConfiguration.getPlayers()
        .entrySet()
        .stream()
        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
        .forEach(entry -> {
          for (int __ = 0; __ < entry.getValue(); __++) {
            games.get(currentIndex.get()).addLast(entry.getKey());
            currentIndex.set((currentIndex.get() + 1) % gameCount);
          }
        });

    var gameList =
        games.stream().map(game -> new Match(powers, newShuffledList(game))).toList();

    return new Tournament(powers.size(), tournamentConfiguration.participationCount(), gameList, powers.powerBalanceEvaluator());
  }
}
