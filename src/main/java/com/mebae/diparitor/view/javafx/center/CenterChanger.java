package com.mebae.diparitor.view.javafx.center;

import java.io.IOException;

@FunctionalInterface
public interface CenterChanger {
  void changeCenter(String fxml) throws IOException;
}