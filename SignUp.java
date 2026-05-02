import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class SignUp extends JFrame implements ActionListener {
    private JPanel panel;
    private JLabel titleLabel, usernameLabel, passwordLabel, confirmPasswordLabel, imgLabel;
    private JTextField usernameTF;
    private JPasswordField passwordTF, confirmPasswordTF;
    private JButton signUpBtn, backBtn;
    private Rooms rr;

    public SignUp(Rooms rr) {
        super("Sign Up");
        this.setSize(1080, 585); // Set window size to match other panels
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        this.rr = rr;

        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Load and draw the background image
                ImageIcon img = new ImageIcon(getClass().getResource("SignUp.jpg"));
                g.drawImage(img.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null); // Use absolute positioning

        // Title Label
        titleLabel = new JLabel("Sign Up");
        titleLabel.setBounds(450, 50, 200, 40);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE); // Set text color to white for visibility
        panel.add(titleLabel);

        // Username Label and TextField
        usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(400, 150, 100, 30);
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        usernameLabel.setForeground(Color.WHITE);
        panel.add(usernameLabel);

        usernameTF = new JTextField();
        usernameTF.setBounds(520, 150, 200, 30);
        usernameTF.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(usernameTF);

        // Password Label and TextField
        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(400, 200, 100, 30);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        passwordLabel.setForeground(Color.WHITE);
        panel.add(passwordLabel);

        passwordTF = new JPasswordField();
        passwordTF.setBounds(520, 200, 200, 30);
        passwordTF.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(passwordTF);

        // Confirm Password Label and TextField
        confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setBounds(350, 250, 150, 30);
        confirmPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        confirmPasswordLabel.setForeground(Color.WHITE);
        panel.add(confirmPasswordLabel);

        confirmPasswordTF = new JPasswordField();
        confirmPasswordTF.setBounds(520, 250, 200, 30);
        confirmPasswordTF.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(confirmPasswordTF);

        // Sign Up Button
        signUpBtn = new JButton("Sign Up");
        signUpBtn.setBounds(450, 350, 150, 40);
        signUpBtn.setFont(new Font("Arial", Font.BOLD, 20));
        signUpBtn.setBackground(new Color(0, 153, 76)); // Green color
        signUpBtn.setForeground(Color.WHITE);
        signUpBtn.addActionListener(this);
        panel.add(signUpBtn);

        // Back Button
        backBtn = new JButton("Back");
        backBtn.setBounds(620, 350, 150, 40);
        backBtn.setFont(new Font("Arial", Font.BOLD, 20));
        backBtn.setBackground(new Color(204, 0, 0)); // Red color
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        panel.add(backBtn);

        this.add(panel);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == signUpBtn) {
            String username = usernameTF.getText();
            String password = new String(passwordTF.getPassword());
            String confirmPassword = new String(confirmPasswordTF.getPassword());

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match!");
                return;
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true))) {
                writer.write(username + "," + password);
                writer.newLine();
                JOptionPane.showMessageDialog(this, "Sign Up Successful!");
                new Login(rr).setVisible(true);
                this.dispose();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving user data!");
            }
        } else if (ae.getSource() == backBtn) {
            new Login(rr).setVisible(true);
            this.dispose();
        }
    }
}