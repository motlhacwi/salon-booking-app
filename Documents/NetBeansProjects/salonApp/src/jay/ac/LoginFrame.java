
package jay.ac;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class LoginFrame extends JFrame{
      private JTextField usernameField;
    private JPasswordField passwordField;
    private static final String USER_FILE = System.getProperty("user.home") + "/users.ser";
    private Map<String, String> userMap;

    public LoginFrame() {
        userMap = loadUsers();
        setTitle("Login or Register");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        java.net.URL iconURL = getClass().getResource("/jay/ac/images/salonlogo.png");
        if (iconURL != null) {
            ImageIcon icon = new ImageIcon(iconURL);
            setIconImage(icon.getImage());
        } else {
            System.err.println("Icon image not found! Check your resource path.");
        }
        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        loginButton.setBackground(Color.GREEN);
        registerButton.setBackground(Color.LIGHT_GRAY);

        loginButton.addActionListener(e -> handleLogin());
        registerButton.addActionListener(e -> handleRegister());

        panel.add(loginButton);
        panel.add(registerButton);

        add(panel);
        setVisible(true);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (userMap.containsKey(username) && userMap.get(username).equals(password)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            dispose();  // Close login window
            new BookingAppGui().setVisible(true);  // Launch main booking system
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.");
        }
    }

    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Both fields are required.");
            return;
        }

        if (userMap.containsKey(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists.");
        } else {
            userMap.put(username, password);
            saveUsers();
            JOptionPane.showMessageDialog(this, "User registered successfully.");
        }
    }

    private Map<String, String> loadUsers() {
        File file = new File(USER_FILE);
        if (!file.exists()) return new HashMap<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Map<String, String>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    private void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_FILE))) {
            oos.writeObject(userMap);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
