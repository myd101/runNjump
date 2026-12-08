package com.mycompany.rnj_startmenu;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Rectangle;

final class RetroPixelArt {
    private static final Color OUTLINE = new Color(25, 30, 66);
    private static final Color SKY = new Color(77, 91, 158);
    private static final Color HORIZON = new Color(144, 107, 166);
    private static final Color FAR_MOUNTAIN = new Color(71, 76, 136);
    private static final Color NEAR_MOUNTAIN = new Color(48, 65, 113);
    private static final Color PLATFORM = new Color(57, 123, 130);
    private static final Color PLATFORM_HIGHLIGHT = new Color(133, 211, 188);
    private static final Color PLATFORM_SHADOW = new Color(35, 75, 96);
    private static final Color GROUND = new Color(56, 75, 105);
    private static final Color GROUND_HIGHLIGHT = new Color(95, 155, 155);

    private RetroPixelArt() {
    }

    static void drawBackground(Graphics2D g, int width, int height, int groundY, int scale) {
        g.setColor(SKY);
        g.fillRect(0, 0, width, height);
        g.setColor(HORIZON);
        g.fillRect(0, groundY - 20 * scale, width, 20 * scale);

        int sunSize = 12 * scale;
        int sunX = width - 46 * scale;
        int sunY = groundY - 60 * scale;
        g.setColor(new Color(246, 190, 124));
        g.fillRect(sunX + 2 * scale, sunY, 8 * scale, sunSize);
        g.fillRect(sunX, sunY + 2 * scale, sunSize, 8 * scale);
        g.setColor(HORIZON);
        g.fillRect(sunX, sunY + 7 * scale, sunSize, scale);
        g.fillRect(sunX, sunY + 10 * scale, sunSize, scale);

        drawCloud(g, 14 * scale, 12 * scale, scale);
        drawCloud(g, width - 58 * scale, 19 * scale, scale);

        drawMountain(g, width / 4, groundY - 22 * scale, groundY, 24 * scale, FAR_MOUNTAIN, scale);
        drawMountain(g, width * 3 / 4, groundY - 27 * scale, groundY, 30 * scale, FAR_MOUNTAIN, scale);
        drawMountain(g, width / 2, groundY - 16 * scale, groundY, 26 * scale, NEAR_MOUNTAIN, scale);
    }

    static void drawGround(Graphics2D g, int width, int height, int groundY, int scale) {
        int tileSize = 8 * scale;
        for (int x = 0; x < width; x += tileSize) {
            for (int y = groundY; y < height; y += tileSize) {
                g.setColor(OUTLINE);
                g.fillRect(x, y, tileSize, tileSize);
                g.setColor(GROUND);
                g.fillRect(x + 1, y + 1, tileSize - 2, tileSize - 2);
                g.setColor(GROUND_HIGHLIGHT);
                g.fillRect(x + scale, y + scale, tileSize - 2 * scale, scale);
                g.setColor(OUTLINE);
                g.fillRect(x + tileSize - 2 * scale, y + scale, scale, tileSize - 2 * scale);

                if ((x / tileSize + y / tileSize) % 2 == 0) {
                    g.setColor(PLATFORM_HIGHLIGHT);
                    g.fillRect(x + tileSize / 2 - scale, y + tileSize / 2, 2 * scale, scale);
                }
            }
        }
    }

    static void drawPlatform(Graphics2D g, Rectangle platform, int scale) {
        int tileSize = 8 * scale;
        for (int x = platform.x; x < platform.x + platform.width; x += tileSize) {
            int tileWidth = Math.min(tileSize, platform.x + platform.width - x);
            g.setColor(OUTLINE);
            g.fillRect(x, platform.y, tileWidth, platform.height);
            g.setColor(PLATFORM);
            g.fillRect(x + 1, platform.y + 1, tileWidth - 2, platform.height - 2);
            g.setColor(PLATFORM_HIGHLIGHT);
            g.fillRect(x + scale, platform.y + scale, tileWidth - 2 * scale, scale);
            g.setColor(PLATFORM_SHADOW);
            g.fillRect(x + scale, platform.y + platform.height - 2 * scale,
                tileWidth - 2 * scale, scale);
            g.setColor(OUTLINE);
            g.fillRect(x + tileWidth / 2 - scale, platform.y + 2 * scale,
                2 * scale, scale);
        }
    }

