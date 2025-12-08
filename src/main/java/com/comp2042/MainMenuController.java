package com.comp2042;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class MainMenuController {

    @FXML
    private VBox mainContainer;

    @FXML
    private void onPlayClicked() {
        navigateTo("/modeMenu.fxml");
    }

    @FXML
    private void onScoresClicked() {
        navigateTo("/highScores.fxml");
    }

    @FXML
    private void onSettingsClicked() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/settings.fxml"));
            Parent root = loader.load();

            SettingsController settingsController = loader.getController();
            settingsController.setReturnScene(mainContainer.getScene());

            // --- FIX: Explicitly add the CSS to the new scene ---
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(getClass().getResource("/window_style.css").toExternalForm());

            Stage stage = (Stage) mainContainer.getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onExitClicked() {
        Platform.exit();
        System.exit(0);
    }

    private void navigateTo(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            Stage stage = (Stage) mainContainer.getScene().getWindow();

            // --- FIX: Explicitly add the CSS to the new scene here too ---
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(getClass().getResource("/window_style.css").toExternalForm());

            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}