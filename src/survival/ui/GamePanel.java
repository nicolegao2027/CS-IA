package survival.ui;

import survival.model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;

public class GamePanel extends JPanel {
    private static final int CELL_SIZE = 48;

    private Level level;
    private int timeRemaining;
    private Timer countdownTimer;
    private boolean gameOver;
    private boolean playerSurvived;

    private final JLabel timerLabel;
    private final JLabel resourceLabel;
    private final JLabel levelLabel;
    private final JLabel messageLabel;
    private final JPanel endButtonsPanel;

    private boolean acceptingInput;

    private Consumer<String> navigationCallback;

    public GamePanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(30, 30, 40));
        setFocusable(true);
        setupKeyBindings();

        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        topPanel.setOpaque(false);
        topPanel.setFocusable(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 20));

        levelLabel = createStyledLabel("", SwingConstants.LEFT);
        resourceLabel = createStyledLabel("", SwingConstants.CENTER);
        timerLabel = createStyledLabel("40s", SwingConstants.RIGHT);

        topPanel.add(levelLabel);
        topPanel.add(resourceLabel);
        topPanel.add(timerLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setOpaque(false);
        bottomPanel.setFocusable(false);

        messageLabel = createStyledLabel("", SwingConstants.CENTER);
        messageLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        messageLabel.setVisible(false);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottomPanel.add(messageLabel);

        endButtonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        endButtonsPanel.setOpaque(false);
        endButtonsPanel.setVisible(false);
        bottomPanel.add(endButtonsPanel);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupKeyBindings() {
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        bindMoveKey(inputMap, actionMap, KeyEvent.VK_UP, "moveUp", 0, -1);
        bindMoveKey(inputMap, actionMap, KeyEvent.VK_DOWN, "moveDown", 0, 1);
        bindMoveKey(inputMap, actionMap, KeyEvent.VK_LEFT, "moveLeft", -1, 0);
        bindMoveKey(inputMap, actionMap, KeyEvent.VK_RIGHT, "moveRight", 1, 0);
    }

    private void bindMoveKey(InputMap inputMap, ActionMap actionMap, int keyCode,
                             String actionName, int dx, int dy) {
        inputMap.put(KeyStroke.getKeyStroke(keyCode, 0), actionName);
        actionMap.put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                movePlayer(dx, dy);
            }
        });
    }

    public void activateInput() {
        acceptingInput = true;
        requestFocusInWindow();
    }

    private JLabel createStyledLabel(String text, int alignment) {
        JLabel label = new JLabel(text, alignment);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        return label;
    }

    public void setNavigationCallback(Consumer<String> callback) {
        this.navigationCallback = callback;
    }

    public void startLevel(int levelNumber) {
        stopTimer();
        level = LevelFactory.createLevel(levelNumber);
        timeRemaining = Level.TIMER_SECONDS;
        gameOver = false;
        playerSurvived = false;
        messageLabel.setVisible(false);
        endButtonsPanel.setVisible(false);
        endButtonsPanel.removeAll();

        updateLabels();
        startTimer();
        repaint();
    }

    private void startTimer() {
        countdownTimer = new Timer(1000, e -> {
            if (!gameOver) {
                timeRemaining--;
                updateLabels();
                if (timeRemaining <= 0) {
                    endGame();
                }
            }
        });
        countdownTimer.start();
    }

    private void stopTimer() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
    }

    private void updateLabels() {
        if (level == null) {
            return;
        }
        Disaster disaster = level.getDisaster();
        levelLabel.setText("Level " + level.getLevelNumber() + " — " + disaster.getName());
        resourceLabel.setText(disaster.getRequiredResource().getDisplayName() + ": "
                + level.getPlayer().getResourceCount() + " / " + level.getRequiredResources());

        timerLabel.setText(timeRemaining + "s");
        if (timeRemaining <= 0) {
            timerLabel.setForeground(Color.RED);
        } else {
            timerLabel.setForeground(Color.WHITE);
        }
    }

    private void endGame() {
        gameOver = true;
        stopTimer();
        playerSurvived = level.hasMetRequirement();

        messageLabel.setText(level.getDisaster().getArrivalMessage());
        messageLabel.setForeground(Color.RED);
        messageLabel.setVisible(true);

        Timer delayTimer = new Timer(1500, e -> showResult());
        delayTimer.setRepeats(false);
        delayTimer.start();
    }

    private void showResult() {
        if (playerSurvived) {
            messageLabel.setText("You Survived!");
            messageLabel.setForeground(new Color(80, 200, 80));
        } else {
            messageLabel.setText("You Die");
            messageLabel.setForeground(Color.RED);
        }

        showEndButtons();
    }

    private void showEndButtons() {
        endButtonsPanel.removeAll();

        JButton retryBtn = createButton("Retry", new Color(200, 150, 50));
        retryBtn.addActionListener(e -> {
            if (navigationCallback != null) {
                navigationCallback.accept("retry:" + level.getLevelNumber());
            }
        });

        JButton menuBtn = createButton("Main Menu", new Color(100, 100, 120));
        menuBtn.addActionListener(e -> {
            stopTimer();
            if (navigationCallback != null) {
                navigationCallback.accept("menu");
            }
        });

        JButton nextBtn = createButton("Next Level", new Color(50, 150, 80));
        nextBtn.addActionListener(e -> {
            if (playerSurvived && navigationCallback != null) {
                navigationCallback.accept("next:" + level.getLevelNumber());
            }
        });
        if (!playerSurvived) {
            nextBtn.setEnabled(false);
            nextBtn.setBackground(new Color(60, 60, 60));
        }

        endButtonsPanel.add(retryBtn);
        endButtonsPanel.add(menuBtn);
        endButtonsPanel.add(nextBtn);
        endButtonsPanel.setVisible(true);
        revalidate();
        repaint();
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public boolean isPlayerSurvived() {
        return playerSurvived;
    }

    public int getCurrentLevelNumber() {
        return level != null ? level.getLevelNumber() : 0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (level == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Disaster disaster = level.getDisaster();
        GameMap map = level.getGameMap();
        Player player = level.getPlayer();

        int mapPixelSize = GameMap.GRID_SIZE * CELL_SIZE;
        int offsetX = (getWidth() - mapPixelSize) / 2;
        int offsetY = (getHeight() - mapPixelSize) / 2 + 10;

        for (int x = 0; x < GameMap.GRID_SIZE; x++) {
            for (int y = 0; y < GameMap.GRID_SIZE; y++) {
                int px = offsetX + x * CELL_SIZE;
                int py = offsetY + y * CELL_SIZE;

                Color base = disaster.getMapColor();
                if ((x + y) % 2 == 0) {
                    base = disaster.getAccentColor();
                }
                g2.setColor(base);
                g2.fillRect(px, py, CELL_SIZE, CELL_SIZE);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.drawRect(px, py, CELL_SIZE, CELL_SIZE);
            }
        }

        for (ResourceNode resource : map.getResources()) {
            drawResource(g2, offsetX, offsetY, resource, disaster);
        }

        for (Bandit bandit : map.getBandits()) {
            drawBandit(g2, offsetX, offsetY, bandit);
        }

        drawPlayer(g2, offsetX, offsetY, player.getPosition());
    }

    private void drawResource(Graphics2D g2, int offsetX, int offsetY, ResourceNode resource, Disaster disaster) {
        int px = offsetX + resource.getPosition().getX() * CELL_SIZE;
        int py = offsetY + resource.getPosition().getY() * CELL_SIZE;

        g2.setColor(new Color(50, 200, 100));
        g2.fillOval(px + 10, py + 10, CELL_SIZE - 20, CELL_SIZE - 20);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 11));
        String label = resource.getType().getDisplayName().substring(0, 1);
        g2.drawString(label, px + CELL_SIZE / 2 - 4, py + CELL_SIZE / 2 + 4);
    }

    private void drawBandit(Graphics2D g2, int offsetX, int offsetY, Bandit bandit) {
        int px = offsetX + bandit.getPosition().getX() * CELL_SIZE;
        int py = offsetY + bandit.getPosition().getY() * CELL_SIZE;

        g2.setColor(new Color(180, 50, 50));
        g2.fillRect(px + 8, py + 8, CELL_SIZE - 16, CELL_SIZE - 16);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 10));
        g2.drawString("B", px + CELL_SIZE / 2 - 4, py + CELL_SIZE / 2 + 4);
    }

    private void drawPlayer(Graphics2D g2, int offsetX, int offsetY, Position pos) {
        int px = offsetX + pos.getX() * CELL_SIZE;
        int py = offsetY + pos.getY() * CELL_SIZE;

        g2.setColor(new Color(255, 220, 50));
        int[] xPoints = {px + CELL_SIZE / 2, px + CELL_SIZE - 10, px + 10};
        int[] yPoints = {py + 10, py + CELL_SIZE - 10, py + CELL_SIZE - 10};
        g2.fillPolygon(xPoints, yPoints, 3);
        g2.setColor(Color.BLACK);
        g2.drawPolygon(xPoints, yPoints, 3);
    }

    private void movePlayer(int dx, int dy) {
        if (!acceptingInput || gameOver || level == null) {
            return;
        }

        Position current = level.getPlayer().getPosition();
        int newX = current.getX() + dx;
        int newY = current.getY() + dy;

        if (newX < 0 || newX >= GameMap.GRID_SIZE || newY < 0 || newY >= GameMap.GRID_SIZE) {
            return;
        }

        Position newPos = new Position(newX, newY);
        level.getPlayer().setPosition(newPos);

        GameMap map = level.getGameMap();
        ResourceNode resource = map.getResourceAt(newPos);
        if (resource != null) {
            level.getPlayer().addResource(1);
            map.removeResource(resource);
        }

        Bandit bandit = map.getBanditAt(newPos);
        if (bandit != null) {
            level.getPlayer().loseResource(1);
            map.removeBandit(bandit);
        }

        updateLabels();
        repaint();
    }

    public void cleanup() {
        stopTimer();
        acceptingInput = false;
    }
}
