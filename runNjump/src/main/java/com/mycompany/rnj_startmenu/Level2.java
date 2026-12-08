/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.rnj_startmenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;
/**
 *
 * @author mamdi
 */
public class Level2 extends javax.swing.JFrame {

    // Player variables (Chunky 8-bit scale)
    private int playerX = 100;
    private int playerY = 340; // Positioned above the higher ground
    private final int SCALE = 4;
    private int playerWidth = 8 * SCALE;   // 32 pixels wide
    private int playerHeight = 12 * SCALE; // 48 pixels tall
    private int xVelocity = 0;
    private int yVelocity = 0;

    // Movement speeds & Physics
    private final int MOVE_SPEED = 5;
    private final int JUMP_STRENGTH = -15;
    private final int GRAVITY = 1;
    private final int GROUND_Y = 440; // Higher ground level matching retro style

    // Level 2's local AI adjusts shot timing and aim based on player position and movement.
    private static final int MIN_SKY_SHOT_DELAY = 120;
    private static final int MAX_SKY_SHOT_DELAY = 240;
    private static final int SKY_SHOT_SIZE = 16;
    private final double SKY_SHOT_SPEED = MOVE_SPEED;
    private int skyShotTimer = 0;
    private int nextSkyShotDelay = MAX_SKY_SHOT_DELAY;
    private final ArrayList<SkyShot> skyShots = new ArrayList<>();
    private final Random random = new Random();

    // 3-Minute Countdown Timer for Level 2
    private int remainingFrames = 3 * 60 * 60;
    private JLabel timerLabel;

    private class SkyShot {
        double x, y;
        double vx, vy;

        SkyShot(double x, double y, double vx, double vy) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
        }

        void update() {
            x += vx;
            y += vy;
        }

