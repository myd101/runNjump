/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.rnj_startmenu;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;
/**
 *
 * @author mamdi
 */
public class Level1 extends javax.swing.JFrame {
// Player variables (Chunky 8-bit scale)
    private int playerX = 100;
    private int playerY = 340; // Positioned above the higher ground
    private final int SCALE = 4;
    private int playerWidth = 8 * SCALE;  // 32 pixels wide
    private int playerHeight = 12 * SCALE; // 48 pixels tall
    private int xVelocity = 0;
    private int yVelocity = 0;
    
    // Movement speeds & Physics
    private final int MOVE_SPEED = 5;
    private final int JUMP_STRENGTH = -15;
    private final int GRAVITY = 1;
    private final int GROUND_Y = 440; // Higher ground level matching retro style
    
    // Local game AI adapts enemy timing and placement to the player's position and movement.
    private static final int ENEMIES_PER_WAVE = 3;
    private static final int MIN_ENEMY_SPAWN_DELAY = 120;
    private static final int MAX_ENEMY_SPAWN_DELAY = 300;
    private static final int MIN_ENEMY_VISIBLE_DURATION = 60;
    private static final int MAX_ENEMY_VISIBLE_DURATION = 180;
    private int enemySpawnTimer = 0;
    private int enemySpawnDelay = MAX_ENEMY_SPAWN_DELAY;
    private int enemyVisibleTimer = 0;
    private int enemyVisibleDuration = MIN_ENEMY_VISIBLE_DURATION;
    private boolean enemiesVisible = false;
    private final Random random = new Random();
    
    // 3-Minute Countdown Timer (3 mins * 60 seconds * 60 FPS = 10800 frames)
    private int remainingFrames = 3 * 60 * 60;
    private JLabel timerLabel;
    
    // Moving Platforms with 2D simultaneous movement (slower speeds) and optional active enemy
    private class MovingPlatform {
        Rectangle rect;
        int vx, vy; // Velocity components for both horizontal and vertical movement
        Rectangle enemyRect; // Enemy riding on this platform
        int enemyOffsetX;
        boolean hasEnemy = false;

