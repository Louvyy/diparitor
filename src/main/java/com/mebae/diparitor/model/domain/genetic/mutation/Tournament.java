package com.mebae.diparitor.model.domain.genetic.mutation;

import com.mebae.diparitor.model.domain.fitness.PowerBalanceEvaluator;
import com.mebae.diparitor.model.domain.power.Power;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.mebae.diparitor.utils.RandomUtils.*;

// TODO JAVADOC
/**
 * Represents a complete assignment of players to powers for a whole tournament.
 * This includes all matches and all pairings.
 */
public final class Tournament {
  private final int matchCount;
  private final int powerCount;
  private final int participationCount;
  private final List<Match> matchList;
  private final PowerBalanceEvaluator powerBalanceEvaluator;

  public Tournament(int powerCount, int participationCount, List<Match> matchList, PowerBalanceEvaluator powerBalanceEvaluator) {
    if (powerCount < 2) {
      throw new IllegalArgumentException("There must be at least 2 powers");
    }
    this.powerCount = powerCount;
    if (participationCount < 2) {
      throw new IllegalArgumentException("There must be at least 2 participations");
    }
    this.participationCount = participationCount;
    this.matchList = List.copyOf(matchList);
    this.matchCount = matchList.size();
    this.powerBalanceEvaluator = Objects.requireNonNull(powerBalanceEvaluator);
  }

  public Set<Integer> computeSwappableMatchIndexes(String player, int currentMatchIndex) {
    return IntStream.range(0, matchList.size())
        .filter(i -> i == currentMatchIndex || !matchList.get(i).containsPlayer(player)).boxed()
        .collect(Collectors.toSet());
  }

  public Tournament computeRandomViablePlayerSwap() {
    var firstMatchIndex = randomNonNegativeNumber(matchCount);
    var firstPlayerIndex = randomNonNegativeNumber(powerCount);
    var firstMatch = matchList.get(firstMatchIndex);
    var firstPlayer = firstMatch.getPlayer(firstPlayerIndex);
    var firstSwappableMatchIndexSet = computeSwappableMatchIndexes(firstPlayer, firstMatchIndex);
    int secondMatchIndex;
    int secondPlayerIndex;
    String secondPlayer;
    Match secondMatch;

    while (true) {
      secondMatchIndex = pickRandom(firstSwappableMatchIndexSet);
      secondPlayerIndex =
          secondMatchIndex == firstMatchIndex ? randomNonNegativeNumberExcept(powerCount,
                                                                            firstPlayerIndex)
              : randomNonNegativeNumber(powerCount);
      secondMatch = matchList.get(secondMatchIndex);
      secondPlayer = secondMatch.getPlayer(secondPlayerIndex);
//      if (firstMatchIndex == secondMatchIndex || !firstMatch.containsPlayer(secondPlayer)) {
//        break;
//      }
      var secondSwappableMatchIndexSet = computeSwappableMatchIndexes(secondPlayer, secondMatchIndex);
      if (secondSwappableMatchIndexSet.contains(firstMatchIndex)) {
        break;
      }
    }

    if (firstMatchIndex == secondMatchIndex) {
      firstMatch = firstMatch.withReplacedPlayer(firstPlayerIndex, secondPlayer);
      firstMatch = firstMatch.withReplacedPlayer(secondPlayerIndex, firstPlayer);
      return withReplacedMatch(firstMatchIndex, firstMatch);
    }
    firstMatch = firstMatch.withReplacedPlayer(firstPlayerIndex, secondPlayer);
    secondMatch = secondMatch.withReplacedPlayer(secondPlayerIndex, firstPlayer);
    return withReplacedMatches(firstMatchIndex, firstMatch, secondMatchIndex, secondMatch);
  }

  private Tournament withReplacedMatches(int index1, Match match1, int index2, Match match2) {
    var newMatchList = new ArrayList<>(matchList);
    newMatchList.set(index1, match1);
    newMatchList.set(index2, match2);
    return new Tournament(powerCount, participationCount, newMatchList, powerBalanceEvaluator);
  }

  private Tournament withReplacedMatch(int index1, Match match1) {
    var newMatchList = new ArrayList<>(matchList);
    newMatchList.set(index1, match1);
    return new Tournament(powerCount, participationCount, newMatchList, powerBalanceEvaluator);
  }

//  /**
//   *
//   * @return true if all matchs are individually viable
//   */
//  public boolean isViable() {
//    return matchList.stream().allMatch(Match::isViable);
//  }

  public Map<String, List<Power>> computePlayerPowerList() {
    return matchList.stream().flatMap(match -> match.computePairings().stream())
      .collect(Collectors.groupingBy(
        Map.Entry::getKey,
        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
      ));
  }

  public Map<String, List<String>> computePlayerOpponentList() {
    return matchList.stream().flatMap(match -> match.computeOpponents().stream()).collect(
        Collectors.toMap(Map.Entry::getKey, entry -> new ArrayList<>(entry.getValue()),
                         (existing, replacement) -> {
                           existing.addAll(replacement);
                           return existing;
                         }));
  }

  public List<Map<String, String>> toPairingResult() {
    return matchList.stream().map(Match::computePairingsByPower).toList();
  }

  public int participationCount() {
    return participationCount;
  }

  public PowerBalanceEvaluator powerBalanceEvaluator() {
    return powerBalanceEvaluator;
  }
}
