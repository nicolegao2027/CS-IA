package survival.ui;

import survival.manager.ProgressData;
import survival.model.Disaster;
import survival.model.LevelFactory;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public class LevelSelectPanel extends JPanel {
    private final ProgressData progressData;
    private final IntConsumer levelSelectCallback;
    private final Consumer<String> navigationCallback;

    public LevelSelectPanel(ProgressData progressData, IntConsumer levelSelectCallback,
                            Consumer<String> navigationCallback) {
        this.progressData = progressData;
        this.levelSelectCallback = levelSelectCallback;
        this.navigationCallback = navigationCallback;

        setLayout(new BorderLayout());
        setBackground(new Color(25, 30, 45));
        buildUI();
    }

    public void refresh() {
        removeAll();
        buildUI();
        revalidate();
        repaint();
    }

    private void buildUI() {
        JLabel title = new JLabel("Select Level", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel levelsPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        levelsPanel.setOpaque(false);
        levelsPanel.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));

        for (int i = 1; i <= LevelFactory.TOTAL_LEVELS; i++) {
            levelsPanel.add(createLevelButton(i));
        }

        add(levelsPanel, BorderLayout.CENTER);

        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.setBackground(new Color(80, 80, 100));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> navigationCallback.accept("menu"));
        backBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        add(backBtn, BorderLayout.SOUTH);
    }

    private JButton createLevelButton(int levelNumber) {
        boolean unlocked = progressData.isLevelUnlocked(levelNumber);
        Disaster disaster = LevelFactory.getDisasterForLevel(levelNumber);

        String status = unlocked ? "Available" : "Locked";
        String text = "Level " + levelNumber + " — " + disaster.getName() + " (" + status + ")";

        JButton btn = new JButton(text);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);

        if (unlocked) {
            btn.setBackground(disaster.getMapColor());
            btn.setForeground(Color.BLACK);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            int level = levelNumber;
            btn.addActionListener(e -> levelSelectCallback.accept(level));
        } else {
            btn.setBackground(new Color(50, 50, 55));
            btn.setForeground(new Color(100, 100, 100));
            btn.setEnabled(false);
        }

        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        return btn;
    }
}
