package com.comp2042;

public class SoundManager {
    // Default volumes (50% music, 80% sfx)
    private static double masterVolume = 0.5;
    private static double sfxVolume = 0.8;

    public static double getMasterVolume() {
        return masterVolume;
    }

    public static void setMasterVolume(double volume) {
        // Clamp value between 0.0 and 1.0
        masterVolume = Math.max(0, Math.min(1, volume));
    }

    public static double getSfxVolume() {
        return sfxVolume;
    }

    public static void setSfxVolume(double volume) {
        sfxVolume = Math.max(0, Math.min(1, volume));
    }

    // Placeholders for future audio implementation
    public static void playBackgroundMusic() {}
    public static void stopBackgroundMusic() {}
}