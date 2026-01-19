package com.mebae.diparitor.model.domain.configuration;

import com.mebae.diparitor.model.domain.genetic.fitness.PowerBalanceEvaluator;
import com.mebae.diparitor.model.domain.power.TournamentPowerList;

import java.util.Map;
import java.util.Objects;

/**
 * Represents the setup of a Diplomacy tournament.
 */
public final class TournamentConfiguration {
  private final TournamentPowerList powers;
  private final Map<String, Integer> playersParticipationMap;
  private final int participationCount;
  private final int matchCount;

  private TournamentConfiguration(TournamentPowerList powers, Map<String, Integer> playersParticipationMap, int participationCount, int matchCount) {
    this.powers = Objects.requireNonNull(powers);
    this.playersParticipationMap = Map.copyOf(playersParticipationMap);
    if (participationCount < 2) {
      throw new IllegalArgumentException("There must be at least 2 participations");
    }
    this.participationCount = participationCount;
    if (matchCount < 1) {
      throw new IllegalArgumentException("There must be at least 1 match");
    }
    this.matchCount = matchCount;
  }

  public static TournamentConfiguration of(TournamentPowerList powers, Map<String, Integer> playersParticipationMap) {
    Objects.requireNonNull(powers);
    var powerCount = powers.size();
    if (powerCount < 2) {
      throw new IllegalArgumentException("There must be at least 2 powers");
    }
    var playersParticipationMapCopy = Map.copyOf(playersParticipationMap);
    var participationCount = playersParticipationMapCopy.values().stream().mapToInt(Integer::intValue).sum();
    if (participationCount % powerCount != 0) {
      throw new IllegalArgumentException(
        "The total participation count must be divisible by the number of powers");
    }
    var matchCount = participationCount / powerCount;
    var maxParticipationCount =
      playersParticipationMapCopy.values().stream().mapToInt(Integer::intValue).max().orElseThrow();
    if (maxParticipationCount > matchCount) {
      throw new IllegalArgumentException("A player can't participate in more than the total of matches");
    }
    return new TournamentConfiguration(powers, playersParticipationMapCopy, participationCount, matchCount);
  }

  public PowerBalanceEvaluator powerBalanceEvaluator() {
    return powers.powerBalanceEvaluator();
  }

  /**
   * Returns the set of players in the tournament.
   *
   * @return the set of registered players
   */
  public Map<String, Integer> getPlayers() {
    return playersParticipationMap;
  }

  /**
   * Returns the list of powers in the tournament.
   *
   * @return the list of powers
   */
  public TournamentPowerList getPowers() {
    return powers;
  }

  public int getMatchCount() {
    return matchCount;
  }

  public int participationCount() {
    return participationCount;
  }

  /**
   * Returns a string representation of the tournament setup.
   * This includes the number of players, powers, players per match, and the total number of matchs.
   *
   * @return a formatted string summarizing the tournament setup
   */ // TODO playersParticipationMap est une map maintenant
  @Override
  public String toString() {
    return "TournamentSetup {\n" + "  Players (" + playersParticipationMap.size() + "): " + playersParticipationMap
      + ",\nPowers (" + powers.size() + "): " + powers + ",\n" + '}';
  }
}
