package com.comp2042.utils;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for BrickColorManager utility class
 */
class BrickColorManagerTest {

    @Test
    @DisplayName("Test color 0 returns transparent")
    void testColor0ReturnsTransparent() {
        Paint color = BrickColorManager.getColor(0);
        assertEquals(Color.TRANSPARENT, color);
    }

    @Test
    @DisplayName("Test all brick colors return non-null")
    void testAllBrickColorsNonNull() {
        for (int i = 1; i <= 7; i++) {
            Paint color = BrickColorManager.getColor(i);
            assertNotNull(color, "Color " + i + " should not be null");
            assertTrue(color instanceof Color, "Color " + i + " should be a Color instance");
        }
    }

    @Test
    @DisplayName("Test I-brick color (cyan)")
    void testIBrickColor() {
        Paint color = BrickColorManager.getColor(1);
        Color expectedCyan = Color.rgb(0, 204, 204);
        assertEquals(expectedCyan, color);
    }

    @Test
    @DisplayName("Test T-brick color (purple)")
    void testTBrickColor() {
        Paint color = BrickColorManager.getColor(2);
        Color expectedPurple = Color.rgb(153, 51, 255);
        assertEquals(expectedPurple, color);
    }

    @Test
    @DisplayName("Test S-brick color (green)")
    void testSBrickColor() {
        Paint color = BrickColorManager.getColor(3);
        Color expectedGreen = Color.rgb(0, 153, 0);
        assertEquals(expectedGreen, color);
    }

    @Test
    @DisplayName("Test O-brick color (yellow)")
    void testOBrickColor() {
        Paint color = BrickColorManager.getColor(4);
        Color expectedYellow = Color.rgb(255, 204, 0);
        assertEquals(expectedYellow, color);
    }

    @Test
    @DisplayName("Test Z-brick color (pink)")
    void testZBrickColor() {
        Paint color = BrickColorManager.getColor(5);
        Color expectedPink = Color.rgb(255, 51, 102);
        assertEquals(expectedPink, color);
    }

    @Test
    @DisplayName("Test L-brick color (orange)")
    void testLBrickColor() {
        Paint color = BrickColorManager.getColor(6);
        Color expectedOrange = Color.rgb(255, 153, 51);
        assertEquals(expectedOrange, color);
    }

    @Test
    @DisplayName("Test J-brick color (blue)")
    void testJBrickColor() {
        Paint color = BrickColorManager.getColor(7);
        Color expectedBlue = Color.rgb(51, 102, 255);
        assertEquals(expectedBlue, color);
    }

    @Test
    @DisplayName("Test shadow colors are darker than base colors")
    void testShadowColorsDarker() {
        for (int i = 1; i <= 7; i++) {
            Color baseColor = (Color) BrickColorManager.getColor(i);
            Paint shadowPaint = BrickColorManager.getShadowColor(i);
            Color shadowColor = (Color) shadowPaint;

            assertNotNull(shadowColor);
            assertTrue(shadowColor.getBrightness() < baseColor.getBrightness(),
                "Shadow color " + i + " should be darker than base color");
        }
    }

    @Test
    @DisplayName("Test shadow color for transparent is transparent")
    void testShadowColorForTransparent() {
        Paint shadowPaint = BrickColorManager.getShadowColor(0);
        assertEquals(Color.TRANSPARENT, shadowPaint);
    }

    @Test
    @DisplayName("Test invalid color code returns white")
    void testInvalidColorCodeReturnsWhite() {
        Paint color = BrickColorManager.getColor(99);
        assertEquals(Color.WHITE, color);
    }

    @Test
    @DisplayName("Test negative color code returns white")
    void testNegativeColorCodeReturnsWhite() {
        Paint color = BrickColorManager.getColor(-1);
        assertEquals(Color.WHITE, color);
    }

    @Test
    @DisplayName("Test all brick colors are distinct")
    void testAllBrickColorsDistinct() {
        Color[] colors = new Color[7];
        for (int i = 1; i <= 7; i++) {
            colors[i - 1] = (Color) BrickColorManager.getColor(i);
        }

        // Check each color is unique
        for (int i = 0; i < colors.length; i++) {
            for (int j = i + 1; j < colors.length; j++) {
                assertNotEquals(colors[i], colors[j],
                    "Colors " + (i + 1) + " and " + (j + 1) + " should be different");
            }
        }
    }

    @Test
    @DisplayName("Test colors are vibrant (have high saturation)")
    void testColorsAreVibrant() {
        for (int i = 1; i <= 7; i++) {
            Color color = (Color) BrickColorManager.getColor(i);
            // Vibrant colors should have decent saturation
            assertTrue(color.getSaturation() > 0.3 || color.getBrightness() > 0.5,
                "Color " + i + " should be vibrant");
        }
    }

    @Test
    @DisplayName("Test shadow colors maintain color hue")
    void testShadowColorsMaintainHue() {
        for (int i = 1; i <= 7; i++) {
            Color baseColor = (Color) BrickColorManager.getColor(i);
            Paint shadowPaint = BrickColorManager.getShadowColor(i);
            Color shadowColor = (Color) shadowPaint;

            // Shadow should maintain similar hue to base color
            // Allow for some variation due to darkening
            if (baseColor.getSaturation() > 0.1 && shadowColor.getSaturation() > 0.1) {
                double hueDifference = Math.abs(baseColor.getHue() - shadowColor.getHue());
                assertTrue(hueDifference < 30 || hueDifference > 330,
                    "Shadow color " + i + " should maintain similar hue to base color");
            }
        }
    }

    @Test
    @DisplayName("Test color values are in valid RGB range")
    void testColorValuesInValidRange() {
        for (int i = 1; i <= 7; i++) {
            Color color = (Color) BrickColorManager.getColor(i);

            assertTrue(color.getRed() >= 0 && color.getRed() <= 1,
                "Red component should be in range [0,1]");
            assertTrue(color.getGreen() >= 0 && color.getGreen() <= 1,
                "Green component should be in range [0,1]");
            assertTrue(color.getBlue() >= 0 && color.getBlue() <= 1,
                "Blue component should be in range [0,1]");
        }
    }
}
