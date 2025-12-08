package com.comp2042;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PauseMenuController {

    @FXML private StackPane rootPane;
    private GuiController gameController;

    public void setGuiController(GuiController controller) {
        this.gameController = controller;
    }

    @FXML
    private void resumeGame() {
        if (gameController != null) {
            gameController.resumeGame();
        }
    }

    @FXML
    private void quitToMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainMenu.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) rootPane.getScene().getWindow();

            // Re-apply styles
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(getClass().getResource("/window_style.css").toExternalForm());

            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}