    static void drawPortal(Graphics2D g, Rectangle portal, int scale) {
        g.setColor(OUTLINE);
        g.fillRect(portal.x, portal.y, portal.width, portal.height);
        g.setColor(new Color(70, 193, 190));
        g.fillRect(portal.x + scale, portal.y + scale, portal.width - 2 * scale, portal.height - scale);
        g.setColor(new Color(39, 49, 102));
        g.fillRect(portal.x + 3 * scale, portal.y + 4 * scale,
            portal.width - 6 * scale, portal.height - 5 * scale);
        g.setColor(new Color(231, 153, 183));
        g.fillRect(portal.x + 5 * scale, portal.y + 7 * scale,
            portal.width - 10 * scale, portal.height - 10 * scale);
        g.setColor(new Color(255, 220, 159));
        g.fillRect(portal.x + 7 * scale, portal.y + 9 * scale,
            2 * scale, portal.height - 14 * scale);
        g.setColor(OUTLINE);
        g.fillRect(portal.x + portal.width - 12 * scale, portal.y + 10 * scale,
            2 * scale, 2 * scale);
    }

    static void drawEnemy(Graphics2D g, Rectangle enemy) {
        g.setColor(OUTLINE);
        g.fillRect(enemy.x + 4, enemy.y, enemy.width - 8, enemy.height);
        g.fillRect(enemy.x, enemy.y + 6, enemy.width, enemy.height - 8);
        g.setColor(new Color(194, 83, 142));
        g.fillRect(enemy.x + 4, enemy.y + 4, enemy.width - 8, enemy.height - 8);
        g.setColor(new Color(239, 145, 174));
        g.fillRect(enemy.x + 8, enemy.y + 4, 6, 4);
        g.fillRect(enemy.x + 20, enemy.y + 4, 4, 4);
        g.setColor(OUTLINE);
        g.fillRect(enemy.x + 9, enemy.y + 10, 4, 5);
        g.fillRect(enemy.x + 21, enemy.y + 10, 4, 5);
        g.fillRect(enemy.x + 4, enemy.y + enemy.height - 2, 8, 2);
        g.fillRect(enemy.x + enemy.width - 12, enemy.y + enemy.height - 2, 8, 2);
    }

    static void drawSkyShot(Graphics2D g, Rectangle shot) {
        g.setColor(OUTLINE);
        g.fillRect(shot.x - 2, shot.y - 2, shot.width + 4, shot.height + 4);
        g.setColor(new Color(245, 168, 104));
        g.fillRect(shot.x, shot.y, shot.width, shot.height);
        g.setColor(new Color(255, 225, 160));
        g.fillRect(shot.x + 4, shot.y + 4, 6, 6);
        g.setColor(new Color(216, 103, 125));
        g.fillRect(shot.x + 3, shot.y + shot.height - 3, shot.width - 6, 2);
    }

    static void drawPlayer(Graphics2D g, int x, int y, int scale, Color playerColor) {
        String[] sprite = {
            "  ####  ",
            " ###### ",
            "##HHHH##",
            "##SKKS##",
            "##SSSS##",
            " ###### ",
            " #CCCC# ",
            "#CCCCCC#",
            "##CC##CC",
            "##CC##CC",
            "##BB##BB",
            "##BB##BB"
        };
        Color shade = new Color(
            (playerColor.getRed() * 3) / 4,
            (playerColor.getGreen() * 3) / 4,
            (playerColor.getBlue() * 3) / 4);
        Color highlight = new Color(
            Math.min(255, playerColor.getRed() + 55),
            Math.min(255, playerColor.getGreen() + 55),
            Math.min(255, playerColor.getBlue() + 55));

        for (int row = 0; row < sprite.length; row++) {
            for (int column = 0; column < sprite[row].length(); column++) {
                char pixel = sprite[row].charAt(column);
                if (pixel == ' ') {
                    continue;
                }

                g.setColor(pixel == '#' || pixel == 'K' || pixel == 'B'
                    ? OUTLINE
                    : pixel == 'H' ? shade
                    : pixel == 'S' ? new Color(255, 211, 159)
                    : playerColor);
                if (pixel == 'C' && row == 7 && column == 2) {
                    g.setColor(highlight);
                }
                g.fillRect(x + column * scale, y + row * scale, scale, scale);
            }
        }
    }

    static Rectangle victoryMenuButtonBounds(int width, int height) {
        int cardHeight = Math.min(360, height - 40);
        int cardY = (height - cardHeight) / 2;
        int buttonWidth = Math.min(190, (width - 72) / 2);
        int gap = 20;
        int totalWidth = buttonWidth * 2 + gap;
        return new Rectangle((width - totalWidth) / 2, cardY + cardHeight - 72, buttonWidth, 44);
    }

    static Rectangle victoryQuitButtonBounds(int width, int height) {
        Rectangle menuButton = victoryMenuButtonBounds(width, height);
        return new Rectangle(menuButton.x + menuButton.width + 20,
            menuButton.y, menuButton.width, menuButton.height);
    }

