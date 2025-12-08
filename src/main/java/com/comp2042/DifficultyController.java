package com.comp2042;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class DifficultyController {

    private Scene returnScene;

    @FXML
    private void startEasy() {
        launchGame(GameDifficulty.EASY);
    }

    @FXML
    private void startMedium() {
        launchGame(GameDifficulty.MEDIUM);
    }

    @FXML
    private void startHard() {
        launchGame(GameDifficulty.HARD);
    }

    @FXML
    private void backToModeSelect() {
        if (returnScene != null) {
            Stage stage = (Stage) returnScene.getWindow();
            stage.setScene(returnScene);
            stage.show();
        }
    }

    private void launchGame(GameDifficulty difficulty) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/gameLayout.fxml"));
            Parent root = loader.load();

            // Get the controller and inject the difficulty
            GuiController guiController = loader.getController();

            // Connect the Game Logic to the UI with the selected difficulty
            new GameController(guiController, difficulty);

            Stage stage = (Stage) returnScene.getWindow();
            Scene scene = new Scene(root, 800, 600);

            // Ensure CSS is applied
            scene.getStylesheets().add(getClass().getResource("/window_style.css").toExternalForm());

            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setReturnScene(Scene scene) {
        this.returnScene = scene;
    }
}