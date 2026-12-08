package com.mycompany.rnj_startmenu;

import java.awt.Frame;
import javax.swing.JButton;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StartPanelTest {
    @BeforeEach
    void requireDesktop() {
        SwingTestSupport.requireDesktop();
    }

    @AfterEach
    void closeWindows() throws Exception {
        SwingTestSupport.onEdt(() -> {
            SwingTestSupport.closeAllFrames();
            return null;
        });
    }

    @Test
    void startButtonOpensLevelOne() throws Exception {
        SwingTestSupport.onEdt(() -> {
            StartPanel menu = new StartPanel();
            ((JButton) SwingTestSupport.getField(menu, "jButton1")).doClick();

            boolean levelOneOpened = false;
            for (Frame frame : Frame.getFrames()) {
                if (frame instanceof Level1 && frame.isVisible()) {
                    levelOneOpened = true;
                }
            }
            assertTrue(levelOneOpened);
            return null;
        });
    }

    @Test
    void settingsButtonOpensColorSettingsWithoutClosingMenu() throws Exception {
        SwingTestSupport.onEdt(() -> {
            StartPanel menu = new StartPanel();
            ((JButton) SwingTestSupport.getField(menu, "jButton3")).doClick();

            boolean settingsOpened = false;
            for (Frame frame : Frame.getFrames()) {
                if (frame instanceof NewJFrame && frame.isVisible()) {
                    settingsOpened = true;
                }
            }
            assertTrue(settingsOpened);
            assertTrue(menu.isDisplayable());
            return null;
        });
    }
}
