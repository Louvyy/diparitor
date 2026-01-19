package com.mebae.diparitor.model.domain.genetic.mutation;

import com.mebae.diparitor.model.domain.power.Power;
import com.mebae.diparitor.model.domain.power.TournamentPowerList;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// TODO JAVADOC
public final class Match {
  private final List<String> players;
  private final TournamentPowerList powers;
  private Set<String> playerSet = null;

  public Match(TournamentPowerList powers, List<String> players) {
    this.powers = Objects.requireNonNull(powers);
    this.players = List.copyOf(players);
    if (players.size() != powers.size()) {
      throw new IllegalArgumentException("The number of players must match the number of powers");
    }
  }

//  public boolean isViable() {
//    return players.size() == players.stream().distinct().count();
//  }

  public Match withReplacedPlayer(int playerIndex, String newPlayer) {
    var newPlayers = new ArrayList<>(players);
    newPlayers.set(playerIndex, newPlayer);
    return new Match(powers, newPlayers);
  }

  public String getPlayer(int index) {
    return players.get(index);
  }

  public Set<Map.Entry<String, Power>> computePairings() {
    return IntStream.range(0, players.size())
        .mapToObj(i -> Map.entry(players.get(i), powers.get(i)))
        .collect(Collectors.toSet());
  }

  public Map<String, String> computePairingsByPower() {
    return IntStream.range(0, powers.size()).boxed()
        .collect(Collectors.toMap(index -> powers.get(index).name(), players::get));
  }

  public List<Map.Entry<String, List<String>>> computeOpponents() {
    return players.stream()
        .map(registeredPlayer -> Map.entry(registeredPlayer, getPlayerOpponents(registeredPlayer)))
        .toList();
  }

  private List<String> getPlayerOpponents(String player) {
    return players.stream().filter(opponent -> !opponent.equals(player)).toList();
  }

  public boolean containsPlayer(String player) {
    if (playerSet == null) {
      playerSet = Set.copyOf(players);
    }
    return playerSet.contains(player);
  }

  @Override
  public String toString() {
    return String.join(", ", players);
  }
}
