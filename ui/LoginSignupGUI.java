package ui;

import javax.swing.*;
import java.awt.event.*;
import services.Main;

public class LoginSignupGUI {
    private JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, signupButton;

    public LoginSignupGUI() {
        // Setup JFrame
        frame = new JFrame("Login/Signup");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Username field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 50, 100, 25);
        usernameField = new JTextField();
        usernameField.setBounds(150, 50, 150, 25);

        // Password field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 100, 100, 25);
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 100, 150, 25);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(50, 150, 100, 25);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Handle login action
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                
                // Call the Main class to validate login
                Main.handleLogin(username, password);
                frame.dispose(); // Close the login window
            }
        });

        // Signup Button
        signupButton = new JButton("Signup");
        signupButton.setBounds(200, 150, 100, 25);
        signupButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Handle signup action
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                String role = JOptionPane.showInputDialog(frame, "Enter role (admin/user):");
                // Perform signup logic
                Main.signup(username, password, role);
            }
        });

        // Add components to the frame
        frame.add(usernameLabel);
        frame.add(usernameField);
        frame.add(passwordLabel);
        frame.add(passwordField);
        frame.add(loginButton);
        frame.add(signupButton);

        // Set frame visible
        frame.setVisible(true);
    }
}
