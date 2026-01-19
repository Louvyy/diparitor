package com.mebae.diparitor.model.dto.output;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 *
 * @param tournamentPairing String1 = Power, String2 = Player
 */
public record TournamentPairingDTO(List<Map<String, String>> tournamentPairing) {
  public TournamentPairingDTO {
    // TODO vérifs plus poussées ?
    Objects.requireNonNull(tournamentPairing);
  }
}
