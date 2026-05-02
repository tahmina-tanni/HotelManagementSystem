import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerInfoFrame extends JFrame implements ActionListener {
    // Initialize the table model statically so it's available before any frame is created.
    private static DefaultTableModel model;
    private static int serialNumber = 1;
    private JTable table;
    private JButton backButton;
    private JLabel backgroundLabel;
    private Rooms rr;

    static {
        String[] columns = {"Serial", "Name", "Gender", "Rate", "Phone Number"};
        model = new DefaultTableModel(columns, 0);
    }

    public CustomerInfoFrame(Rooms rr) {
        this.rr = rr;
        setTitle("Customer Information");
        setSize(1080, 585);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load background image and apply a smooth scale
        ImageIcon bgImage = new ImageIcon("reception.jpg");
        Image img = bgImage.getImage();
        Image scaledImg = img.getScaledInstance(1080, 585, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);
        backgroundLabel = new JLabel(scaledIcon);
        backgroundLabel.setBounds(0, 0, 1080, 585);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);
        panel.setBackground(new Color(0, 0, 0, 100));

        // Create the table using the static model (do not reinitialize it here)
        table = new JTable(model);
        table.setForeground(Color.BLACK);
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(30);
        table.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 50, 980, 400);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        panel.add(scrollPane);

        // Add Back Button
        backButton = new JButton("Back");
        backButton.setBounds(900, 470, 120, 30);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(new Color(255, 0, 0, 200));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);
        panel.add(backButton);

        // Add the panel to the background label
        backgroundLabel.setLayout(null);
        panel.setBounds(0, 0, 1080, 585);
        backgroundLabel.add(panel);

        // Add the background label to the frame
        add(backgroundLabel);

        setVisible(true);
    }

    /**
     * Adds a customer to the table if the deposit matches the room's price.
     *
     * @param name    The customer's name.
     * @param phone   The customer's phone number.
     * @param gender  The customer's gender.
     * @param deposit The deposit paid.
     * @param room    The room being booked.
     */
    public static void addCustomer(String name, String phone, String gender, double deposit, Room room) {
        if (room.getPrice() != deposit) {
            JOptionPane.showMessageDialog(null, "Please pay full price!");
        } else {
            // Add the new row to the table on the EDT.
            SwingUtilities.invokeLater(() ->
                model.addRow(new Object[]{serialNumber++, name, gender, deposit, phone})
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            new Reception(rr).setVisible(true);
            this.setVisible(false);
        }
    }
}
