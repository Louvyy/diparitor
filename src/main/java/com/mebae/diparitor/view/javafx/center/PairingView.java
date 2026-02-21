package com.mebae.diparitor.view.javafx.center;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class PairingView implements CenterBorder {
  @FXML
  public Label tournamentPairingLabel;

  private CenterChanger centerChanger;

  @Override
  public void setCenterChanger(CenterChanger changer) {
    this.centerChanger = changer;
  }
}
