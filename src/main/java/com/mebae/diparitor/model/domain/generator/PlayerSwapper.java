package com.mebae.diparitor.model.domain.generator;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.mebae.diparitor.utils.RandomUtils.*;
import static com.mebae.diparitor.utils.RandomUtils.randomNonNegativeNumber;

public class PlayerSwapper {
  private Set<Integer> swappableMatchIndexSet = Set.of();
  private final List<List<String>> tournamentPlayers;
  private final int matchCount;
  private final int playerCount;

  public PlayerSwapper(List<List<String>> tournamentPlayers, int playerCount) {
    Objects.requireNonNull(tournamentPlayers);
    if (playerCount < 2) {
      throw new IllegalArgumentException("Power count must be at least 2.");
    }

    this.tournamentPlayers = tournamentPlayers.stream().map(ArrayList::new).collect(Collectors.toList());
    this.matchCount = tournamentPlayers.size();
    this.playerCount = playerCount;
  }

  private static Set<Integer> computeSwappableMatchIndexes(List<List<String>> tournamentPlayers, String player) {
    return IntStream.range(0, tournamentPlayers.size())
      .filter(i -> !tournamentPlayers.get(i).contains(player)).boxed()
      .collect(Collectors.toSet());
  }

  private SwapPlayer randomSecondViableSwapPlayer(SwapPlayer swapPlayer1) {
    if (swappableMatchIndexSet.isEmpty()) {
      throw new IllegalStateException("Can't create second player to swap if first one isn't done.");
    }
    // TODO Vérifs

    while (true) {
      var matchIndex = pickRandom(swappableMatchIndexSet);
      var playerIndex =
        matchIndex == swapPlayer1.matchIndex()
          ? randomNonNegativeNumberExcept(playerCount, swapPlayer1.playerIndex())
          : randomNonNegativeNumber(playerCount);
      var match = tournamentPlayers.get(matchIndex);
      var player = match.get(playerIndex);

      if (!swapPlayer1.match().contains(player)) {
        return new SwapPlayer(matchIndex, playerIndex, match, player);
      }
    }
  }

  private SwapPlayer randomViableSwapPlayer() {
    while (true) {
      var matchIndex = randomNonNegativeNumber(matchCount);
      var playerIndex = randomNonNegativeNumber(playerCount);
      var match = tournamentPlayers.get(matchIndex);
      var player = match.get(playerIndex);
      swappableMatchIndexSet = computeSwappableMatchIndexes(tournamentPlayers, player);

      if (!swappableMatchIndexSet.isEmpty()) {
        return new SwapPlayer(matchIndex, playerIndex, match, player);
      }
    }
  }

  public List<List<String>> swapRandomPlayer() {
    var player1 = randomViableSwapPlayer();
    var player2 = randomSecondViableSwapPlayer(player1);

    swappableMatchIndexSet = Set.of();

    tournamentPlayers.get(player1.matchIndex()).set(player1.playerIndex(), player2.player());
    tournamentPlayers.get(player2.matchIndex()).set(player2.playerIndex(), player1.player());

    return List.copyOf(tournamentPlayers);
  }
}
