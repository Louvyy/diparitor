package com.mebae.diparitor.model.dto.input;

import java.util.Map;
import java.util.Objects;

public record TournamentConfigurationDTO(boolean hasDifficulty, Map<String, Double> powers, Map<String, Integer> playersParticipationMap) {
  public TournamentConfigurationDTO {
    // TODO vérifs plus poussées ?
    Objects.requireNonNull(powers);
    Objects.requireNonNull(playersParticipationMap);
  }
}
