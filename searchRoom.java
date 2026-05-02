import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class searchRoom extends JFrame implements ActionListener {
    private Rooms rr;
    private JTable table;
    private JButton backButton;
    private JLabel backgroundLabel;
    private DefaultTableModel model;

    public searchRoom(Rooms rr) {
        this.rr = rr;
        setTitle("OTHERS");
        setSize(1080, 585);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Load the background image and apply blur
        ImageIcon bgImage = new ImageIcon("Others.jpg"); // Replace with your image file name
        Image img = bgImage.getImage();
        Image blurredImg = img.getScaledInstance(1080, 585, Image.SCALE_SMOOTH);
        ImageIcon blurredIcon = new ImageIcon(blurredImg);
        backgroundLabel = new JLabel(blurredIcon);
        backgroundLabel.setBounds(0, 0, 1080, 585);

        // Create a semi-transparent panel to hold the table and buttons
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);
        panel.setBackground(new Color(0, 0, 0, 100)); // Semi-transparent overlay

        // Initialize the table model
        String[] columns = {"Category", "Item", "Price"};
        model = new DefaultTableModel(columns, 0);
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

        // Add data to table
        addItem("Breakfast", "Scrambled Eggs (2 eggs)", "$10 - $15");
        addItem("Breakfast", "Bacon (3 strips)", "$10 - $15");
        addItem("Breakfast", "Hash Browns", "$10 - $15");
        addItem("Breakfast", "Buttered Toast (2 slices)", "$10 - $15");
        addItem("Breakfast", "Orange Juice (1 glass)", "$10 - $15");
        addItem("Breakfast", "Coffee (1 cup)", "$10 - $15");

        addItem("Lunch", "Grilled Chicken Sandwich", "$12 - $18");
        addItem("Lunch", "Side Caesar Salad", "$12 - $18");
        addItem("Lunch", "Iced Tea (1 glass)", "$12 - $18");

        addItem("Dinner", "Grilled Ribeye Steak (8 oz)", "$25 - $40");
        addItem("Dinner", "Creamy Mashed Potatoes", "$25 - $40");
        addItem("Dinner", "Steamed Vegetables", "$25 - $40");
        addItem("Dinner", "Dinner Roll with Butter", "$25 - $40");
        addItem("Dinner", "Red Wine (1 glass)", "$25 - $40");

        addItem("Service", "Gym", "$5000");
        addItem("Service", "Massage", "$7000");

        // Add Back Button
        backButton = new JButton("Back");
        backButton.setBounds(900, 470, 120, 30);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(new Color(255, 0, 0, 200)); // Semi-transparent red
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

    private void addItem(String category, String item, String price) {
        model.addRow(new Object[]{category, item, price});
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            new Reception(rr).setVisible(true);
            this.setVisible(false);
        }
    }
}
