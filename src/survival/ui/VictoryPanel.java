package survival.ui;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class VictoryPanel extends JPanel {
    public VictoryPanel(Consumer<String> navigationCallback) {
        setLayout(new GridBagLayout());
        setBackground(new Color(20, 50, 35));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        JLabel trophy = new JLabel("🏆");
        trophy.setFont(new Font("SansSerif", Font.PLAIN, 72));
        gbc.gridy = 0;
        add(trophy, gbc);

        JLabel title = new JLabel("VICTORY!");
        title.setFont(new Font("SansSerif", Font.BOLD, 42));
        title.setForeground(new Color(255, 220, 80));
        gbc.gridy = 1;
        add(title, gbc);

        JLabel message = new JLabel("You survived all 5 disasters!");
        message.setFont(new Font("SansSerif", Font.PLAIN, 18));
        message.setForeground(new Color(180, 220, 180));
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 30, 0);
        add(message, gbc);

        JButton menuBtn = new JButton("Main Menu");
        menuBtn.setPreferredSize(new Dimension(200, 45));
        menuBtn.setBackground(new Color(60, 140, 90));
        menuBtn.setForeground(Color.WHITE);
        menuBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        menuBtn.setFocusPainted(false);
        menuBtn.addActionListener(e -> navigationCallback.accept("menu"));
        gbc.gridy = 3;
        gbc.insets = new Insets(8, 0, 8, 0);
        add(menuBtn, gbc);
    }
}
