import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Go extends JFrame implements MouseListener, ActionListener {
    private JPanel panel;
    private JLabel logoLabel, gifLabel;
    private JButton enterBtn, exitBtn;
    private Rooms rr;

    public Go(Rooms rr) {
        super("BIG BANG");
        this.setSize(1080, 585);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        this.rr = rr;

        // Use a layered pane to manage layers
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1080, 585));

        // Load and set GIF background
        ImageIcon gifIcon = new ImageIcon("Opening.gif"); // Ensure the GIF is in the same directory
        gifLabel = new JLabel(gifIcon);
        gifLabel.setBounds(0, 0, 1080, 585);
        layeredPane.add(gifLabel, Integer.valueOf(0)); // Background layer

        // Main panel for buttons and logo (transparent)
        panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false); // Make the panel transparent
        panel.setBounds(0, 0, 1080, 585);
        layeredPane.add(panel, Integer.valueOf(1)); // Foreground layer

        // Logo (R.BLUE) in the upper-left corner
        logoLabel = new JLabel("R.BLUE");
        logoLabel.setBounds(20, 20, 200, 40);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setForeground(Color.GRAY); // Gray color
        panel.add(logoLabel);

        // Enter Button
        enterBtn = new JButton("Enter the Excellence");
        enterBtn.setBounds(740, 400, 200, 40);
        enterBtn.setFont(new Font("Arial", Font.BOLD, 16));
        enterBtn.setBackground(Color.WHITE); // White color
        enterBtn.setForeground(Color.BLACK);
        enterBtn.addMouseListener(this);
        enterBtn.addActionListener(this);
        enterBtn.setOpaque(true);
        panel.add(enterBtn);

        // Exit Button
        exitBtn = new JButton("No, Thanks!");
        exitBtn.setBounds(740, 450, 200, 40);
        exitBtn.setFont(new Font("Arial", Font.BOLD, 16));
        exitBtn.setBackground(Color.WHITE); // White color
        exitBtn.setForeground(Color.BLACK);
        exitBtn.addMouseListener(this);
        exitBtn.addActionListener(this);
        exitBtn.setOpaque(true);
        panel.add(exitBtn);

        this.setContentPane(layeredPane);
        this.setVisible(true);
    }

    public void mouseClicked(MouseEvent me) {}
    public void mousePressed(MouseEvent me) {}
    public void mouseReleased(MouseEvent me) {}

    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == enterBtn) {
            enterBtn.setBackground(new Color(200, 200, 200)); // Light gray on hover
        } else if (me.getSource() == exitBtn) {
            exitBtn.setBackground(new Color(200, 200, 200)); // Light gray on hover
        }
    }

    public void mouseExited(MouseEvent me) {
        if (me.getSource() == enterBtn) {
            enterBtn.setBackground(Color.WHITE); // Back to white
        } else if (me.getSource() == exitBtn) {
            exitBtn.setBackground(Color.WHITE); // Back to white
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == enterBtn) {
            Login logIn = new Login(rr);
            logIn.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == exitBtn) {
            System.exit(0);
        }
    }
}