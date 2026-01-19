package com.mebae.diparitor.model.domain.power;

import com.mebae.diparitor.model.domain.fitness.PowerBalanceEvaluator;

import java.util.*;
import java.util.stream.Collectors;

import static com.mebae.diparitor.model.domain.fitness.PowerBalanceEvaluator.evaluatePowerBalance;

// TODO Javadoc - Liste des pouvoirs du tournois, garde le même ordre
public sealed interface TournamentPowerList permits TournamentPowerList.PowerListWithDifficulty, TournamentPowerList.PowerListWithoutDifficulty {
  List<Power> powers();

  PowerBalanceEvaluator powerBalanceEvaluator();

  default Power get(int index) {
    return powers().get(index);
  }

  default int size() {
    return powers().size();
  }

  static TournamentPowerList of(Map<String, Double> input, boolean hasDifficulty) {
    Objects.requireNonNull(input);
    return hasDifficulty
      ? PowerListWithDifficulty.of(input)
      : PowerListWithoutDifficulty.of(input.keySet());
  }

  final class PowerListWithDifficulty implements TournamentPowerList {
    private final List<Power> powers;

    private PowerListWithDifficulty(Set<Power> powers) {
      Objects.requireNonNull(powers);
      if (powers.stream().anyMatch(p -> !p.hasDifficulty())) {
        throw new IllegalArgumentException("All powers must have difficulty");
      }
      this.powers = List.copyOf(powers);
    }

    private static PowerListWithDifficulty of(Map<String, Double> input) {
      var powers = input.entrySet().stream()
        .map(e -> Power.withDifficulty(e.getKey(), e.getValue()))
        .collect(Collectors.toUnmodifiableSet());
      return new PowerListWithDifficulty(powers);
    }

    @Override
    public List<Power> powers() {
      return powers;
    }

    @Override
    public PowerBalanceEvaluator powerBalanceEvaluator() {
      return PowerBalanceEvaluator::evaluatePowerBalance;
    }
  }

  final class PowerListWithoutDifficulty implements TournamentPowerList {
    private final List<Power> powers;

    private PowerListWithoutDifficulty(Set<Power> powers) {
      Objects.requireNonNull(powers);
      if (powers.stream().anyMatch(Power::hasDifficulty)) {
        throw new IllegalArgumentException("All powers must be without difficulty");
      }
      this.powers = List.copyOf(powers);
    }

    private static PowerListWithoutDifficulty of(Set<String> input) {
      var powers = input.stream()
        .map(Power::withoutDifficulty)
        .collect(Collectors.toUnmodifiableSet());
      return new PowerListWithoutDifficulty(powers);
    }

    @Override
    public List<Power> powers() {
      return powers;
    }

    @Override
    public PowerBalanceEvaluator powerBalanceEvaluator() {
      return _ -> 0.0;
    }
  }
}
