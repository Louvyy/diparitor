package com.mebae.diparitor.model.service;

import com.mebae.diparitor.model.domain.genetic.GeneticTournamentOptimizer;
import com.mebae.diparitor.model.domain.configuration.TournamentConfiguration;
import com.mebae.diparitor.model.domain.generator.RandomSwapGenerator;
import com.mebae.diparitor.model.domain.power.TournamentPowerList;
import com.mebae.diparitor.model.dto.input.TournamentConfigurationDTO;
import com.mebae.diparitor.model.dto.output.TournamentPairingDTO;

public final class TournamentService {

  public TournamentPairingDTO computeBestTournament(TournamentConfigurationDTO dto) {
    var powers = TournamentPowerList.of(dto.powers(), dto.hasDifficulty());
    var tournamentConfiguration = TournamentConfiguration.of(powers, dto.playersParticipationMap());
    // TODO Ici pour changer de type d'algorithme pour générer le premier tournoi, a voir si déplacer dans dto ou supprimer ShuffledOrderedDistributionGenerator
    var randomTournamentGenerator = new RandomSwapGenerator();
    var geneticTournamentOptimizer = new GeneticTournamentOptimizer();
    var bestTournament = geneticTournamentOptimizer.optimize(randomTournamentGenerator.generate(tournamentConfiguration));

    return new TournamentPairingDTO(bestTournament.toPairingResult());
  }
}
