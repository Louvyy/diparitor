package com.mebae.diparitor.viewmodel;

import com.mebae.diparitor.model.dto.input.TournamentConfigurationDTO;
import com.mebae.diparitor.model.service.TournamentService;
import com.mebae.diparitor.view.console.Console;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.Map;

public final class TournamentViewModel {
  private final StringProperty tournamentPairingStringProperty = new SimpleStringProperty();
  private final TournamentService tournamentService = new TournamentService();

  public StringProperty tournamentPairingStringProperty() {
    return tournamentPairingStringProperty;
  }

  public void computeBestTournament(boolean hasDifficulty, Map<String, Double> powers, Map<String, Integer> playersParticipationMap) {
    // TODO convertir données java fx en boolean hasDifficulty, Map<String, Double> powers, Map<String, Integer> playersParticipationMap
    var tournamentPairing = tournamentService
      .computeBestTournament(new TournamentConfigurationDTO(hasDifficulty, powers, playersParticipationMap))
      .tournamentPairing();
    tournamentPairingStringProperty.set(Console.tournamentPairing(tournamentPairing));
  }
}
