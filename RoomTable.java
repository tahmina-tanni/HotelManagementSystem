import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RoomTable extends JFrame implements ActionListener {
    private JTable table;
    private DefaultTableModel model;
    private JButton backButton;
    private JLabel backgroundLabel;
    private Rooms rr;

    public RoomTable(Rooms rr) {
        this.rr = rr;
        setTitle("Room Table");
        setSize(1080, 585);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load background image and apply blur
        ImageIcon bgImage = new ImageIcon("emp.jpg");
        Image img = bgImage.getImage();
        Image blurredImg = img.getScaledInstance(1080, 585, Image.SCALE_SMOOTH);
        ImageIcon blurredIcon = new ImageIcon(blurredImg);
        backgroundLabel = new JLabel(blurredIcon);
        backgroundLabel.setBounds(0, 0, 1080, 585);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);
        panel.setBackground(new Color(0, 0, 0, 100));

        // Initialize the table model
        String[] columns = {"Room Number", "Availability", "Status", "Price", "Bed Type", "Feature"};
        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);
        table.setForeground(Color.BLACK);
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(30);
        table.setBackground(new Color(255, 255, 255, 200));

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

        // Populate table with room data
        for (Room room : rr.getRooms()) {
            String feature = room instanceof SingleBed ? "Lounge Chair" : "Balcony";
            model.addRow(new Object[]{
                    room.getRoomNumber(),
                    room.getAvailability(),
                    room.getStatus(),
                    room.getPrice(),
                    room.getBedType(),
                    feature
            });
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            new Reception(rr).setVisible(true);
            this.setVisible(false);
        }
    }
}
