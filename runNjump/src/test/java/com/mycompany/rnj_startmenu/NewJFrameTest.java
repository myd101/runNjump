package com.mycompany.rnj_startmenu;

import java.awt.Color;
import javax.swing.JComboBox;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NewJFrameTest {
    private NewJFrame settings;

    @BeforeEach
    void setUp() {
        NewJFrame.playerColor = null;
        NewJFrame.playerColorName = "";
    }

    @AfterEach
    void tearDown() throws Exception {
        SwingTestSupport.onEdt(() -> {
            if (settings != null) {
                settings.dispose();
            }
            NewJFrame.playerColor = null;
            NewJFrame.playerColorName = "";
            return null;
        });
    }

    @Test
    void colorNamesMapToTheirExpectedAwtColors() {
        assertAll(
            () -> assertEquals(Color.BLACK, NewJFrame.mapColorName("Black")),
            () -> assertEquals(Color.WHITE, NewJFrame.mapColorName("White")),
            () -> assertEquals(Color.RED, NewJFrame.mapColorName("Red")),
            () -> assertEquals(Color.GREEN, NewJFrame.mapColorName("Green")),
            () -> assertEquals(Color.YELLOW, NewJFrame.mapColorName("Yellow")),
            () -> assertEquals(Color.BLUE, NewJFrame.mapColorName("Blue")),
            () -> assertEquals(new Color(139, 69, 19), NewJFrame.mapColorName("Brown")),
            () -> assertEquals(Color.ORANGE, NewJFrame.mapColorName("Orange")),
            () -> assertEquals(Color.PINK, NewJFrame.mapColorName("Pink")),
            () -> assertEquals(new Color(128, 0, 128), NewJFrame.mapColorName("Purple")),
            () -> assertEquals(Color.GRAY, NewJFrame.mapColorName("Gray")),
            () -> assertNull(NewJFrame.mapColorName("")),
            () -> assertNull(NewJFrame.mapColorName("not a color"))
        );
    }

    @Test
    void confirmingAColorSavesItForTheNextSettingsWindow() throws Exception {
        SwingTestSupport.requireDesktop();
        SwingTestSupport.onEdt(() -> {
            settings = new NewJFrame();
            JComboBox<?> colorChoices = (JComboBox<?>) SwingTestSupport.getField(settings, "jComboBox1");
            colorChoices.setSelectedItem("Blue");
            ((javax.swing.JButton) SwingTestSupport.getField(settings, "jButton2")).doClick();

            assertEquals(Color.BLUE, NewJFrame.playerColor);
            assertEquals("Blue", NewJFrame.playerColorName);
            assertFalse(settings.isDisplayable());

            settings = new NewJFrame();
            assertEquals("Blue", ((JComboBox<?>) SwingTestSupport.getField(
                settings, "jComboBox1")).getSelectedItem());
            return null;
        });
    }
}
