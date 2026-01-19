package com.mebae.diparitor;

import io.github.cdimascio.dotenv.Dotenv;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class MainJavafx extends Application {
  private static final Dotenv DOTENV = Dotenv.load();

  @Override
  public void start(Stage primaryStage) throws IOException {
    var loader = new FXMLLoader(getClass().getResource("/fxml/StartScreenView.fxml"));
    var width = Double.parseDouble(Objects.requireNonNull(DOTENV.get("SCREEN_WIDTH")));
    var height = Double.parseDouble(Objects.requireNonNull(DOTENV.get("SCREEN_HEIGHT")));
    Scene scene = new Scene(loader.load(), width, height);
    primaryStage.setScene(scene);
//    primaryStage.setMaximized(true);
    primaryStage.setTitle("Diparitor");
    primaryStage.show();
  }

  static void main(String[] args) {
    launch(args);
  }
}
