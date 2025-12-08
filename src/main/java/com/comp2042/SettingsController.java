package com.comp2042;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.stage.Stage;

public class SettingsController {

    @FXML private Slider musicSlider;
    @FXML private Slider sfxSlider;
    @FXML private Button saveButton;

    private Scene returnScene;

    @FXML
    public void initialize() {
        // Load current values from SoundManager
        musicSlider.setValue(SoundManager.getMasterVolume());
        sfxSlider.setValue(SoundManager.getSfxVolume());

        // Add listeners to update volume in real-time as the user drags the slider
        musicSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                SoundManager.setMasterVolume(newVal.doubleValue()));

        sfxSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                SoundManager.setSfxVolume(newVal.doubleValue()));
    }

    @FXML
    private void saveSettings() {
        // Explicitly set the volume one last time to be sure
        SoundManager.setMasterVolume(musicSlider.getValue());
        SoundManager.setSfxVolume(sfxSlider.getValue());

        // Return to the previous menu
        navigateBack();
    }

    private void navigateBack() {
        Stage stage = (Stage) saveButton.getScene().getWindow();
        if (returnScene != null) {
            stage.setScene(returnScene);
            stage.show();
        }
    }

    // Allows the previous controller to pass its scene so we can go back to it
    public void setReturnScene(Scene scene) {
        this.returnScene = scene;
    }
}