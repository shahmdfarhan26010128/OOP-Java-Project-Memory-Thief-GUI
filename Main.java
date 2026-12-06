import javax.swing.*;
public class Main {
    public static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        new LoginFrame().setVisible(true);
    }
}
