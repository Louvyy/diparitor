package com.mebae.diparitor.view.javafx;

import com.mebae.diparitor.view.javafx.center.CenterBorder;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MainView {
  @FXML
  public BorderPane borderPane;

  private final Map<String, FXMLLoader> loadedViews = new HashMap<>();

  public void setCenter(String fxml) throws IOException {
    FXMLLoader loader;
    Parent root;

    if (loadedViews.containsKey(fxml)) {
      loader = loadedViews.get(fxml);
      root = loader.getRoot();
    } else {
      loader = new FXMLLoader(getClass().getResource(fxml));
      root = loader.load();
      loadedViews.put(fxml, loader);
    }

    borderPane.setCenter(root);

    var controller = loader.getController();
    if (controller instanceof CenterBorder centerBorder) {
      centerBorder.setCenterChanger(this::setCenter);
    }
  }
}
