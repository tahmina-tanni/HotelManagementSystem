import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addCustomer extends JFrame implements ActionListener {
    private JLabel imgLabel, addCustomerLabel, nameLabel, mobilLabel, addressLabel, genderLabel, idLabel, roomLabel;
    private ImageIcon acImg;
    private JTextField nameTF, mobilTF, addressTF, depoTF, chekTF;
    private JRadioButton maleRadioButton, femaleRadioButton;
    private ButtonGroup genderGroup;
    private JComboBox<String> idComboBox, roomComboBox;
    private JButton addButton, cancelButton;
    private JPanel panel;
    private Font myFont, myFont2;
    private Rooms rr;

    public addCustomer(Rooms rr) {
        super("New Customer Add");
        this.setSize(1080, 585);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.rr = rr;
        
        myFont = new Font("Century", Font.PLAIN, 20);
        myFont2 = new Font("Arial Rounded MT Bold", Font.PLAIN, 25);

        // Create a panel to hold components
        panel = new JPanel();
        panel.setLayout(null);

        // Set up the background image
        acImg = new ImageIcon("customer.jpg");
        imgLabel = new JLabel(acImg);
        imgLabel.setBounds(0, 0, 1080, 585);
        panel.add(imgLabel);

        // Header label
        addCustomerLabel = new JLabel("NEW CUSTOMER ADD");
        addCustomerLabel.setBounds(380, 30, 600, 100);
        addCustomerLabel.setFont(myFont2);
        addCustomerLabel.setForeground(Color.BLACK);
        imgLabel.add(addCustomerLabel);

        // Name label and text field
        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(160, 150, 150, 30);
        nameLabel.setFont(myFont);
        nameLabel.setForeground(Color.BLACK);
        imgLabel.add(nameLabel);

        nameTF = new JTextField();
        nameTF.setBounds(160, 180, 200, 30);
        nameTF.setFont(myFont);
        imgLabel.add(nameTF);

        // Mobile label and text field
        mobilLabel = new JLabel("Mobile:");
        mobilLabel.setBounds(160, 220, 150, 30);
        mobilLabel.setFont(myFont);
        mobilLabel.setForeground(Color.BLACK);
        imgLabel.add(mobilLabel);

        mobilTF = new JTextField();
        mobilTF.setBounds(160, 250, 200, 30);
        mobilTF.setFont(myFont);
        imgLabel.add(mobilTF);

        // Address (Country) label and text field
        addressLabel = new JLabel("Country:");
        addressLabel.setBounds(160, 290, 150, 30);
        addressLabel.setFont(myFont);
        addressLabel.setForeground(Color.BLACK);
        imgLabel.add(addressLabel);

        addressTF = new JTextField();
        addressTF.setBounds(160, 320, 200, 30);
        addressTF.setFont(myFont);
        imgLabel.add(addressTF);

        // Gender label and radio buttons
        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(160, 360, 150, 30);
        genderLabel.setFont(myFont);
        genderLabel.setForeground(Color.BLACK);
        imgLabel.add(genderLabel);

        maleRadioButton = new JRadioButton("Male");
        maleRadioButton.setBounds(160, 390, 100, 30);
        maleRadioButton.setFont(myFont);
        maleRadioButton.setOpaque(false);
        maleRadioButton.setForeground(Color.BLACK);
        imgLabel.add(maleRadioButton);

        femaleRadioButton = new JRadioButton("Female");
        femaleRadioButton.setBounds(260, 390, 100, 30);
        femaleRadioButton.setFont(myFont);
        femaleRadioButton.setOpaque(false);
        femaleRadioButton.setForeground(Color.BLACK);
        imgLabel.add(femaleRadioButton);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadioButton);
        genderGroup.add(femaleRadioButton);

        // ID label and combo box
        idLabel = new JLabel("ID:");
        idLabel.setBounds(550, 150, 150, 30);
        idLabel.setFont(myFont);
        idLabel.setForeground(Color.BLACK);
        imgLabel.add(idLabel);

        String[] idOptions = {"National ID Card", "Passport"};
        idComboBox = new JComboBox<>(idOptions);
        idComboBox.setBounds(550, 180, 200, 30);
        idComboBox.setFont(myFont);
        imgLabel.add(idComboBox);

        // Room Number label and combo box (populated from available rooms)
        roomLabel = new JLabel("Room Number:");
        roomLabel.setBounds(550, 220, 150, 30);
        roomLabel.setFont(myFont);
        roomLabel.setForeground(Color.BLACK);
        imgLabel.add(roomLabel);

        String[] roomNumbers = rr.getAvailableRoomNumbers();
        roomComboBox = new JComboBox<>(roomNumbers);
        roomComboBox.setBounds(550, 250, 200, 30);
        roomComboBox.setFont(myFont);
        imgLabel.add(roomComboBox);

        // Deposit label and text field
        JLabel depositLabel = new JLabel("Deposit:");
        depositLabel.setBounds(550, 290, 150, 30);
        depositLabel.setFont(myFont);
        depositLabel.setForeground(Color.BLACK);
        imgLabel.add(depositLabel);

        depoTF = new JTextField();
        depoTF.setBounds(550, 320, 200, 30);
        depoTF.setFont(myFont);
        imgLabel.add(depoTF);

        // Check-In Time label and text field
        JLabel checkInLabel = new JLabel("Check-In Time:");
        checkInLabel.setBounds(550, 360, 200, 30);
        checkInLabel.setFont(myFont);
        checkInLabel.setForeground(Color.BLACK);
        imgLabel.add(checkInLabel);

        chekTF = new JTextField();
        chekTF.setBounds(550, 390, 200, 30);
        chekTF.setFont(myFont);
        imgLabel.add(chekTF);

        // Add Customer button
        addButton = new JButton("Add Customer");
        addButton.setBounds(600, 470, 160, 35);
        addButton.setFont(myFont);
        addButton.setBackground(Color.GREEN);
        addButton.setForeground(Color.BLACK);
        addButton.addActionListener(this);
        imgLabel.add(addButton);

        // Back button
        cancelButton = new JButton("Back");
        cancelButton.setBounds(800, 470, 160, 35);
        cancelButton.setFont(myFont);
        cancelButton.setBackground(Color.RED);
        cancelButton.setForeground(Color.BLACK);
        cancelButton.addActionListener(this);
        imgLabel.add(cancelButton);

        this.add(panel);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String roomNumber = (String) roomComboBox.getSelectedItem();
            Room room = rr.getRoomByNumber(roomNumber);
            double deposit = Double.parseDouble(depoTF.getText());
            
            // Verify room exists and that the customer has paid the full room price.
            if (room != null && deposit == room.getPrice()) {
                // Update room status: set availability to "Unavailable" and status to "Occupied"
                rr.updateRoomStatus(roomNumber, "Occupied", chekTF.getText());
                
                // Add the customer to the static customer info table
                CustomerInfoFrame.addCustomer(
                    nameTF.getText(),
                    mobilTF.getText(),
                    maleRadioButton.isSelected() ? "Male" : "Female",
                    deposit,
                    room
                );
                
                JOptionPane.showMessageDialog(this, "Customer Added");
                new CustomerInfoFrame(rr).setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Please pay full price", "Payment Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == cancelButton) {
            new Reception(rr).setVisible(true);
            this.dispose();
        }
    }
}