    static void drawVictoryScreen(Graphics2D g, int width, int height, int frame, int scale) {
        g.setColor(new Color(21, 28, 67));
        g.fillRect(0, 0, width, height);

        for (int i = 0; i < 32; i++) {
            int starX = (i * 97 + 31) % width;
            int starY = (i * 53 + 17) % Math.max(1, height / 2);
            int starSize = ((i + frame / 3) % 4 == 0) ? 3 * scale : scale;
            g.setColor((i + frame / 5) % 3 == 0
                ? new Color(255, 222, 154) : new Color(191, 208, 239));
            g.fillRect(starX, starY, starSize, starSize);
        }

        Color[] confettiColors = {
            new Color(255, 205, 112),
            new Color(111, 226, 205),
            new Color(240, 129, 165),
            new Color(186, 157, 255)
        };
        for (int i = 0; i < 24; i++) {
            int confettiX = (i * 139 + frame * (i % 3 + 1)) % width;
            int confettiY = (i * 71 + frame * 3) % Math.max(1, height);
            g.setColor(confettiColors[i % confettiColors.length]);
            g.fillRect(confettiX, confettiY, 2 * scale, scale);
        }

        int cardWidth = Math.min(560, width - 40);
        int cardHeight = Math.min(360, height - 40);
        int cardX = (width - cardWidth) / 2;
        int cardY = (height - cardHeight) / 2;
        g.setColor(new Color(7, 11, 35));
        g.fillRect(cardX + 8, cardY + 8, cardWidth, cardHeight);
        g.setColor(new Color(80, 90, 155));
        g.fillRect(cardX, cardY, cardWidth, cardHeight);
        g.setColor(new Color(239, 211, 144));
        g.fillRect(cardX + 6, cardY + 6, cardWidth - 12, cardHeight - 12);
        g.setColor(new Color(29, 38, 87));
        g.fillRect(cardX + 10, cardY + 10, cardWidth - 20, cardHeight - 20);

        g.setColor(new Color(255, 207, 116));
        g.setFont(new Font(Font.MONOSPACED, Font.BOLD, 40));
        String title = "LEVEL 3 CLEAR!";
        FontMetrics metrics = g.getFontMetrics();
        g.drawString(title, (width - metrics.stringWidth(title)) / 2, cardY + 104);

        g.setColor(new Color(119, 231, 210));
        g.setFont(new Font(Font.MONOSPACED, Font.BOLD, 17));
        String subtitle = "YOU BEAT ALL THREE LEVELS";
        metrics = g.getFontMetrics();
        g.drawString(subtitle, (width - metrics.stringWidth(subtitle)) / 2, cardY + 148);

        drawPixelButton(g, victoryMenuButtonBounds(width, height), "PLAY AGAIN",
            new Color(48, 147, 132), new Color(147, 245, 208));
        drawPixelButton(g, victoryQuitButtonBounds(width, height), "QUIT",
            new Color(139, 62, 105), new Color(247, 158, 177));
    }

    private static void drawPixelButton(Graphics2D g, Rectangle bounds, String label,
            Color fill, Color highlight) {
        g.setColor(OUTLINE);
        g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
        g.setColor(fill);
        g.fillRect(bounds.x + 3, bounds.y + 3, bounds.width - 6, bounds.height - 6);
        g.setColor(highlight);
        g.fillRect(bounds.x + 5, bounds.y + 5, bounds.width - 10, 4);
        g.setColor(Color.WHITE);
        g.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        FontMetrics metrics = g.getFontMetrics();
        int textX = bounds.x + (bounds.width - metrics.stringWidth(label)) / 2;
        int textY = bounds.y + (bounds.height + metrics.getAscent() - metrics.getDescent()) / 2;
        g.drawString(label, textX, textY);
    }

    private static void drawCloud(Graphics2D g, int x, int y, int scale) {
        g.setColor(new Color(66, 75, 139));
        g.fillRect(x + scale, y + 2 * scale, 12 * scale, 3 * scale);
        g.setColor(new Color(214, 218, 234));
        g.fillRect(x + 3 * scale, y, 6 * scale, 2 * scale);
        g.fillRect(x + scale, y + scale, 12 * scale, 2 * scale);
        g.fillRect(x + 3 * scale, y + 3 * scale, 8 * scale, scale);
    }

    private static void drawMountain(Graphics2D g, int peakX, int peakY, int baseY,
            int halfWidth, Color color, int scale) {
        Polygon mountain = new Polygon(
            new int[] {peakX - halfWidth, peakX - halfWidth / 2, peakX,
                peakX + halfWidth / 2, peakX + halfWidth},
            new int[] {baseY, peakY + 4 * scale, peakY, peakY + 3 * scale, baseY},
            5);
        g.setColor(color);
        g.fillPolygon(mountain);
        g.setColor(new Color(157, 190, 203));
        g.fillRect(peakX - 2 * scale, peakY + 3 * scale, 4 * scale, scale);
        g.fillRect(peakX - 5 * scale, peakY + 4 * scale, 3 * scale, scale);
        g.fillRect(peakX + 2 * scale, peakY + 3 * scale, 3 * scale, scale);
    }
}
