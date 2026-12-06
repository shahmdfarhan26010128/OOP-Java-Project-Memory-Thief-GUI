
import java.awt.*;
import javax.swing.*;
public class GameFrame extends JFrame {
    Player player;
    MemoryGame game = new MemoryGame();
    MemoryCard firstCard = null;     
    boolean waiting = false;        
    JLabel movesLabel = new JLabel("Moves: 0", SwingConstants.CENTER);
    JLabel timeLabel = new JLabel("", SwingConstants.CENTER);
    int timeLeft;
    Timer countdown;            

    public GameFrame(Player player, int size) {
        this.player = player;
        game.startGame(size);
        timeLeft = game.getTimeLimit();

        setTitle("Memory Thief - " + size + "x" + size);
        setSize(size * 90 + 40, size * 90 + 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        topPanel.add(movesLabel);
        topPanel.add(timeLabel);
        add(topPanel, BorderLayout.NORTH);

    
        JPanel gridPanel = new JPanel(new GridLayout(size, size, 5, 5));
        for (int i = 0; i < game.getTotalCards(); i++) {
            MemoryCard card = new MemoryCard(i, game.getCard(i));
            card.addActionListener(e -> cardClicked(card));
            gridPanel.add(card);
        }
        add(gridPanel, BorderLayout.CENTER);


        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> {
            countdown.stop();
            backToMenu();
        });
        add(backButton, BorderLayout.SOUTH);

        timeLabel.setText("Time left: " + timeLeft + "s");
        countdown = new Timer(1000, e -> {
            timeLeft--;
            timeLabel.setText("Time left: " + timeLeft + "s");
            if (timeLeft <= 0) {
                countdown.stop();
                JOptionPane.showMessageDialog(this, "Time is up! You lose.");
                backToMenu();
            }
        });
        countdown.start();
    }
    void cardClicked(MemoryCard card) {
        if (waiting || card.isMatched() || card == firstCard) {
            return;
        }
        card.showFace();

        if (firstCard == null) {
            firstCard = card;        
            return;
        }
        MemoryCard secondCard = card;
        boolean match = game.checkMatch(firstCard.getIndex(), secondCard.getIndex());
        movesLabel.setText("Moves: " + game.getMoves());

        if (match) {
            firstCard.setMatched();
            secondCard.setMatched();
            firstCard = null;
            if (game.isGameOver()) {
                gameWon();
            }
        } else {
            
            waiting = true;
            MemoryCard a = firstCard;
            MemoryCard b = secondCard;
            Timer hideTimer = new Timer(800, e -> {
                a.hideFace();
                b.hideFace();
                waiting = false;
            });
            hideTimer.setRepeats(false);
            hideTimer.start();
            firstCard = null;
        }
    }
    void gameWon() {
        countdown.stop();
        int secondsUsed = game.getTimeLimit() - timeLeft;
        int score = game.calculateScore(secondsUsed);
        FileManager.saveScore(player.getUsername(), game.getSize() + "x" + game.getSize(), score);
        if (score > player.getBestScore()) {
            player.setBestScore(score);
        }
        JOptionPane.showMessageDialog(this, "YOU WIN!\nMoves: " + game.getMoves() + "\nScore: " + score);
        backToMenu();
    }

    void backToMenu() {
        new MenuFrame(player).setVisible(true);
        dispose();
    }
}