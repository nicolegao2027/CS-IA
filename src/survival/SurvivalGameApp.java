package survival;

import survival.manager.ProgressData;
import survival.manager.SaveManager;
import survival.model.LevelFactory;
import survival.ui.GamePanel;
import survival.ui.LevelSelectPanel;
import survival.ui.MainMenuPanel;
import survival.ui.VictoryPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class SurvivalGameApp extends JFrame {
    private static final String CARD_MENU = "menu";
    private static final String CARD_LEVELS = "levels";
    private static final String CARD_GAME = "game";
    private static final String CARD_VICTORY = "victory";

    private final CardLayout cardLayout;
    private final JPanel cardPanel;
    private final SaveManager saveManager;
    private ProgressData progressData;
    private GamePanel gamePanel;
    private LevelSelectPanel levelSelectPanel;

    public SurvivalGameApp() {
        setTitle("Survival — Internal Assessment");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 780);
        setMinimumSize(new Dimension(640, 700));
        setLocationRelativeTo(null);

        saveManager = new SaveManager();
        progressData = saveManager.loadProgress();

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(new MainMenuPanel(this::handleNavigation), CARD_MENU);
        levelSelectPanel = new LevelSelectPanel(progressData, this::startLevel, this::handleNavigation);
        cardPanel.add(levelSelectPanel, CARD_LEVELS);

        gamePanel = new GamePanel();
        gamePanel.setNavigationCallback(this::handleGameNavigation);
        cardPanel.add(gamePanel, CARD_GAME);

        cardPanel.add(new VictoryPanel(this::handleNavigation), CARD_VICTORY);

        add(cardPanel);
        showScreen(CARD_MENU);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                gamePanel.cleanup();
            }
        });
    }

    private void handleNavigation(String action) {
        switch (action) {
            case "play" -> startLevel(getPlayableLevel());
            case "levels" -> {
                levelSelectPanel.refresh();
                showScreen(CARD_LEVELS);
            }
            case "reset" -> confirmReset();
            case "menu" -> {
                gamePanel.cleanup();
                showScreen(CARD_MENU);
            }
        }
    }

    private void handleGameNavigation(String action) {
        if (action.startsWith("retry:")) {
            int level = Integer.parseInt(action.substring(6));
            startLevel(level);
        } else if (action.startsWith("next:")) {
            int completedLevel = Integer.parseInt(action.substring(5));
            progressData.unlockLevel(completedLevel);
            saveManager.saveProgress(progressData);

            if (completedLevel >= LevelFactory.TOTAL_LEVELS) {
                showScreen(CARD_VICTORY);
            } else {
                startLevel(completedLevel + 1);
            }
        } else if (action.equals("menu")) {
            if (gamePanel.isPlayerSurvived()) {
                progressData.unlockLevel(gamePanel.getCurrentLevelNumber());
                saveManager.saveProgress(progressData);
            }
            handleNavigation("menu");
        }
    }

    private int getPlayableLevel() {
        if (progressData.hasCompletedAllLevels()) {
            return LevelFactory.TOTAL_LEVELS;
        }
        return Math.min(progressData.getHighestUnlockedLevel(), LevelFactory.TOTAL_LEVELS);
    }

    private void startLevel(int levelNumber) {
        showScreen(CARD_GAME);
        gamePanel.startLevel(levelNumber);
        SwingUtilities.invokeLater(gamePanel::activateInput);
    }

    private void confirmReset() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Reset all progress? You will return to Level 1 and all pass records will be cleared.",
                "Reset Progress",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            progressData.reset();
            saveManager.resetProgress();
            levelSelectPanel.refresh();
            JOptionPane.showMessageDialog(this, "Progress has been reset.", "Reset Complete",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showScreen(String name) {
        cardLayout.show(cardPanel, name);
    }

    public static void launch() {
        SwingUtilities.invokeLater(() -> {
            SurvivalGameApp app = new SurvivalGameApp();
            app.setVisible(true);
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
