package com.mycompany.rnj_startmenu;

import java.lang.reflect.Array;
import java.util.List;
import javax.swing.Timer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Level3Test {
    private Level3 level;

    @BeforeEach
    void setUp() throws Exception {
        SwingTestSupport.requireDesktop();
        level = SwingTestSupport.onEdt(Level3::new);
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
    void levelCombinesPlatformEnemiesAndSkyAttack() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.invoke(level, "spawnEnemyWave");
            Object platforms = SwingTestSupport.getField(level, "platforms");
            int enemyCount = 0;
            for (int i = 0; i < Array.getLength(platforms); i++) {
                if ((boolean) SwingTestSupport.getField(Array.get(platforms, i), "hasEnemy")) {
                    enemyCount++;
                }
            }
            assertEquals(3, enemyCount);

            SwingTestSupport.setField(level, "playerX", 0);
            SwingTestSupport.setField(level, "playerY", 392);
            SwingTestSupport.invoke(level, "fireSkyBurst");
            List<?> shots = (List<?>) SwingTestSupport.getField(level, "skyShots");
            assertEquals(2, shots.size());
            return null;
        });
    }

    @Test
    void reachingFinalPortalReplacesGameplayWithAnimatedVictoryScreen() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.setField(level, "playerX", 700);
            SwingTestSupport.setField(level, "playerY", 80);
            SwingTestSupport.invoke(level, "updateGame");

            assertTrue((boolean) SwingTestSupport.getField(level, "gameWon"));
            assertFalse(((Timer) SwingTestSupport.getField(level, "gameTimer")).isRunning());
            assertTrue(((Timer) SwingTestSupport.getField(level, "victoryTimer")).isRunning());
            assertTrue(((List<?>) SwingTestSupport.getField(level, "skyShots")).isEmpty());
            return null;
        });
    }
}
