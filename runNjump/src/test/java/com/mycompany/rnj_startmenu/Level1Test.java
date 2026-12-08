package com.mycompany.rnj_startmenu;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.lang.reflect.Array;
import java.util.HashSet;
import java.util.Set;
import javax.swing.JPanel;
import javax.swing.Timer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Level1Test {
    private Level1 level;

    @BeforeEach
    void setUp() throws Exception {
        SwingTestSupport.requireDesktop();
        level = SwingTestSupport.onEdt(Level1::new);
        SwingTestSupport.onEdt(() -> {
            ((Timer) SwingTestSupport.getField(level, "gameTimer")).stop();
            ((JPanel) SwingTestSupport.getField(level, "gamePanel")).setSize(800, 560);
            return null;
        });
    }

    @AfterEach
    void tearDown() throws Exception {
        if (level != null) {
            SwingTestSupport.onEdt(() -> {
                SwingTestSupport.closeAllFrames();
                return null;
            });
        }
    }

    @Test
    void movementRespondsToLeftAndRightAndStaysInsideScreen() throws Exception {
        SwingTestSupport.onEdt(() -> {
            int floorY = (int) SwingTestSupport.getField(level, "GROUND_Y");
            int playerHeight = (int) SwingTestSupport.getField(level, "playerHeight");
            SwingTestSupport.setField(level, "playerY", floorY - playerHeight);
            SwingTestSupport.setField(level, "leftPressed", true);
            SwingTestSupport.invoke(level, "updateGame");
            assertEquals(95, SwingTestSupport.getField(level, "playerX"));

            SwingTestSupport.setField(level, "leftPressed", false);
            SwingTestSupport.setField(level, "rightPressed", true);
            SwingTestSupport.invoke(level, "updateGame");
            assertEquals(100, SwingTestSupport.getField(level, "playerX"));

            JPanel panel = (JPanel) SwingTestSupport.getField(level, "gamePanel");
            SwingTestSupport.setField(level, "playerX", panel.getWidth() + 100);
            SwingTestSupport.invoke(level, "updateGame");
            assertEquals(panel.getWidth() - (int) SwingTestSupport.getField(level, "playerWidth"),
                SwingTestSupport.getField(level, "playerX"));
            return null;
        });
    }

    @Test
    void spacebarStartsJumpOnlyWhenPlayerIsGrounded() throws Exception {
        SwingTestSupport.onEdt(() -> {
            JPanel panel = (JPanel) SwingTestSupport.getField(level, "gamePanel");
            KeyEvent space = new KeyEvent(panel, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_SPACE, ' ');

            SwingTestSupport.setField(level, "isGrounded", true);
            for (KeyListener listener : panel.getKeyListeners()) {
                listener.keyPressed(space);
            }
            assertEquals(-15, SwingTestSupport.getField(level, "yVelocity"));
            assertFalse((boolean) SwingTestSupport.getField(level, "isGrounded"));

            SwingTestSupport.setField(level, "yVelocity", 0);
            for (KeyListener listener : panel.getKeyListeners()) {
                listener.keyPressed(space);
            }
            assertEquals(0, SwingTestSupport.getField(level, "yVelocity"));
            return null;
        });
    }

    @Test
    void floorAndPlatformCollisionsLandThePlayer() throws Exception {
        SwingTestSupport.onEdt(() -> {
            int floorY = (int) SwingTestSupport.getField(level, "GROUND_Y");
            int playerHeight = (int) SwingTestSupport.getField(level, "playerHeight");
            SwingTestSupport.setField(level, "playerY", floorY - playerHeight - 5);
            SwingTestSupport.setField(level, "yVelocity", 10);
            SwingTestSupport.invoke(level, "updateGame");
            assertEquals(floorY - playerHeight, SwingTestSupport.getField(level, "playerY"));
            assertEquals(0, SwingTestSupport.getField(level, "yVelocity"));
            assertTrue((boolean) SwingTestSupport.getField(level, "isGrounded"));

            Object platform = Array.get(SwingTestSupport.getField(level, "platforms"), 0);
            java.awt.Rectangle platformBounds = (java.awt.Rectangle) SwingTestSupport.getField(platform, "rect");
            SwingTestSupport.setField(platform, "vx", 0);
            SwingTestSupport.setField(platform, "vy", 0);
            SwingTestSupport.setField(level, "playerX", platformBounds.x + 10);
            SwingTestSupport.setField(level, "playerY", platformBounds.y - playerHeight - 1);
            SwingTestSupport.setField(level, "yVelocity", 0);
            SwingTestSupport.invoke(level, "updateGame");
            assertEquals(platformBounds.y - playerHeight, SwingTestSupport.getField(level, "playerY"));
            assertTrue((boolean) SwingTestSupport.getField(level, "isGrounded"));
            return null;
        });
    }

    @Test
    void enemyWaveUsesThreeDifferentPlatformsAndValidPlatformPositions() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.invoke(level, "spawnEnemyWave");
            Object platforms = SwingTestSupport.getField(level, "platforms");
            Set<Integer> occupiedPlatforms = new HashSet<>();
            int enemyCount = 0;

            for (int i = 0; i < Array.getLength(platforms); i++) {
                Object platform = Array.get(platforms, i);
                if ((boolean) SwingTestSupport.getField(platform, "hasEnemy")) {
                    enemyCount++;
                    occupiedPlatforms.add(i);
                    java.awt.Rectangle bounds = (java.awt.Rectangle) SwingTestSupport.getField(platform, "rect");
                    java.awt.Rectangle enemy = (java.awt.Rectangle) SwingTestSupport.getField(platform, "enemyRect");
                    int offset = (int) SwingTestSupport.getField(platform, "enemyOffsetX");
                    assertTrue(offset >= 0);
                    assertTrue(offset <= bounds.width - enemy.width);
                    assertEquals(bounds.x + offset, enemy.x);
                    assertEquals(bounds.y - enemy.height, enemy.y);
                }
            }

            assertEquals(3, enemyCount);
            assertEquals(3, occupiedPlatforms.size());
            return null;
        });
    }

    @Test
    void enemyWaveDisappearsAfterItsConfiguredLifetime() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.invoke(level, "spawnEnemyWave");
            int duration = (int) SwingTestSupport.getField(level, "enemyVisibleDuration");
            SwingTestSupport.setField(level, "enemiesVisible", true);
            SwingTestSupport.setField(level, "enemyVisibleTimer", duration - 1);
            SwingTestSupport.invoke(level, "updateEnemySpawning");

            Object platforms = SwingTestSupport.getField(level, "platforms");
            for (int i = 0; i < Array.getLength(platforms); i++) {
                assertFalse((boolean) SwingTestSupport.getField(Array.get(platforms, i), "hasEnemy"));
            }
            assertFalse((boolean) SwingTestSupport.getField(level, "enemiesVisible"));
            assertEquals(0, SwingTestSupport.getField(level, "enemyVisibleTimer"));
            return null;
        });
    }

    @Test
    void reachingLevelOneDoorOpensLevelTwo() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.setField(level, "playerX", 700);
            SwingTestSupport.setField(level, "playerY", 80);
            SwingTestSupport.invoke(level, "updateGame");
            return null;
        });

        SwingTestSupport.onEdt(() -> {
            boolean levelTwoOpened = false;
            for (java.awt.Frame frame : java.awt.Frame.getFrames()) {
                if (frame instanceof Level2 && frame.isVisible()) {
                    levelTwoOpened = true;
                }
            }
            assertTrue(levelTwoOpened);
            return null;
        });
    }
}
