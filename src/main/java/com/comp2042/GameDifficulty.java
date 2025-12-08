package com.comp2042;

public enum GameDifficulty {
    EASY(800),      // Slow: 800ms per drop
    MEDIUM(400),    // Normal: 400ms per drop
    HARD(150);      // Fast: 150ms per drop

    private final int dropDelayMillis;

    GameDifficulty(int dropDelayMillis) {
        this.dropDelayMillis = dropDelayMillis;
    }

    public int getDropDelayMillis() {
        return dropDelayMillis;
    }
}