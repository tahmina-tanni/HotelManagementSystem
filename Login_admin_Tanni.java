import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Login extends JFrame implements ActionListener {
    private JPanel panel;
    private JLabel userLabel, passwordLabel, imgLabel;
    private JTextField userTF;
    private JPasswordField passwordTF;
    private JCheckBox adminCheckBox;
    private JButton lgnBtn, cancelBtn, signUpBtn, forgotBtn, eyeBtn;
    private Rooms rr;

    public Login(Rooms rr) {
        super("Login");
        this.setSize(1080, 585);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        this.rr = rr;

        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Load and draw the background image
                ImageIcon img = new ImageIcon(getClass().getResource("loginp.jpg"));
                g.drawImage(img.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null);

        // Username Label and TextField
        userLabel = new JLabel("Username:");
        userLabel.setBounds(100, 150, 100, 30); // Aligned to the left
        userLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        userLabel.setForeground(Color.WHITE);
        panel.add(userLabel);

        userTF = new JTextField();
        userTF.setBounds(220, 150, 200, 30); // Aligned to the left
        userTF.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(userTF);

        // Password Label and TextField
        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(100, 200, 100, 30); // Aligned to the left
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        passwordLabel.setForeground(Color.WHITE);
        panel.add(passwordLabel);

        passwordTF = new JPasswordField();
        passwordTF.setBounds(220, 200, 200, 30); // Aligned to the left
        passwordTF.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(passwordTF);

        // Eye Button to Show Password
        eyeBtn = new JButton("👁️");
        eyeBtn.setBounds(430, 200, 50, 30); // Aligned to the left
        eyeBtn.setFont(new Font("Arial", Font.PLAIN, 20));
        eyeBtn.addActionListener(this);
        panel.add(eyeBtn);

        // Admin CheckBox
        adminCheckBox = new JCheckBox("Log In as Admin");
        adminCheckBox.setBounds(100, 250, 150, 30); // Aligned to the left
        adminCheckBox.setFont(new Font("Arial", Font.PLAIN, 15));
        adminCheckBox.setForeground(Color.WHITE);
        adminCheckBox.setOpaque(false);
        adminCheckBox.addActionListener(this);
        panel.add(adminCheckBox);

        // Login Button
        lgnBtn = new JButton("Login");
        lgnBtn.setBounds(100, 300, 150, 40); // Aligned to the left
        lgnBtn.setFont(new Font("Arial", Font.BOLD, 20));
        lgnBtn.setBackground(new Color(0, 153, 76)); // Green color
        lgnBtn.setForeground(Color.WHITE);
        lgnBtn.addActionListener(this);
        panel.add(lgnBtn);

        // Cancel Button
        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(270, 300, 150, 40); // Aligned to the left
        cancelBtn.setFont(new Font("Arial", Font.BOLD, 20));
        cancelBtn.setBackground(new Color(204, 0, 0)); // Red color
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.addActionListener(this);
        panel.add(cancelBtn);

        // Sign Up Button
        signUpBtn = new JButton("Sign Up");
        signUpBtn.setBounds(100, 350, 150, 40); // Aligned to the left
        signUpBtn.setFont(new Font("Arial", Font.BOLD, 20));
        signUpBtn.setBackground(new Color(0, 102, 204)); // Blue color
        signUpBtn.setForeground(Color.WHITE);
        signUpBtn.addActionListener(this);
        panel.add(signUpBtn);

        this.add(panel);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == eyeBtn) {
            passwordTF.setEchoChar((char) 0); // Show password
            new Timer(3000, e -> passwordTF.setEchoChar('*')).start(); // Hide after 3 seconds
        } else if (ae.getSource() == adminCheckBox) {
            signUpBtn.setVisible(!adminCheckBox.isSelected()); // Hide/Show Sign Up button
        } else if (ae.getSource() == lgnBtn) {
            String uname = userTF.getText();
            String pass = new String(passwordTF.getPassword());

            if (uname.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username/Password cannot be empty!");
                return;
            }

            if (adminCheckBox.isSelected()) {
                if (uname.equals("Tanni") && pass.equals("1234")) {
                    JOptionPane.showMessageDialog(this, "Admin Login Successful!");
                    new AdminPanel(rr).setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Admin Credentials!");
                }
            } else {
                try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
                    String line;
                    boolean found = false;
                    while ((line = reader.readLine()) != null) {
                        String[] credentials = line.split(",");
                        if (credentials[0].equals(uname) && credentials[1].equals(pass)) {
                            found = true;
                            break;
                        }
                    }
                    if (found) {
                        JOptionPane.showMessageDialog(this, "Login Successful!");
                        new Reception(rr).setVisible(true);
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid Credentials!");
                    }
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Error reading user data!");
                }
            }
        } else if (ae.getSource() == cancelBtn) {
            new Go(rr).setVisible(true);
            this.dispose();
        } else if (ae.getSource() == signUpBtn) {
            new SignUp(rr).setVisible(true);
            this.dispose();
        }
    }
}