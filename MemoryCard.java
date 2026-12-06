import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
public class MemoryCard extends JButton {
    private int index;       
    private String symbol;    
    private boolean matched = false;

    public MemoryCard(int index, String symbol) {
        this.index = index;
        this.symbol = symbol;
        setFont(new Font("Arial", Font.BOLD, 26));
        setOpaque(true);
        setFocusPainted(false);
        hideFace();
    }

    
    public void showFace() {
        setText(symbol);
        setBackground(new Color(255, 235, 150));
        setForeground(Color.BLACK);
    }

    
    public void hideFace() {
        setText("?");
        setBackground(new Color(40, 70, 140));
        setForeground(Color.WHITE);
    }


    public void setMatched() {
        matched = true;
        showFace();
        setBackground(new Color(120, 200, 120));
    }

    public boolean isMatched() { return matched; }
    public int getIndex()      { return index; }
}