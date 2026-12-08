package com.mycompany.rnj_startmenu;

import java.awt.Frame;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RNJStartMenuTest {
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
    void applicationEntryPointShowsTheNamedStartMenu() throws Exception {
        SwingTestSupport.onEdt(() -> {
            RNJ_StartMenu.main(new String[0]);

            boolean menuVisible = false;
            for (Frame frame : Frame.getFrames()) {
                if (frame instanceof StartPanel && frame.isVisible()
                        && "Run N' Jump!".equals(frame.getTitle())) {
                    menuVisible = true;
                }
            }
            assertTrue(menuVisible);
            return null;
        });
    }
}
