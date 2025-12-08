package com.comp2042;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.net.URL;

public class SoundManager {

    // File paths (Must match what is in your resources folder)
    private static final String THEME_PATH = "/theme.mp3";
    private static final String CLEAR_PATH = "/clear.mp3";
    private static final String FAIL_PATH  = "/fail.mp3";

    private static MediaPlayer backgroundPlayer;
    private static double masterVolume = 0.5;
    private static double sfxVolume = 0.8;

    /**
     * Play background music on loop.
     */
    public static void playTheme() {
        try {
            if (backgroundPlayer == null) {
                URL resource = SoundManager.class.getResource(THEME_PATH);
                if (resource == null) {
                    System.out.println("Warning: " + THEME_PATH + " not found!");
                    return;
                }

                Media media = new Media(resource.toString());
                backgroundPlayer = new MediaPlayer(media);
                backgroundPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            }

            backgroundPlayer.setVolume(masterVolume);
            backgroundPlayer.play();
        } catch (Exception e) {
            System.err.println("Failed to play music: " + e.getMessage());
        }
    }

    public static void stopTheme() {
        if (backgroundPlayer != null) {
            backgroundPlayer.stop();
        }
    }

    public static void playClearSound() {
        playSoundEffect(CLEAR_PATH);
    }

    public static void playGameOverSound() {
        playSoundEffect(FAIL_PATH);
    }

    private static void playSoundEffect(String resourcePath) {
        try {
            URL resource = SoundManager.class.getResource(resourcePath);
            if (resource != null) {
                Media media = new Media(resource.toString());
                MediaPlayer player = new MediaPlayer(media);
                player.setVolume(sfxVolume);
                player.play();
                player.setOnEndOfMedia(player::dispose);
            }
        } catch (Exception e) {
            // Ignore errors to keep game smooth
        }
    }

    // --- Getters/Setters for Settings Menu ---
    public static double getMasterVolume() { return masterVolume; }

    public static void setMasterVolume(double volume) {
        masterVolume = volume;
        if (backgroundPlayer != null) backgroundPlayer.setVolume(masterVolume);
    }

    public static double getSfxVolume() { return sfxVolume; }
    public static void setSfxVolume(double volume) { sfxVolume = volume; }
}