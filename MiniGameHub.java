import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class MiniGameHub extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;


    // ── Colour palette ──────────────────────────────────────────────────
    private static final Color BG_DARK      = new Color(30, 30, 46);
    private static final Color BG_CARD      = new Color(39, 39, 58);
    private static final Color ACCENT       = new Color(137, 180, 250);
    private static final Color TEXT_PRIMARY  = new Color(205, 214, 244);
    private static final Color TEXT_DIM      = new Color(147, 153, 178);
    private static final Color GREEN         = new Color(166, 227, 161);
    private static final Color RED           = new Color(243, 139, 168);
    private static final Color YELLOW        = new Color(249, 226, 175);
    private static final Color SURFACE       = new Color(49, 50, 68);
    private static final Color ACCENT_BLUE   = ACCENT;
    private static final Color ACCENT_RED    = RED;
    private static final Color ACCENT_GOLD   = YELLOW;


    // ── Fonts ───────────────────────────────────────────────────────────
    private static final Font TITLE_FONT   = new Font("Segoe UI", Font.BOLD, 36);
    private static final Font HEADING_FONT = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font BUTTON_FONT  = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font LABEL_FONT   = new Font("Segoe UI", Font.PLAIN, 16);
    private static final Font GRID_FONT    = new Font("Segoe UI", Font.BOLD, 40);
    private static final Font SMALL_FONT   = new Font("Segoe UI", Font.PLAIN, 13);

    // ─────────────────────────────────────────────────────────────────────
    public MiniGameHub() {
        setTitle("Java Mini Game Hub");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel  = new JPanel(cardLayout);
        mainPanel.setBackground(BG_DARK);

        mainPanel.add(createMainMenu(),        "MENU");
        mainPanel.add(createTicTacToe(),        "TTT");
        mainPanel.add(createRockPaperScissors(),"RPS");
        mainPanel.add(createAntiGravityGame(),  "AG");

        add(mainPanel);
        cardLayout.show(mainPanel, "MENU");
    }

    // ══════════════════════════════════════════════════════════════════════
    //  UTILITY – styled button factory
    // ══════════════════════════════════════════════════════════════════════
    private JButton styledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(BUTTON_FONT);
        btn.setForeground(BG_DARK);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setPreferredSize(new Dimension(260, 48));
        Color hover = bg.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(bg); }
        });
        return btn;
    }

    private JButton smallBackButton() {
        JButton btn = new JButton("\u2190  Back to Menu");
        btn.setFont(SMALL_FONT);
        btn.setForeground(TEXT_DIM);
        btn.setBackground(SURFACE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.addActionListener(e -> {
            cardLayout.show(mainPanel, "MENU");
        });
        return btn;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  MAIN MENU
    // ══════════════════════════════════════════════════════════════════════
    private JPanel createMainMenu() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG_DARK);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.anchor = GridBagConstraints.CENTER;

        // Title
        JLabel title = new JLabel("Java Mini Game Hub");
        title.setFont(TITLE_FONT);
        title.setForeground(ACCENT);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 8, 0);
        panel.add(title, gbc);

        // Subtitle
        JLabel sub = new JLabel("Pick a game and have fun!");
        sub.setFont(LABEL_FONT);
        sub.setForeground(TEXT_DIM);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        panel.add(sub, gbc);

        // Buttons
        JButton btnTTT = styledButton("Tic Tac Toe", ACCENT);
        JButton btnRPS = styledButton("Rock Paper Scissors", GREEN);
        JButton btnAG  = styledButton("Anti-Gravity Game", YELLOW);

        btnTTT.addActionListener(e -> cardLayout.show(mainPanel, "TTT"));
        btnRPS.addActionListener(e -> cardLayout.show(mainPanel, "RPS"));
        btnAG.addActionListener(e -> cardLayout.show(mainPanel, "AG"));


        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridy = 2; panel.add(btnTTT, gbc);
        gbc.gridy = 3; panel.add(btnRPS, gbc);
        gbc.gridy = 4; panel.add(btnAG, gbc);

        return panel;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  GAME 1 – TIC TAC TOE
    // ══════════════════════════════════════════════════════════════════════
    private JPanel createTicTacToe() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 0));
        wrapper.setBackground(BG_DARK);

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(BG_CARD);
        topBar.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JLabel heading = new JLabel("Tic Tac Toe");
        heading.setFont(HEADING_FONT);
        heading.setForeground(ACCENT);
        topBar.add(heading, BorderLayout.WEST);
        topBar.add(smallBackButton(), BorderLayout.EAST);
        wrapper.add(topBar, BorderLayout.NORTH);

        // Status label
        JLabel statusLabel = new JLabel("Player X's turn", SwingConstants.CENTER);
        statusLabel.setFont(LABEL_FONT);
        statusLabel.setForeground(TEXT_PRIMARY);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 6, 0));
        statusLabel.setOpaque(true);
        statusLabel.setBackground(BG_DARK);

        // Grid
        JPanel grid = new JPanel(new GridLayout(3, 3, 6, 6));
        grid.setBackground(BG_DARK);
        grid.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));

        JButton[] cells = new JButton[9];
        final boolean[] xTurn = {true};
        final boolean[] gameOver = {false};

        for (int i = 0; i < 9; i++) {
            JButton cell = new JButton("");
            cell.setFont(GRID_FONT);
            cell.setForeground(TEXT_PRIMARY);
            cell.setBackground(SURFACE);
            cell.setFocusPainted(false);
            cell.setBorderPainted(false);
            cell.setOpaque(true);
            cell.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            cell.addActionListener(e -> {
                if (gameOver[0] || !cell.getText().isEmpty()) return;
                String mark = xTurn[0] ? "X" : "O";
                cell.setText(mark);
                cell.setForeground(xTurn[0] ? ACCENT : RED);
                xTurn[0] = !xTurn[0];

                String winner = checkTTTWinner(cells);
                if (winner != null) {
                    gameOver[0] = true;
                    statusLabel.setText(winner + " wins!");
                    statusLabel.setForeground(GREEN);
                    disableCells(cells);
                } else if (isBoardFull(cells)) {
                    gameOver[0] = true;
                    statusLabel.setText("It's a draw!");
                    statusLabel.setForeground(YELLOW);
                    disableCells(cells);
                } else {
                    statusLabel.setText("Player " + (xTurn[0] ? "X" : "O") + "'s turn");
                    statusLabel.setForeground(TEXT_PRIMARY);
                }
            });
            cells[i] = cell;
            grid.add(cell);
        }

        // Reset button
        JPanel bottomBar = new JPanel();
        bottomBar.setBackground(BG_DARK);
        bottomBar.setBorder(BorderFactory.createEmptyBorder(4, 0, 14, 0));
        JButton resetBtn = styledButton("Reset Game", ACCENT);
        resetBtn.setPreferredSize(new Dimension(180, 40));
        resetBtn.addActionListener(e -> {
            for (JButton c : cells) {
                c.setText("");
                c.setEnabled(true);
                c.setForeground(TEXT_PRIMARY);
                c.setBackground(SURFACE);
            }
            xTurn[0] = true;
            gameOver[0] = false;
            statusLabel.setText("Player X's turn");
            statusLabel.setForeground(TEXT_PRIMARY);
        });
        bottomBar.add(resetBtn);

        JPanel centre = new JPanel(new BorderLayout());
        centre.setBackground(BG_DARK);
        centre.add(statusLabel, BorderLayout.NORTH);
        centre.add(grid, BorderLayout.CENTER);
        centre.add(bottomBar, BorderLayout.SOUTH);
        wrapper.add(centre, BorderLayout.CENTER);
        return wrapper;
    }

    private String checkTTTWinner(JButton[] c) {
        int[][] lines = {
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
        };
        for (int[] l : lines) {
            String a = c[l[0]].getText(), b = c[l[1]].getText(), d = c[l[2]].getText();
            if (!a.isEmpty() && a.equals(b) && b.equals(d)) return a;
        }
        return null;
    }

    private boolean isBoardFull(JButton[] c) {
        for (JButton b : c) if (b.getText().isEmpty()) return false;
        return true;
    }

    private void disableCells(JButton[] c) {
        for (JButton b : c) b.setEnabled(false);
    }

    // ══════════════════════════════════════════════════════════════════════
    //  GAME 2 – ROCK PAPER SCISSORS
    // ══════════════════════════════════════════════════════════════════════
    private JPanel createRockPaperScissors() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG_DARK);

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(BG_CARD);
        topBar.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        JLabel heading = new JLabel("Rock Paper Scissors");
        heading.setFont(HEADING_FONT);
        heading.setForeground(GREEN);
        topBar.add(heading, BorderLayout.WEST);
        topBar.add(smallBackButton(), BorderLayout.EAST);
        wrapper.add(topBar, BorderLayout.NORTH);

        // Centre
        JPanel centre = new JPanel(new GridBagLayout());
        centre.setBackground(BG_DARK);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridwidth = 3;
        gbc.insets = new Insets(8, 0, 8, 0);

        JLabel prompt = new JLabel("Choose your weapon!");
        prompt.setFont(LABEL_FONT);
        prompt.setForeground(TEXT_PRIMARY);
        gbc.gridy = 0;
        centre.add(prompt, gbc);

        // Result labels
        JLabel playerLabel  = new JLabel(" ");
        JLabel cpuLabel     = new JLabel(" ");
        JLabel resultLabel  = new JLabel(" ");
        for (JLabel lb : new JLabel[]{playerLabel, cpuLabel, resultLabel}) {
            lb.setFont(LABEL_FONT);
            lb.setForeground(TEXT_PRIMARY);
            lb.setHorizontalAlignment(SwingConstants.CENTER);
        }

        // Score
        final int[] wins = {0}, losses = {0}, draws = {0};
        JLabel scoreLabel = new JLabel("W: 0  |  L: 0  |  D: 0");
        scoreLabel.setFont(SMALL_FONT);
        scoreLabel.setForeground(TEXT_DIM);

        // Choice buttons
        String[] choices = {"Rock", "Paper", "Scissors"};
        Random rand = new Random();
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        btnRow.setBackground(BG_DARK);
        Color[] btnColors = {RED, ACCENT, GREEN};

        for (int i = 0; i < 3; i++) {
            final int idx = i;
            JButton btn = styledButton(choices[i], btnColors[i]);
            btn.setPreferredSize(new Dimension(160, 52));
            btn.addActionListener(e -> {
                int cpuIdx = rand.nextInt(3);
                playerLabel.setText("You chose: " + choices[idx]);
                cpuLabel.setText("CPU chose: " + choices[cpuIdx]);

                if (idx == cpuIdx) {
                    resultLabel.setText("It's a Draw!");
                    resultLabel.setForeground(YELLOW);
                    draws[0]++;
                } else if ((idx == 0 && cpuIdx == 2) ||
                           (idx == 1 && cpuIdx == 0) ||
                           (idx == 2 && cpuIdx == 1)) {
                    resultLabel.setText("You Win!");
                    resultLabel.setForeground(GREEN);
                    wins[0]++;
                } else {
                    resultLabel.setText("You Lose!");
                    resultLabel.setForeground(RED);
                    losses[0]++;
                }
                scoreLabel.setText("W: " + wins[0] + "  |  L: " + losses[0] + "  |  D: " + draws[0]);
            });
            btnRow.add(btn);
        }

        gbc.gridy = 1; gbc.insets = new Insets(18, 0, 18, 0);
        centre.add(btnRow, gbc);

        gbc.insets = new Insets(6, 0, 4, 0);
        gbc.gridy = 2; centre.add(playerLabel, gbc);
        gbc.gridy = 3; centre.add(cpuLabel, gbc);
        gbc.gridy = 4; gbc.insets = new Insets(12, 0, 4, 0);
        centre.add(resultLabel, gbc);
        gbc.gridy = 5; gbc.insets = new Insets(16, 0, 0, 0);
        centre.add(scoreLabel, gbc);

        wrapper.add(centre, BorderLayout.CENTER);
        return wrapper;
    }

    // ══════════════════════════════════════════════════════════════════════
    //  GAME 3 – ANTI-GRAVITY BALL GAME
    // ══════════════════════════════════════════════════════════════════════
    private JPanel createAntiGravityGame() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG_DARK);

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(BG_CARD);
        topBar.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        JLabel heading = new JLabel("Anti-Gravity Ball");
        heading.setFont(HEADING_FONT);
        heading.setForeground(YELLOW);
        topBar.add(heading, BorderLayout.WEST);

        JButton backBtn = smallBackButton();
        topBar.add(backBtn, BorderLayout.EAST);
        wrapper.add(topBar, BorderLayout.NORTH);

        // Game panel
        AntiGravityPanel gamePanel = new AntiGravityPanel();
        wrapper.add(gamePanel, BorderLayout.CENTER);

        // When this card is shown, start the timer and request focus
        wrapper.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                gamePanel.reset();
                gamePanel.startTimer();
                gamePanel.requestFocusInWindow();
            }
            @Override
            public void componentHidden(ComponentEvent e) {
                gamePanel.stopTimer();
            }
        });

        return wrapper;
    }

    // ── Inner class: custom panel for the Anti-Gravity game ─────────────
    private class AntiGravityPanel extends JPanel implements KeyListener {
        // ── Game Physics ──────────────────────────────────────────────────
        private double x, y, vx, vy;
        private int gravity = 1;        // +1 = down, -1 = up
        private int score = 0;
        private boolean leftPressed, rightPressed;
        private Timer timer;
        private final int BALL_R = 14;

        // ── Game State ────────────────────────────────────────────────────
        private boolean gameRunning = false;    // Is the game actively playing?
        private boolean gameOver = false;       // Has the game ended?

        // ── Starfield decoration ──────────────────────────────────────────
        private Star[] stars;
        private static final int STAR_COUNT = 80;

        // ── Star class for better rendering ───────────────────────────────
        private class Star {
            int x, y, size, opacity;

            Star() {
                Random r = new Random();
                this.x = r.nextInt(1000);
                this.y = r.nextInt(700);
                this.size = r.nextInt(2) + 1;
                this.opacity = r.nextInt(100) + 100;
            }
        }

        AntiGravityPanel() {
            setBackground(BG_DARK);
            setFocusable(true);
            addKeyListener(this);
            generateStars();
        }

        private void generateStars() {
            stars = new Star[STAR_COUNT];
            for (int i = 0; i < STAR_COUNT; i++) {
                stars[i] = new Star();
            }
        }

        // ──────────────────────────────────────────────────────────────────
        //  Game Reset - Initialize game state and position
        // ──────────────────────────────────────────────────────────────────
        void resetGame() {
            // Center position
            int w = getWidth();
            int h = getHeight();
            x = w > 0 ? w / 2.0 : 350;
            y = h > 0 ? h / 2.0 : 250;

            // Reset velocity and state
            vx = 0;
            vy = 0;
            gravity = 1;
            score = 0;
            leftPressed = false;
            rightPressed = false;

            // Game states
            gameRunning = true;
            gameOver = false;

            // Regenerate stars for visual freshness
            generateStars();

            // Request repaint
            repaint();
        }

        void reset() {
            resetGame();
        }

        void startTimer() {
            if (timer != null) timer.stop();
            timer = new Timer(20, e -> {
                if (gameOver) return;        // Don't update if game over
                if (gameRunning) {
                    updateGame();
                    checkCollision();
                }
                repaint();
            });
            timer.start();
        }

        void stopTimer() {
            gameRunning = false;
            if (timer != null) timer.stop();
        }

        // ──────────────────────────────────────────────────────────────────
        //  Game Update - Handle physics and movement
        // ──────────────────────────────────────────────────────────────────
        private void updateGame() {
            // Horizontal control with acceleration and friction
            double accel = 0.7;
            double friction = 0.92;
            if (leftPressed) vx -= accel;
            if (rightPressed) vx += accel;
            vx *= friction;

            // Apply gravity
            vy += gravity * 0.45;

            // Terminal velocity constraints
            if (vy > 10) vy = 10;
            if (vy < -10) vy = -10;

            // Update position
            x += vx;
            y += vy;

            // Increment score only when game is running
            score++;
        }

        // ──────────────────────────────────────────────────────────────────
        //  Collision Detection - Check boundaries and end game if collided
        // ──────────────────────────────────────────────────────────────────
        private void checkCollision() {
            int w = getWidth();
            int h = getHeight();

            // Check collision with all boundaries
            boolean collided = false;

            // Top boundary
            if (y - BALL_R <= 0) {
                collided = true;
            }
            // Bottom boundary
            else if (y + BALL_R >= h) {
                collided = true;
            }
            // Left boundary
            else if (x - BALL_R <= 0) {
                collided = true;
            }
            // Right boundary
            else if (x + BALL_R >= w) {
                collided = true;
            }

            // If collision detected, end the game
            if (collided) {
                endGame();
            }
        }

        // ──────────────────────────────────────────────────────────────────
        //  End Game - Stop all activity and display game over state
        // ──────────────────────────────────────────────────────────────────
        private void endGame() {
            gameRunning = false;
            gameOver = true;
            if (timer != null) {
                timer.stop();
            }
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // ── Draw space background with gradient ──────────────────────
            GradientPaint bgGradient = new GradientPaint(0, 0, new Color(10, 15, 35),
                                                         0, h, new Color(20, 30, 50));
            g.setPaint(bgGradient);
            g.fillRect(0, 0, w, h);

            // ── Draw starfield ──────────────────────────────────────────
            for (Star star : stars) {
                g.setColor(new Color(255, 255, 255, star.opacity));
                g.fillOval(star.x % w, star.y, star.size, star.size);
            }

            // ── Draw ball with glow effect ──────────────────────────────
            Color ballColor = gravity == 1 ? ACCENT_BLUE : ACCENT_RED;

            // Multi-layer glow
            for (int i = 6; i >= 1; i--) {
                float alpha = (60 * (1 - i / 7f)) / 255f;
                g.setColor(new Color(ballColor.getRed(), ballColor.getGreen(), ballColor.getBlue(), (int) (alpha * 255)));
                int r = BALL_R + i * 8;
                g.fillOval((int) x - r, (int) y - r, r * 2, r * 2);
            }

            // Ball core
            g.setColor(ballColor);
            g.fillOval((int) x - BALL_R, (int) y - BALL_R, BALL_R * 2, BALL_R * 2);

            // Bright highlight
            g.setColor(new Color(255, 255, 255, 120));
            g.fillOval((int) x - BALL_R + 5, (int) y - BALL_R + 4, 12, 10);

            // Inner highlight
            g.setColor(new Color(255, 255, 255, 180));
            g.fillOval((int) x - BALL_R + 6, (int) y - BALL_R + 5, 8, 6);

            // ── Draw HUD (Score and Gravity) ───────────────────────────
            g.setFont(new Font("Segoe UI", Font.BOLD, 36));
            g.setColor(ACCENT_GOLD);
            String scoreText = "Score: " + score;
            FontMetrics fm = g.getFontMetrics();
            g.drawString(scoreText, w - fm.stringWidth(scoreText) - 20, 45);

            // Gravity indicator
            g.setFont(LABEL_FONT);
            g.setColor(TEXT_PRIMARY);
            String gravDir = gravity == 1 ? "↓ GRAVITY DOWN" : "↑ GRAVITY UP";
            g.drawString(gravDir, 14, 32);

            // ── Draw GAME OVER screen if game ended ────────────────────
            if (gameOver) {
                // Semi-transparent overlay
                g.setColor(new Color(0, 0, 0, 150));
                g.fillRect(0, 0, w, h);

                // GAME OVER text
                g.setFont(new Font("Segoe UI", Font.BOLD, 72));
                g.setColor(ACCENT_RED);
                String gameOverText = "GAME OVER";
                FontMetrics fmLarge = g.getFontMetrics();
                int gameOverX = (w - fmLarge.stringWidth(gameOverText)) / 2;
                int gameOverY = (h / 2) - 50;
                g.drawString(gameOverText, gameOverX, gameOverY);

                // Final score
                g.setFont(new Font("Segoe UI", Font.BOLD, 48));
                g.setColor(ACCENT_GOLD);
                String finalScoreText = "Final Score: " + score;
                FontMetrics fmScore = g.getFontMetrics();
                int scoreX = (w - fmScore.stringWidth(finalScoreText)) / 2;
                int scoreY = gameOverY + 80;
                g.drawString(finalScoreText, scoreX, scoreY);

                // Restart hint
                g.setFont(SMALL_FONT);
                g.setColor(TEXT_DIM);
                String restartText = "Press R to Restart";
                FontMetrics fmHint = g.getFontMetrics();
                int restartX = (w - fmHint.stringWidth(restartText)) / 2;
                int restartY = scoreY + 60;
                g.drawString(restartText, restartX, restartY);
            } else {
                // ── Draw controls hint (only during active game) ────────
                g.setFont(SMALL_FONT);
                g.setColor(TEXT_DIM);
                String controls = "SPACE = flip gravity  |  ← → = move";
                fm = g.getFontMetrics();
                g.drawString(controls, w / 2 - fm.stringWidth(controls) / 2, h - 12);
            }
        }

        // ──────────────────────────────────────────────────────────────────
        //  Input Handling - Keyboard events
        // ──────────────────────────────────────────────────────────────────
        public void keyPressed(KeyEvent e) {
            int k = e.getKeyCode();

            // SPACE: Toggle gravity (only if game is running)
            if (k == KeyEvent.VK_SPACE && gameRunning && !gameOver) {
                gravity *= -1;
            }

            // R: Restart game
            if (k == KeyEvent.VK_R) {
                resetGame();
                startTimer();
            }

            // Movement keys
            if (k == KeyEvent.VK_LEFT) leftPressed = true;
            if (k == KeyEvent.VK_RIGHT) rightPressed = true;
        }

        public void keyReleased(KeyEvent e) {
            int k = e.getKeyCode();
            if (k == KeyEvent.VK_LEFT) leftPressed = false;
            if (k == KeyEvent.VK_RIGHT) rightPressed = false;
        }

        public void keyTyped(KeyEvent e) {
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //  MAIN
    // ══════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MiniGameHub hub = new MiniGameHub();
            hub.setVisible(true);
        });
    }
}
