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

    // Handles the "New Game" button click
    @FXML
    private void onPlayClicked() {
        // Go to the mode selection screen (Basic vs Versus)
        navigateTo("/modeMenu.fxml");
    }

    // Handles the "Leaderboard" button click
    @FXML
    private void onScoresClicked() {
        navigateTo("/highScores.fxml");
    }

    // Handles the "Settings" button click
    @FXML
    private void onSettingsClicked() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/settings.fxml"));
            Parent root = loader.load();

            // We need to pass the current scene to Settings so we can come back later
            SettingsController settingsController = loader.getController();
            settingsController.setReturnScene(mainContainer.getScene());

            // Switch the scene
            Stage stage = (Stage) mainContainer.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.show();
        } catch (IOException e) {
            System.err.println("Could not load settings: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Exits the application
    @FXML
    private void onExitClicked() {
        Platform.exit();
        System.exit(0);
    }

    // Helper method to switch scenes easily
    private void navigateTo(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            Stage stage = (Stage) mainContainer.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}