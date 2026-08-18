package survival.ui;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class MainMenuPanel extends JPanel {
    public MainMenuPanel(Consumer<String> navigationCallback) {
        setLayout(new GridBagLayout());
        setBackground(new Color(25, 30, 45));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        JLabel title = new JLabel("SURVIVAL");
        title.setFont(new Font("SansSerif", Font.BOLD, 48));
        title.setForeground(new Color(255, 200, 80));
        gbc.gridy = 0;
        add(title, gbc);

        JLabel subtitle = new JLabel("Gather resources before disaster strikes");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setForeground(new Color(180, 180, 200));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        add(subtitle, gbc);

        gbc.insets = new Insets(8, 0, 8, 0);

        addMenuButton("Play", new Color(60, 140, 90), () -> navigationCallback.accept("play"), gbc, 2);
        addMenuButton("Levels", new Color(70, 100, 160), () -> navigationCallback.accept("levels"), gbc, 3);
        addMenuButton("Reset Progress", new Color(160, 70, 70), () -> navigationCallback.accept("reset"), gbc, 4);
    }

    private void addMenuButton(String text, Color bg, Runnable action, GridBagConstraints gbc, int row) {
        gbc.gridy = row;
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(220, 45));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> action.run());
        add(btn, gbc);
    }
}
