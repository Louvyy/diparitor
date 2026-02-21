package com.mebae.diparitor.model.domain.genetic.fitness;

import com.mebae.diparitor.model.domain.power.Power;

import java.util.List;
import java.util.Map;

import static com.mebae.diparitor.utils.DoubleUtils.computeVariance;

@FunctionalInterface
public interface PowerBalanceEvaluator {
  double evaluate(Map<String, List<Power>> playerPowerList);

  PowerBalanceEvaluator evaluatePowerBalance = (Map<String, List<Power>> playerPowerList) -> {
    var averagePowerDifficultyByPlayer = averagePowerDifficultyByPlayer(playerPowerList);
    return computeVariance(averagePowerDifficultyByPlayer);
  };

  PowerBalanceEvaluator evaluateNoPowerDifficulty = (Map<String, List<Power>> playerPowerList) -> 0.0;

  private static List<Double> averagePowerDifficultyByPlayer(
    Map<String, List<Power>> playerPowerList) {
    return playerPowerList.values()
      .stream()
      .map(PowerBalanceEvaluator::averagePowerDifficulty)
      .toList();
  }

  private static double averagePowerDifficulty(List<Power> powerList) {
    return powerList.stream()
      .mapToDouble(power -> power.difficulty().orElseThrow())
      .average()
      .orElseThrow();
  }
}