        Rectangle getBounds() {
            return new Rectangle((int) Math.round(x), (int) Math.round(y),
                SKY_SHOT_SIZE, SKY_SHOT_SIZE);
        }
    }

    // Moving platforms use the same movement speeds as Level 1.
    private class MovingPlatform {
        Rectangle rect;
        int vx, vy; // Velocity components for both horizontal and vertical movement

        public MovingPlatform(int x, int y, int width, int height, int vx, int vy) {
            this.rect = new Rectangle(x, y, width, height);
            this.vx = vx;
            this.vy = vy;
        }

        public void update() {
            rect.x += vx;
            rect.y += vy;

            // Bounce off left and right screen boundaries
            if (rect.x <= 0 || rect.x + rect.width >= 800) {
                vx = -vx;
            }
            // Bounce off top area and ground level
            if (rect.y <= 60 || rect.y + rect.height >= GROUND_Y - 10) {
                vy = -vy;
            }
        }
    }

    private MovingPlatform[] platforms;

    // Open Door at top right
    private final Rectangle openDoor = new Rectangle(700, 80, 50, 80);

    // Key states
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean isGrounded = false;

    private Timer gameTimer;
    private GamePanel gamePanel;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Level2.class.getName());

    /**
     * Creates new form Level2
     */
    public Level2() {
        initComponents();
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Use the same platform speeds as Level 1.
        platforms = new MovingPlatform[] {
            new MovingPlatform(100, 320, 128, 24, 1, -1),
            new MovingPlatform(300, 240, 128, 24, -2, 1),
            new MovingPlatform(450, 180, 128, 24, 1, 1),
            new MovingPlatform(200, 120, 128, 24, -1, -1),
            new MovingPlatform(550, 100, 128, 24, 2, -1)
        };

        scheduleNextSkyShot();

        initGamePanel();
    }

    // Helper method to return to the StartPanel menu
    private void returnToMenu() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
        dispose();

        java.awt.EventQueue.invokeLater(() -> {
            StartPanel startMenu = new StartPanel();
            startMenu.setVisible(true);
        });
    }

    // Helper method to transition to Level 3
    private void goToLevel3() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
        dispose(); // Close Level 2 window

        java.awt.EventQueue.invokeLater(() -> {
            Level3 level3Frame = new Level3();
            level3Frame.setVisible(true);
        });
    }

    private void initGamePanel() {
        // Initialize the custom game panel
        gamePanel = new GamePanel();
        gamePanel.setFocusable(true);

        // Add key listener for WASD, Space, and Escape
        gamePanel.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
                    leftPressed = true;
                }
                if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
                    rightPressed = true;
                }
                if (key == KeyEvent.VK_SPACE) {
                    if (isGrounded) {
                        yVelocity = JUMP_STRENGTH;
                        isGrounded = false;
                    }
                }
                if (key == KeyEvent.VK_ESCAPE) {
                    returnToMenu();
                }
            }

            public void keyReleased(KeyEvent e) {
                int key = e.getKeyCode();
                if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
                    leftPressed = false;
                }
                if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
                    rightPressed = false;
                }
            }
        });

        // Create a top control panel aligned to the LEFT with text button and timer label
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        topPanel.setBackground(new Color(92, 148, 252));

        JButton btnBack = new JButton("Back to Menu");
        btnBack.setFocusable(false); // Prevents the button from stealing keyboard focus from the game
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                returnToMenu();
            }
        });
        topPanel.add(btnBack);

        // Setup 3-Minute Timer Display Label for Level 2
        timerLabel = new JLabel("TIME: 03:00");
        timerLabel.setForeground(Color.WHITE);
        timerLabel.setFont(new Font("Courier New", Font.BOLD, 16));
        topPanel.add(timerLabel);

        // Setup frame content pane
        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(topPanel, BorderLayout.NORTH);
        getContentPane().add(gamePanel, BorderLayout.CENTER);
        revalidate();
        repaint();

        // Start game loop timer (~60 FPS)
        gameTimer = new Timer(16, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateGame();
                gamePanel.repaint();
            }
        });
        gameTimer.start();

        // Request focus so key events register immediately
        gamePanel.requestFocusInWindow();
    }

    private void updateGame() {
        // Handle Countdown Timer logic (3-minute countdown)
        if (remainingFrames > 0) {
            remainingFrames--;
            int totalSeconds = (remainingFrames + 59) / 60;
            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;
            timerLabel.setText(String.format("TIME: %02d:%02d", minutes, seconds));

            if (remainingFrames <= 0) {
                returnToMenu(); // Automatically returns to start panel when time runs out
                return;
            }
        }

        // Horizontal movement logic
        xVelocity = 0;
        if (leftPressed) {
            xVelocity = -MOVE_SPEED;
        }
        if (rightPressed) {
            xVelocity = MOVE_SPEED;
        }
        playerX += xVelocity;

        // Apply gravity & vertical movement
        yVelocity += GRAVITY;
        playerY += yVelocity;

        // Update all moving platforms
        for (MovingPlatform mp : platforms) {
            mp.update();
        }

        // Assume airborne until collision check proves otherwise
        isGrounded = false;

        // Floor collision check
        if (playerY + playerHeight >= GROUND_Y) {
            playerY = GROUND_Y - playerHeight;
            yVelocity = 0;
            isGrounded = true;
        }

        // Player bounding box for collisions
        Rectangle playerRect = new Rectangle(playerX, playerY, playerWidth, playerHeight);

        if (updateSkyShots(playerRect)) {
            playerY = GROUND_Y - playerHeight;
            yVelocity = 0;
            isGrounded = true;
            playerRect.setLocation(playerX, playerY);
        }

        // Platform collision checks
        for (MovingPlatform mp : platforms) {
            // Check platform collision (carrying both horizontal and vertical momentum)
            Rectangle p = mp.rect;
            if (playerX + playerWidth > p.x && playerX < p.x + p.width) {
                int feetY = playerY + playerHeight;
                if (feetY >= p.y && feetY <= p.y + 15 && yVelocity >= 0) {
                    playerY = p.y - playerHeight;
                    yVelocity = 0;
                    isGrounded = true;
                    // Carry both horizontal and vertical platform momentum
                    playerX += mp.vx;
                    playerY += mp.vy;
                }
            }
        }

        // Check if player reaches the open door at top right -> Transition to Level 3
        if (playerRect.intersects(openDoor)) {
            goToLevel3();
            return;
        }

        // Screen boundary limits
        if (playerX < 0) playerX = 0;
        if (playerX > gamePanel.getWidth() - playerWidth) {
            playerX = gamePanel.getWidth() - playerWidth;
        }
    }

    private boolean updateSkyShots(Rectangle playerRect) {
        boolean playerHit = false;
        for (int i = skyShots.size() - 1; i >= 0; i--) {
            SkyShot shot = skyShots.get(i);
            shot.update();
            Rectangle bounds = shot.getBounds();

            if (bounds.intersects(playerRect)) {
                skyShots.remove(i);
                playerHit = true;
            } else if (bounds.y > GROUND_Y || bounds.x + bounds.width < 0
                    || bounds.x > 800 || bounds.y + bounds.height < 0) {
                skyShots.remove(i);
            }
        }

        skyShotTimer++;
        if (skyShotTimer >= nextSkyShotDelay) {
            fireSkyBurst();
            scheduleNextSkyShot();
        }
        return playerHit;
    }

    private void fireSkyBurst() {
        int shotCount = getPlayerPressure() >= 0.5 ? 3 : 2;
        double spread = 22.0;
        for (int i = 0; i < shotCount; i++) {
            double aimOffset = (i - (shotCount - 1) / 2.0) * spread;
            fireSkyShot(aimOffset);
        }
    }

    private void fireSkyShot(double aimOffset) {
        double startX = random.nextInt(800 - SKY_SHOT_SIZE + 1);
        double startY = -SKY_SHOT_SIZE;
        double targetY = playerY + playerHeight / 2.0;
        double targetX = playerX + playerWidth / 2.0 + aimOffset;

        for (int i = 0; i < 2; i++) {
            double distance = Math.hypot(targetX - startX, targetY - startY);
            double travelFrames = distance / SKY_SHOT_SPEED;
            targetX = Math.max(0, Math.min(800,
                playerX + playerWidth / 2.0 + aimOffset + xVelocity * travelFrames));
        }

        double dx = targetX - startX;
        double dy = targetY - startY;
        double distance = Math.hypot(dx, dy);
        skyShots.add(new SkyShot(startX, startY,
            dx / distance * SKY_SHOT_SPEED,
            dy / distance * SKY_SHOT_SPEED));
    }

    private void scheduleNextSkyShot() {
        skyShotTimer = 0;
        double pressure = getPlayerPressure();
        nextSkyShotDelay = (int) Math.round(
            MAX_SKY_SHOT_DELAY - pressure * (MAX_SKY_SHOT_DELAY - MIN_SKY_SHOT_DELAY));
    }

    private double getPlayerPressure() {
        double horizontalProgress = Math.min(1.0,
            Math.max(0.0, playerX / (double) (800 - playerWidth)));
        double verticalProgress = Math.min(1.0,
            Math.max(0.0, (GROUND_Y - playerY) / (double) GROUND_Y));
        double movement = Math.min(1.0,
            (Math.abs(xVelocity) + Math.abs(yVelocity))
                / (double) (MOVE_SPEED + Math.abs(JUMP_STRENGTH)));

        int playerCenterX = playerX + playerWidth / 2;
        int nearestPlatformDistance = 800;
        for (MovingPlatform platform : platforms) {
            int distance = Math.max(0,
                Math.max(platform.rect.x - playerCenterX,
                    playerCenterX - (platform.rect.x + platform.rect.width)));
            nearestPlatformDistance = Math.min(nearestPlatformDistance, distance);
        }
        double platformProximity = 1.0 - Math.min(1.0, nearestPlatformDistance / 200.0);

        return (horizontalProgress + verticalProgress + movement + platformProximity) / 4.0;
    }

    // Inner panel class for chunky 8-bit retro rendering
    private class GamePanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2d = (Graphics2D) g;
            // Emulate chunky 8-bit pixels by disabling antialiasing entirely
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);

            int width = getWidth();
            int height = getHeight();

            RetroPixelArt.drawBackground(g2d, width, height, GROUND_Y, SCALE);
            RetroPixelArt.drawGround(g2d, width, height, GROUND_Y, SCALE);
            RetroPixelArt.drawPortal(g2d, openDoor, SCALE);

            for (MovingPlatform mp : platforms) {
                RetroPixelArt.drawPlatform(g2d, mp.rect, SCALE);
            }

            for (SkyShot shot : skyShots) {
                RetroPixelArt.drawSkyShot(g2d, shot.getBounds());
            }

            Color playerColor = NewJFrame.playerColor == null ? Color.WHITE : NewJFrame.playerColor;
            RetroPixelArt.drawPlayer(g2d, playerX, playerY, SCALE, playerColor);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            Level2 frame = new Level2();
            frame.setVisible(true);
            if (frame.gamePanel != null) {
                frame.gamePanel.requestFocusInWindow();
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
