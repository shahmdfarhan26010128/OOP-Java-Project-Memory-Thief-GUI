import java.awt.*;
import javax.swing.*;

public class MenuFrame extends JFrame {
    Player player;
    public MenuFrame(Player player) {
        this.player = player;
        setTitle("Memory Thief - Menu");
        setSize(300, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 5, 5));

        JButton easyButton = new JButton("Play Easy (4x4)");
        JButton hardButton = new JButton("Play Hard (6x6)");
        JButton leaderButton = new JButton("Leaderboard");
        JButton backButton = new JButton("Back (Logout)");

        add(new JLabel("Welcome, " + player.getUsername(), SwingConstants.CENTER));
        add(new JLabel("Best score: " + player.getBestScore(), SwingConstants.CENTER));
        add(easyButton);
        add(hardButton);
        add(leaderButton);
        add(backButton);

        easyButton.addActionListener(e -> startGame(4));
        hardButton.addActionListener(e -> startGame(6));
        leaderButton.addActionListener(e -> JOptionPane.showMessageDialog(this, FileManager.getLeaderboardText()));
        backButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    void startGame(int size) {
        new GameFrame(player, size).setVisible(true);
        dispose();
    }
}

