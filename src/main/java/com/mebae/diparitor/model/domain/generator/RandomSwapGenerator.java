package com.mebae.diparitor.model.domain.generator;

import com.mebae.diparitor.model.domain.configuration.TournamentConfiguration;
import com.mebae.diparitor.model.domain.genetic.mutation.Match;
import com.mebae.diparitor.model.domain.genetic.mutation.Tournament;
import com.mebae.diparitor.utils.RandomUtils;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Generates an initial {@link Tournament} by randomly shuffling all participants and
 * assigning them to games, followed by random swaps to ensure tournament viability.
 *
 * <p>
 * This generator prioritizes randomness while still guaranteeing a valid tournament state by
 * correcting potential player duplication or constraint violations using swaps.
 */
public final class RandomSwapGenerator implements RandomTournamentGenerator {
  private static boolean isViableMatch(List<String> matchPlayers, int powerCount) {
    return new HashSet<>(matchPlayers).size() == powerCount;
  }

  private static boolean isViableTournament(Collection<List<String>> tournamentPlayers, int powerCount) {
    return tournamentPlayers.stream().allMatch(matchPlayers -> isViableMatch(matchPlayers, powerCount));
  }

  private static List<String> generateParticipantList(Map<String, Integer> participationMap) {
    return participationMap.entrySet().stream()
      .flatMap(entry -> Stream.generate(entry::getKey).limit(entry.getValue()))
      .toList();
  }

  private static List<List<String>> generateRandomTournamentPlayers(int powerCount, Map<String, Integer> participationMap) {
    var participantList = RandomUtils.newShuffledList(generateParticipantList(participationMap));
    var matchCount = participantList.size() / powerCount;

    return IntStream.range(0, matchCount)
      .mapToObj(i -> participantList.subList(i * powerCount, (i + 1) * powerCount))
      .toList();
  }

  private static Collection<List<String>> generateRandomViableTournamentPlayers(int powerCount, Map<String, Integer> participationMap) {
    var tournamentPlayers = generateRandomTournamentPlayers(powerCount, participationMap);
    var swapper = new PlayerSwapper(tournamentPlayers, powerCount);

    while (!isViableTournament(tournamentPlayers, powerCount)) {
      tournamentPlayers = swapper.swapRandomPlayer();
    }
    return tournamentPlayers;
  }

  /**
   * Generates an initial tournament using a randomized distribution strategy, followed by swaps
   * until the tournament becomes viable.
   *
   * @param tournamentConfiguration the setup parameters of the tournament
   * @return a viable {@link Tournament} instance
   */
  @Override
  public Tournament generate(TournamentConfiguration tournamentConfiguration) {
    var powers = tournamentConfiguration.getPowers();
    var tournamentPlayers = generateRandomViableTournamentPlayers(powers.size(), tournamentConfiguration.getPlayers());
    var matchList = tournamentPlayers.stream().map(matchPlayers -> new Match(powers, matchPlayers)).toList();
    return new Tournament(
      powers.size(),
      tournamentConfiguration.participationCount(),
      matchList,
      powers.powerBalanceEvaluator()
    );
  }
}
