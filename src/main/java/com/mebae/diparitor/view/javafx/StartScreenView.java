package com.mebae.diparitor.view.javafx;

import com.mebae.diparitor.viewmodel.TournamentViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.Map;

public final class StartScreenView {
  @FXML
  public Label tournamentPairingLabel;
  @FXML
  private Button submitTournamentConfigurationButton;

  private TournamentViewModel tournamentViewModel;

  public void initialize() {
    tournamentViewModel = new TournamentViewModel();
    tournamentPairingLabel.textProperty().bind(tournamentViewModel.tournamentPairingStringProperty());
  }

  @FXML
  private void sendData() {
    // TODO Vrai données du formulaire
    var hasDifficulty = true;
    var powers = // TODO vérifier que hasPowerDifficulty et power.hasDifficulty() de chaque power sont cohérents + test unitaire
      Map.of("Austria-Hungary", 2.78, "France", 6.14, "Germany", 5.56, "Great Britain", 4.19, "Italy", 5.60, "Russia", 5.18, "Turkey", 4.56);
    var playersParticipationMap = Map.ofEntries( // TODO renommer playersParticipationMap PARTOUT
      Map.entry("Alice", 4),
      Map.entry("Bob", 3),
      Map.entry("Charlie", 5),
      Map.entry("Diana", 4),
      Map.entry("Eve", 4),
      Map.entry("Frank", 5),
      Map.entry("Grace", 6),
      Map.entry("Hilda", 2),
      Map.entry("Irma", 3),
      Map.entry("Jodie", 4),
      Map.entry("Killian", 4),
      Map.entry("Laura", 3),
      Map.entry("Martin", 5),
      Map.entry("Nadia", 2),
      Map.entry("Olivia", 5),
      Map.entry("Paul", 3),
      Map.entry("Quill", 1),
      Map.entry("Romy", 3),
      Map.entry("Sacha", 4),
      Map.entry("Tristan", 3),
      Map.entry("Ulysse", 4)
    );
    tournamentViewModel.computeBestTournament(hasDifficulty, powers, playersParticipationMap);
  }
}
