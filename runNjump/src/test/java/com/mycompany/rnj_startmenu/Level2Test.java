package com.mycompany.rnj_startmenu;

import java.lang.reflect.Array;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.Timer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Level2Test {
    private Level2 level;

    @BeforeEach
    void setUp() throws Exception {
        SwingTestSupport.requireDesktop();
        level = SwingTestSupport.onEdt(Level2::new);
        SwingTestSupport.onEdt(() -> {
            ((Timer) SwingTestSupport.getField(level, "gameTimer")).stop();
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
    void levelStartsWithThreeMinuteTimerAndNoPlatformEnemies() throws Exception {
        SwingTestSupport.onEdt(() -> {
            assertEquals(3 * 60 * 60, SwingTestSupport.getField(level, "remainingFrames"));
            Object platforms = SwingTestSupport.getField(level, "platforms");
            for (int i = 0; i < Array.getLength(platforms); i++) {
                Object platform = Array.get(platforms, i);
                assertThrows(NoSuchFieldException.class,
                    () -> platform.getClass().getDeclaredField("hasEnemy"));
            }
            return null;
        });
    }

    @Test
    void hudCountdownChangesOnlyAfterWholeSecondsAndCrossesMinuteBoundary() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.setField(level, "remainingFrames", 3 * 60 * 60);
            JLabel timerLabel = (JLabel) SwingTestSupport.getField(level, "timerLabel");
            SwingTestSupport.invoke(level, "updateGame");
            assertEquals(3 * 60 * 60 - 1, SwingTestSupport.getField(level, "remainingFrames"));
            assertEquals("TIME: 03:00", timerLabel.getText());

            for (int frame = 1; frame < 60; frame++) {
                SwingTestSupport.invoke(level, "updateGame");
            }
            assertEquals(3 * 60 * 60 - 60, SwingTestSupport.getField(level, "remainingFrames"));
            assertEquals("TIME: 02:59", timerLabel.getText());

            SwingTestSupport.setField(level, "remainingFrames", 61);
            SwingTestSupport.invoke(level, "updateGame");
            assertEquals("TIME: 00:01", timerLabel.getText());
            return null;
        });
    }

    @Test
    void skyAttackFiresTwoShotsAtLowPressureAndThreeAtHighPressure() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.setField(level, "playerX", 0);
            SwingTestSupport.setField(level, "playerY", 392);
            SwingTestSupport.setField(level, "xVelocity", 0);
            SwingTestSupport.setField(level, "yVelocity", 0);
            SwingTestSupport.invoke(level, "fireSkyBurst");
            List<?> shots = (List<?>) SwingTestSupport.getField(level, "skyShots");
            assertEquals(2, shots.size());
            shots.clear();

            SwingTestSupport.setField(level, "playerX", 700);
            SwingTestSupport.setField(level, "playerY", 100);
            SwingTestSupport.setField(level, "xVelocity", 5);
            SwingTestSupport.setField(level, "yVelocity", -15);
            SwingTestSupport.invoke(level, "fireSkyBurst");
            assertEquals(3, shots.size());
            return null;
        });
    }

    @Test
    void everySkyShotUsesLevelOneMovementSpeedAndFallsFromTheSky() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.setField(level, "playerX", 400);
            SwingTestSupport.setField(level, "playerY", 250);
            SwingTestSupport.invoke(level, "fireSkyBurst");

            List<?> shots = (List<?>) SwingTestSupport.getField(level, "skyShots");
            assertFalse(shots.isEmpty());
            for (Object shot : shots) {
                double vx = (double) SwingTestSupport.getField(shot, "vx");
                double vy = (double) SwingTestSupport.getField(shot, "vy");
                assertEquals(5.0, Math.hypot(vx, vy), 0.0001);
                assertTrue(vy > 0);
            }
            return null;
        });
    }

    @Test
    void reachingLevelTwoDoorOpensLevelThree() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.setField(level, "playerX", 700);
            SwingTestSupport.setField(level, "playerY", 80);
            SwingTestSupport.invoke(level, "updateGame");
            return null;
        });

        SwingTestSupport.onEdt(() -> {
            boolean levelThreeOpened = false;
            for (java.awt.Frame frame : java.awt.Frame.getFrames()) {
                if (frame instanceof Level3 && frame.isVisible()) {
                    levelThreeOpened = true;
                }
            }
            assertTrue(levelThreeOpened);
            return null;
        });
    }
}
