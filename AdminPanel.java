import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class AdminPanel extends JFrame implements MouseListener, ActionListener {

    // Panels for CardLayout
    JPanel cardPanel, addRoomPanel, addEmployeePanel, logOutPanel, exitPanel, DltPanel;
    // Colors and Fonts
    Color colorMintgreen, colorDeepGreen, colorWhite, colorHotRed, colorLightGreen, colorSoftGreen, colorPinkRed, colorLightBlack, colorPasteGreen, colorBananaGreen, colorMediumPurple, colorLightRed;
    Font myFont, myFont2, myFont3;
    // Components for Add Room Panel
    JLabel addRoomLabel, roomNoLabel, availableLabel, statusLabel, priceLabel, btypeleLabel, feature;
    JTextField roomTF, priceTF;
    JComboBox availableCombo, statusCombo, typeCombo, featureCombo;
    JButton addButton, cancelButton;
    // Components for Side Panel buttons
    JButton addRoomBtn, addEmployeeBtn, dltBtn, logoutBtn, exitBtn;
    // Components for Log Out Panel and Exit Panel
    JLabel logOutText, logOutText2, exitText, exitText2;
    JButton logOutButton, exitButton;
    // Rooms reference
    Rooms rr;
    
    // Components for Add Employee Panel
    // We'll use a JList with a DefaultListModel to show current employees.
    DefaultListModel<String> empListModel;
    JList<String> empList;
    JButton addEmpEntryBtn, deleteEmpEntryBtn;
    JTextField empNameField;  // for entering a new employee name

    // Borders for hover/focus effects
    Border focusBorder, defaultBorder, hoverBorder;

    public AdminPanel(Rooms rr) {
        super("Admin Panel");
        setSize(1080, 585);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        this.rr = rr;

        // Define Colors
        colorHotRed = new Color(238, 62, 56);
        colorLightRed = new Color(255, 188, 180);
        colorMintgreen = new Color(178, 224, 217);
        colorDeepGreen = new Color(44, 76, 59);
        colorWhite = new Color(255, 255, 255);
        colorLightGreen = new Color(181, 240, 160);
        colorSoftGreen = new Color(35, 139, 69);
        colorPinkRed = new Color(209, 25, 62);
        colorLightBlack = new Color(60, 60, 60);
        colorPasteGreen = new Color(165, 250, 180);
        colorBananaGreen = new Color(120, 190, 85);
        colorMediumPurple = new Color(200, 205, 244);
        myFont = new Font("Century", Font.PLAIN, 20);
        myFont2 = new Font("Arial Rounded MT Bold", Font.PLAIN, 22);
        myFont3 = new Font("Arial Rounded MT Bold", Font.BOLD, 24);

        hoverBorder = new LineBorder(Color.RED, 3);
        focusBorder = new LineBorder(Color.GREEN, 3);

        // Create the side panel with buttons
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new GridLayout(6, 1));
        
        // Add Room button
        addRoomBtn = new JButton("Add Room");
        addRoomBtn.setBackground(colorMintgreen);
        addRoomBtn.setOpaque(true);
        addRoomBtn.setFocusPainted(false);
        addRoomBtn.addMouseListener(this);
        addRoomBtn.addActionListener(this);
        defaultBorder = addRoomBtn.getBorder();
        sidePanel.add(addRoomBtn);

        // Add Employee button
        addEmployeeBtn = new JButton("Add Employee");
        addEmployeeBtn.setBackground(Color.LIGHT_GRAY);
        addEmployeeBtn.setOpaque(true);
        addEmployeeBtn.setFocusPainted(false);
        addEmployeeBtn.addMouseListener(this);
        addEmployeeBtn.addActionListener(this);
        sidePanel.add(addEmployeeBtn);

        // Delete Room button
        dltBtn = new JButton("Delete Room");
        dltBtn.setBackground(new Color(238, 62, 56));
        dltBtn.setFocusPainted(false);
        dltBtn.setOpaque(true);
        dltBtn.addMouseListener(this);
        dltBtn.addActionListener(this);
        sidePanel.add(dltBtn);

        // Log Out button
        logoutBtn = new JButton("LOG OUT");
        logoutBtn.setBackground(colorPasteGreen);
        logoutBtn.setFocusPainted(false);
        logoutBtn.addMouseListener(this);
        logoutBtn.addActionListener(this);
        sidePanel.add(logoutBtn);

        // Exit button
        exitBtn = new JButton("EXIT");
        exitBtn.setBackground(colorLightRed);
        exitBtn.setFocusPainted(false);
        exitBtn.setOpaque(true);
        exitBtn.addMouseListener(this);
        exitBtn.addActionListener(this);
        sidePanel.add(exitBtn);

        // Create the card panel with CardLayout
        cardPanel = new JPanel(new CardLayout());

        // ==================== Add Room Panel ====================
        addRoomPanel = new JPanel();
        addRoomPanel.setBackground(colorMintgreen);
        addRoomPanel.setLayout(null);
        addRoomLabel = new JLabel("ADD ROOM");
        addRoomLabel.setBounds(150, 20, 400, 60);
        addRoomLabel.setFont(myFont2);
        addRoomPanel.add(addRoomLabel);

        roomNoLabel = new JLabel("Room Number");
        roomNoLabel.setBounds(60, 80, 250, 60);
        roomNoLabel.setFont(myFont);
        addRoomPanel.add(roomNoLabel);

        roomTF = new JTextField();
        roomTF.setBounds(230, 100, 150, 30);
        roomTF.setFont(myFont2);
        addRoomPanel.add(roomTF);

        availableLabel = new JLabel("Available");
        availableLabel.setBounds(60, 130, 400, 60);
        availableLabel.setFont(myFont);
        addRoomPanel.add(availableLabel);

        String availableOptions[] = {"Available", "Occupied"};
        availableCombo = new JComboBox(availableOptions);
        availableCombo.setBounds(230, 150, 150, 30);
        availableCombo.setBackground(colorWhite);
        availableCombo.setOpaque(true);
        addRoomPanel.add(availableCombo);

        statusLabel = new JLabel("Cleaning Status");
        statusLabel.setBounds(60, 180, 500, 60);
        statusLabel.setFont(myFont);
        addRoomPanel.add(statusLabel);

        String cleanOptions[] = {"Cleaned", "Dirty"};
        statusCombo = new JComboBox(cleanOptions);
        statusCombo.setBounds(230, 200, 150, 30);
        statusCombo.setBackground(colorWhite);
        addRoomPanel.add(statusCombo);

        priceLabel = new JLabel("Price");
        priceLabel.setBounds(60, 230, 250, 60);
        priceLabel.setFont(myFont);
        addRoomPanel.add(priceLabel);

        priceTF = new JTextField();
        priceTF.setBounds(230, 250, 150, 30);
        priceTF.setFont(myFont2);
        addRoomPanel.add(priceTF);

        btypeleLabel = new JLabel("Bed Type");
        btypeleLabel.setBounds(60, 280, 400, 60);
        btypeleLabel.setFont(myFont);
        addRoomPanel.add(btypeleLabel);

        String typeOptions[] = {"Single Bed", "Double Bed"};
        typeCombo = new JComboBox(typeOptions);
        typeCombo.setBounds(230, 300, 150, 30);
        typeCombo.setBackground(colorWhite);
        addRoomPanel.add(typeCombo);

        feature = new JLabel("Balcony/Lounge");
        feature.setBounds(60, 330, 400, 60);
        feature.setFont(myFont);
        addRoomPanel.add(feature);

        String featureOptions[] = {"true", "false"};
        featureCombo = new JComboBox(featureOptions);
        featureCombo.setBounds(230, 350, 150, 30);
        featureCombo.setBackground(colorWhite);
        addRoomPanel.add(featureCombo);

        // Add Room button on Add Room Panel
        addButton = new JButton("Add Room");
        addButton.setBackground(colorHotRed);
        addButton.setBounds(90, 400, 110, 40);
        addButton.addActionListener(this);
        addButton.addMouseListener(this);
        addRoomPanel.add(addButton);

        // Cancel button on Add Room Panel
        cancelButton = new JButton("Cancel Room");
        cancelButton.setBackground(colorHotRed);
        cancelButton.setBounds(270, 400, 110, 40);
        cancelButton.addActionListener(this);
        cancelButton.addMouseListener(this);
        addRoomPanel.add(cancelButton);

        // ==================== Delete Room Panel ====================
        DltPanel = new JPanel();
        DltPanel.setBackground(new Color(238, 62, 56));
        DltPanel.setLayout(null);
        JLabel dltLabel = new JLabel("DELETE ROOM");
        dltLabel.setBounds(150, 20, 400, 60);
        dltLabel.setFont(myFont2);
        dltLabel.setForeground(Color.WHITE);
        DltPanel.add(dltLabel);
        JLabel dltRoomLabel = new JLabel("Enter Room Number to Delete:");
        dltRoomLabel.setBounds(60, 80, 300, 40);
        dltRoomLabel.setFont(myFont);
        dltRoomLabel.setForeground(Color.WHITE);
        DltPanel.add(dltRoomLabel);
        JTextField dltRoomTF = new JTextField();
        dltRoomTF.setBounds(320, 80, 150, 30);
        dltRoomTF.setFont(myFont2);
        DltPanel.add(dltRoomTF);
        JButton confirmDltBtn = new JButton("Delete");
        confirmDltBtn.setBounds(320, 130, 100, 30);
        confirmDltBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String rNum = dltRoomTF.getText();
                if (rNum.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a room number.");
                } else {
                    rr.deleteRoom(rNum); // Make sure Rooms.java has a deleteRoom(String) method.
                    JOptionPane.showMessageDialog(null, "Room " + rNum + " deleted successfully!");
                    dltRoomTF.setText("");
                }
            }
        });
        DltPanel.add(confirmDltBtn);

        // ==================== Add Employee Panel ====================
        addEmployeePanel = new JPanel();
        addEmployeePanel.setBackground(Color.LIGHT_GRAY);
        addEmployeePanel.setLayout(null);
        JLabel addEmpLabel = new JLabel("CURRENT EMPLOYEES");
        addEmpLabel.setBounds(50, 20, 400, 40);
        addEmpLabel.setFont(myFont2);
        addEmployeePanel.add(addEmpLabel);

        // Create a DefaultListModel with 20 default employee names.
        empListModel = new DefaultListModel<>();
        for (int i = 1; i <= 20; i++) {
            empListModel.addElement("Employee " + i);
        }
        empList = new JList<>(empListModel);
        empList.setFont(myFont);
        JScrollPane empScrollPane = new JScrollPane(empList);
        empScrollPane.setBounds(50, 80, 300, 300);
        addEmployeePanel.add(empScrollPane);

        // Field and button to add an employee
        empNameField = new JTextField();
        empNameField.setBounds(400, 80, 200, 30);
        empNameField.setFont(myFont2);
        addEmployeePanel.add(empNameField);
        addEmpEntryBtn = new JButton("Add Employee");
        addEmpEntryBtn.setBounds(400, 130, 150, 30);
        addEmpEntryBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String name = empNameField.getText().trim();
                if (!name.isEmpty()) {
                    empListModel.addElement(name);
                    empNameField.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter a name.");
                }
            }
        });
        addEmployeePanel.add(addEmpEntryBtn);
        // Button to delete the selected employee
        deleteEmpEntryBtn = new JButton("Delete Selected");
        deleteEmpEntryBtn.setBounds(400, 180, 150, 30);
        deleteEmpEntryBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                int selectedIndex = empList.getSelectedIndex();
                if (selectedIndex != -1) {
                    empListModel.remove(selectedIndex);
                } else {
                    JOptionPane.showMessageDialog(null, "Please select an employee to delete.");
                }
            }
        });
        addEmployeePanel.add(deleteEmpEntryBtn);

        // ==================== Log Out Panel ====================
        logOutPanel = new JPanel();
        logOutPanel.setBackground(colorPasteGreen);
        logOutPanel.setLayout(null);
        logOutText = new JLabel("Are you sure you want to Log Out?");
        logOutText.setBounds(130, 80, 800, 80);
        logOutText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 40));
        logOutText.setForeground(colorHotRed);
        logOutPanel.add(logOutText);
        logOutButton = new JButton("I'm sure");
        logOutButton.setBounds(385, 170, 160, 30);
        logOutButton.addActionListener(this);
        logOutButton.addMouseListener(this);
        logOutPanel.add(logOutButton);

        // ==================== Exit Panel ====================
        exitPanel = new JPanel();
        exitPanel.setBackground(colorLightRed);
        exitPanel.setLayout(null);
        exitText = new JLabel("Are you sure you want to Close the Application?");
        exitText.setBounds(103, 80, 800, 80);
        exitText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 32));
        exitText.setForeground(colorHotRed);
        exitPanel.add(exitText);
        exitButton = new JButton("I'm sure");
        exitButton.setBounds(385, 170, 160, 30);
        exitButton.addActionListener(this);
        exitButton.addMouseListener(this);
        exitPanel.add(exitButton);

        // Add panels to card panel
        cardPanel.add(addRoomPanel, "AddRoom");
        cardPanel.add(addEmployeePanel, "AddEmployee");
        cardPanel.add(DltPanel, "DltPanel");
        cardPanel.add(logOutPanel, "LogOutPanel");
        cardPanel.add(exitPanel, "ExitPanel");

        // Add side panel and card panel to main frame
        add(sidePanel, BorderLayout.WEST);
        add(cardPanel, BorderLayout.CENTER);
        this.setVisible(true);
    }

    // MouseListener methods
    public void mouseClicked(MouseEvent me) {
        if (me.getSource() == addRoomBtn) {
            addRoomBtn.setBorder(focusBorder);
        }
    }

    public void mousePressed(MouseEvent me) {}
    public void mouseReleased(MouseEvent me) {}

    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == addRoomBtn) {
            addRoomBtn.setBorder(hoverBorder);
        }
    }

    public void mouseExited(MouseEvent me) {
        if (me.getSource() == addRoomBtn) {
            addRoomBtn.setBorder(defaultBorder);
        }
    }

    // ActionListener method
    @Override
    public void actionPerformed(ActionEvent ae) {
        CardLayout cl = (CardLayout) cardPanel.getLayout();
        Object src = ae.getSource();
        
        // Side Panel button actions: switch the card panel
        if (src == addRoomBtn) {
            cl.show(cardPanel, "AddRoom");
        } else if (src == addEmployeeBtn) {
            cl.show(cardPanel, "AddEmployee");
        } else if (src == dltBtn) {
            cl.show(cardPanel, "DltPanel");
        } else if (src == logoutBtn) {
            cl.show(cardPanel, "LogOutPanel");
        } else if (src == exitBtn) {
            cl.show(cardPanel, "ExitPanel");
        }
        
        // Log Out confirmation button
        else if (src == logOutButton) {
            // Perform log out operations (for example, go back to the login screen)
            JOptionPane.showMessageDialog(this, "Logged out successfully!");
            this.dispose();
        }
        // Exit confirmation button
        else if (src == exitButton) {
            System.exit(0);
        }
        
        // Add Room Panel: add room action
        else if (src == addButton) {
            String roomNumber = roomTF.getText();
            double price = Double.parseDouble(priceTF.getText());
            String availability = availableCombo.getSelectedItem().toString();
            String status = statusCombo.getSelectedItem().toString();
            String type = typeCombo.getSelectedItem().toString();
            boolean feat = Boolean.parseBoolean(featureCombo.getSelectedItem().toString());

            Room room;
            if (type.equals("Single Bed")) {
                room = new SingleBed(roomNumber, availability, status, price, type, feat);
            } else {
                room = new DoubleBed(roomNumber, availability, status, price, type, feat);
            }

            if (rr != null) {
                rr.addRoom(room);
                JOptionPane.showMessageDialog(this, "Room added successfully!");
                // Optionally clear the fields:
                roomTF.setText("");
                priceTF.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Error: Room list is not initialized!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        // Add Room Panel: cancel button action (clear fields)
        else if (src == cancelButton) {
            roomTF.setText("");
            priceTF.setText("");
        }
    }

}
