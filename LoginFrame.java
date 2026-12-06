 import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
public class LoginFrame extends JFrame {
    private JTextField usernameField = new JTextField();
    private JPasswordField passwordField = new JPasswordField();

    public LoginFrame() {
        setTitle("Memory Thief - Login");
        setSize(350, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  

        JPanel panel = new JPanel(new GridLayout(6, 1, 5, 5));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JLabel title = new JLabel("MEMORY THIEF", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        JButton exitButton = new JButton("Exit");

        panel.add(title);
        panel.add(usernameField);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(registerButton);
        panel.add(exitButton);
        add(panel);

        usernameField.setToolTipText("Username");
        passwordField.setToolTipText("Password");
        loginButton.addActionListener(e -> doLogin());
        registerButton.addActionListener(e -> doRegister());
        exitButton.addActionListener(e -> System.exit(0));
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        Player player = FileManager.loginUser(username, password);
        if (player == null) {
            JOptionPane.showMessageDialog(this, "Wrong username or password.");
        } else {
            new MenuFrame(player).setVisible(true);
            dispose();  
        }
    }

    private void doRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty() || username.contains(",") || password.contains(",")) {
            JOptionPane.showMessageDialog(this, "Username and password cannot be empty or contain a comma.");
            return;
        }
        if (FileManager.registerUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Registration successful! Now click Login.");
        } else {
            JOptionPane.showMessageDialog(this, "This username is already taken.");
        }
    }
}