        public MovingPlatform(int x, int y, int width, int height, int vx, int vy) {
            this.rect = new Rectangle(x, y, width, height);
            this.vx = vx;
            this.vy = vy;
            this.enemyRect = new Rectangle(0, 0, 32, 24);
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

            // Keep enemy locked on top of the moving platform if active
            if (hasEnemy) {
                enemyRect.x = rect.x + enemyOffsetX;
                enemyRect.y = rect.y - enemyRect.height;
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
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Level1.class.getName());

    /**
     * Creates new form Level1
     */
    public Level1() {
        initComponents();
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Initialize all 5 platforms with slower simultaneous 2D movement across the screen
        platforms = new MovingPlatform[] {
            new MovingPlatform(100, 320, 128, 24, 1, -1),
            new MovingPlatform(300, 240, 128, 24, -2, 1),
            new MovingPlatform(450, 180, 128, 24, 1, 1),
            new MovingPlatform(200, 120, 128, 24, -1, -1),
            new MovingPlatform(550, 100, 128, 24, 2, -1)
        };

        scheduleNextEnemySpawn();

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

    // Helper method to transition to Level 2
    private void goToLevel2() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
        dispose(); // Close Level 1 window
        
        java.awt.EventQueue.invokeLater(() -> {
            Level2 level2Frame = new Level2();
            level2Frame.setVisible(true);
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

        // Setup 3-Minute Timer Display Label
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

        // Update all moving platforms and their enemies
        for (MovingPlatform mp : platforms) {
            mp.update();
        }

        updateEnemySpawning();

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

        // Platform & Enemy collision checks
        for (MovingPlatform mp : platforms) {
            // Check if player touches an active enemy -> send back to ground
            if (mp.hasEnemy && playerRect.intersects(mp.enemyRect)) {
                playerY = GROUND_Y - playerHeight;
                yVelocity = 0;
                isGrounded = true;
                break;
            }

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

        // Check if player reaches the open door at top right -> Transition to Level 2
        if (playerRect.intersects(openDoor)) {
            goToLevel2();
            return;
        }

        // Screen boundary limits
        if (playerX < 0) playerX = 0;
        if (playerX > gamePanel.getWidth() - playerWidth) {
            playerX = gamePanel.getWidth() - playerWidth;
        }
    }

    private void spawnEnemyWave() {
        for (MovingPlatform mp : platforms) {
            mp.hasEnemy = false;
        }
        for (int count = 0; count < ENEMIES_PER_WAVE; count++) {
            MovingPlatform platform = chooseEnemyPlatform();
            platform.enemyOffsetX = chooseEnemyOffset(platform);
            platform.enemyRect.x = platform.rect.x + platform.enemyOffsetX;
            platform.enemyRect.y = platform.rect.y - platform.enemyRect.height;
            platform.hasEnemy = true;
        }
    }

    private MovingPlatform chooseEnemyPlatform() {
        double totalWeight = 0;
        for (MovingPlatform platform : platforms) {
            if (!platform.hasEnemy) {
                totalWeight += getPlatformSpawnWeight(platform);
            }
        }

        double selection = random.nextDouble() * totalWeight;
        for (MovingPlatform platform : platforms) {
            if (!platform.hasEnemy) {
                selection -= getPlatformSpawnWeight(platform);
                if (selection < 0) {
                    return platform;
                }
            }
        }
        throw new IllegalStateException("Unable to choose a platform for an enemy.");
    }

    private double getPlatformSpawnWeight(MovingPlatform platform) {
        int playerCenterX = playerX + playerWidth / 2;
        int horizontalDistance = getHorizontalPlatformDistance(platform, playerCenterX);
        int verticalDistance = Math.abs(playerY + playerHeight - platform.rect.y);
        double horizontalProximity = 1.0 - Math.min(1.0, horizontalDistance / 320.0);
        double verticalProximity = 1.0 - Math.min(1.0, verticalDistance / 320.0);
        boolean movingTowardPlatform = (xVelocity > 0 && platform.rect.getCenterX() > playerCenterX)
            || (xVelocity < 0 && platform.rect.getCenterX() < playerCenterX);
        double movementAlignment = movingTowardPlatform
            ? Math.abs(xVelocity) / (double) MOVE_SPEED
            : 0.0;

        return 1.0 + horizontalProximity + verticalProximity + movementAlignment;
    }

    private int chooseEnemyOffset(MovingPlatform platform) {
        int maxOffset = platform.rect.width - platform.enemyRect.width;
        if (maxOffset < 0) {
            throw new IllegalStateException("Enemy is wider than its platform.");
        }

        double projectedPlayerX = playerX + playerWidth / 2.0 + xVelocity * 12.0;
        double[] positionWeights = new double[maxOffset + 1];
        double totalWeight = 0;
        for (int offset = 0; offset <= maxOffset; offset++) {
            double enemyCenterX = platform.rect.x + offset + platform.enemyRect.width / 2.0;
            double distance = Math.abs(enemyCenterX - projectedPlayerX);
            double alignment = 1.0 - Math.min(1.0, distance / 200.0);
            positionWeights[offset] = 1.0 + alignment;
            totalWeight += positionWeights[offset];
        }

        double selection = random.nextDouble() * totalWeight;
        for (int offset = 0; offset < positionWeights.length; offset++) {
            selection -= positionWeights[offset];
            if (selection < 0) {
                return offset;
            }
        }
        return maxOffset;
    }

    private int getHorizontalPlatformDistance(MovingPlatform platform, int playerCenterX) {
        return Math.max(0,
            Math.max(platform.rect.x - playerCenterX, playerCenterX - (platform.rect.x + platform.rect.width)));
    }

    private void updateEnemySpawning() {
        if (enemiesVisible) {
            enemyVisibleTimer++;
            if (enemyVisibleTimer >= enemyVisibleDuration) {
                for (MovingPlatform mp : platforms) {
                    mp.hasEnemy = false;
                }
                enemiesVisible = false;
                enemyVisibleTimer = 0;
                scheduleNextEnemySpawn();
            }
            return;
        }

        enemySpawnTimer++;
        if (enemySpawnTimer >= enemySpawnDelay) {
            spawnEnemyWave();
            enemiesVisible = true;
            enemyVisibleTimer = 0;
            enemyVisibleDuration = (int) Math.round(
                MAX_ENEMY_VISIBLE_DURATION
                    - getEnemyPressure() * (MAX_ENEMY_VISIBLE_DURATION - MIN_ENEMY_VISIBLE_DURATION));
        }
    }

    private void scheduleNextEnemySpawn() {
        enemySpawnTimer = 0;
        enemySpawnDelay = (int) Math.round(
            MAX_ENEMY_SPAWN_DELAY
                - getEnemyPressure() * (MAX_ENEMY_SPAWN_DELAY - MIN_ENEMY_SPAWN_DELAY));
    }

    private double getEnemyPressure() {
        double horizontalProgress = Math.min(1.0,
            Math.max(0.0, playerX / (double) (800 - playerWidth)));
        double verticalProgress = Math.min(1.0,
            Math.max(0.0, (GROUND_Y - playerY) / (double) GROUND_Y));
        double movement = Math.min(1.0,
            (Math.abs(xVelocity) + Math.abs(yVelocity)) / (double) (MOVE_SPEED + Math.abs(JUMP_STRENGTH)));

        int playerCenterX = playerX + playerWidth / 2;
        int nearestPlatformDistance = 800;
        for (MovingPlatform mp : platforms) {
            int distance = getHorizontalPlatformDistance(mp, playerCenterX);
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

                if (mp.hasEnemy) {
                    RetroPixelArt.drawEnemy(g2d, mp.enemyRect);
                }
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

        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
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
            Level1 frame = new Level1();
            frame.setVisible(true);
            if (frame.gamePanel != null) {
                frame.gamePanel.requestFocusInWindow();
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
