package com.mycompany.rnj_startmenu;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RetroPixelArtTest {
    @Test
    void playerSpriteIsACompactEightByTwelvePixelFigure() {
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = image.createGraphics();
        try {
            RetroPixelArt.drawPlayer(graphics, 20, 20, 4, Color.CYAN);
        } finally {
            graphics.dispose();
        }

        int minX = image.getWidth();
        int minY = image.getHeight();
        int maxX = -1;
        int maxY = -1;
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if ((image.getRGB(x, y) >>> 24) != 0) {
                    minX = Math.min(minX, x);
                    minY = Math.min(minY, y);
                    maxX = Math.max(maxX, x);
                    maxY = Math.max(maxY, y);
                }
            }
        }

        assertEquals(20, minX);
        assertEquals(20, minY);
        assertEquals(51, maxX);
        assertEquals(67, maxY);
        assertEquals(0, image.getRGB(10, 10) >>> 24);
    }

    @Test
    void victoryScreenDrawsInsideItsBoundsAndProvidesSeparateButtons() {
        BufferedImage image = new BufferedImage(800, 540, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = image.createGraphics();
        try {
            RetroPixelArt.drawVictoryScreen(graphics, image.getWidth(), image.getHeight(), 8, 4);
        } finally {
            graphics.dispose();
        }

        Rectangle playAgain = RetroPixelArt.victoryMenuButtonBounds(800, 540);
        Rectangle quit = RetroPixelArt.victoryQuitButtonBounds(800, 540);
        assertFalse(playAgain.intersects(quit));
        assertTrue(new Rectangle(0, 0, 800, 540).contains(playAgain));
        assertTrue(new Rectangle(0, 0, 800, 540).contains(quit));
        assertNotEquals(0, image.getRGB(400, 270) >>> 24);
    }
}
