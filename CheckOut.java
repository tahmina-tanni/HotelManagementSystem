import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CheckOut extends JFrame implements ActionListener {
    private JTextField amountField;
    private JRadioButton cashRadioButton, onlineRadioButton;
    private JButton payButton, backButton;

    public CheckOut() {
        setTitle("Check Out");
        setSize(1080, 585);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Load and blur the background image
        ImageIcon bgImage = new ImageIcon("CheckOut.jpg"); 
        Image img = bgImage.getImage();
        Image blurredImg = img.getScaledInstance(1080, 585, Image.SCALE_SMOOTH); 
        ImageIcon blurredIcon = new ImageIcon(blurredImg);
        JLabel backgroundLabel = new JLabel(blurredIcon);
        backgroundLabel.setBounds(0, 0, 1080, 585);
        add(backgroundLabel);

        // Semi-transparent panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(300, 100, 480, 320); // Increased height for better spacing
        panel.setBackground(new Color(0, 0, 0, 180)); // Dark semi-transparent effect

        // Amount Label
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(50, 30, 100, 30);
        amountLabel.setFont(new Font("Arial", Font.BOLD, 18));
        amountLabel.setForeground(Color.WHITE);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(180, 30, 200, 30);
        amountField.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(amountField);

        // Payment Method Label (Shifted left for visibility)
        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setBounds(50, 80, 150, 30); // Shifted left for better positioning
        paymentLabel.setFont(new Font("Arial", Font.BOLD, 18));
        paymentLabel.setForeground(Color.WHITE);
        panel.add(paymentLabel);

        // Payment options (Moved down slightly to avoid overlap)
        cashRadioButton = new JRadioButton("Cash");
        cashRadioButton.setBounds(210, 80, 100, 30); 
        cashRadioButton.setFont(new Font("Arial", Font.PLAIN, 16));
        cashRadioButton.setOpaque(false); // Fully transparent background
        cashRadioButton.setForeground(Color.WHITE);
        panel.add(cashRadioButton);

        onlineRadioButton = new JRadioButton("Pay Online");
        onlineRadioButton.setBounds(310, 80, 120, 30);
        onlineRadioButton.setFont(new Font("Arial", Font.PLAIN, 16));
        onlineRadioButton.setOpaque(false); // Fully transparent background
        onlineRadioButton.setForeground(Color.WHITE);
        panel.add(onlineRadioButton);

        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cashRadioButton);
        paymentGroup.add(onlineRadioButton);

        // Pay Button (Moved further down)
        payButton = new JButton("Pay");
        payButton.setBounds(120, 180, 100, 35); // Increased spacing to avoid overlap
        payButton.setFont(new Font("Arial", Font.BOLD, 16));
        payButton.setBackground(Color.GREEN);
        payButton.setForeground(Color.BLACK);
        payButton.addActionListener(this);
        panel.add(payButton);

        // Back Button (Also moved down)
        backButton = new JButton("Back");
        backButton.setBounds(250, 180, 100, 35); // Increased spacing
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(Color.RED);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);
        panel.add(backButton);

        // Add panel on top of background
        backgroundLabel.setLayout(null);
        backgroundLabel.add(panel);
        
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == payButton) {
            String amount = amountField.getText();
            if (amount.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the amount.");
                return;
            }

            String paymentMethod = cashRadioButton.isSelected() ? "Cash" : "Pay Online";
            JOptionPane.showMessageDialog(this, "Payment Received $" + amount + " via " + paymentMethod);

            new Reception(new Rooms()).setVisible(true);
            this.setVisible(false);
        } else if (e.getSource() == backButton) {
            new Reception(new Rooms()).setVisible(true);
            this.setVisible(false);
        }
    }
}
