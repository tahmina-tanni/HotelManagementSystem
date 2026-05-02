import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Reception extends JFrame implements MouseListener, ActionListener {
    JPanel panel;
    JLabel welcomeLabel, re1Label, re2Label, re3Label, re4Label, re5Label, re6Label, backgroundLabel;
    JButton addCustomerFormBtn, roomBtn, customerInfoBtn, checkOutBtn, searchRoomBtn, logoutBtn;
    ImageIcon icon, backgroundGif;
    Color color1;
    Font font1, font2;
    Rooms rr;

    public Reception(Rooms rr) {
        super("Reception");
        this.setSize(1080, 585);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        this.rr = rr;

        color1 = new Color(200, 205, 244, 180); // Transparent background for visibility

        font1 = new Font("Arial Rounded MT Bold", Font.PLAIN, 17);
        font2 = new Font("Times New Roman", Font.ITALIC, 30);

        // Background GIF
        backgroundGif = new ImageIcon("Welcome.gif");
        backgroundLabel = new JLabel(backgroundGif);
        backgroundLabel.setBounds(0, 0, 1080, 585);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false); // Transparent panel to see GIF

        welcomeLabel = new JLabel("RECEPTION");
        welcomeLabel.setBounds(455, 10, 250, 40);
        welcomeLabel.setFont(font2);
        welcomeLabel.setForeground(Color.WHITE); // Ensure text is visible over GIF
        panel.add(welcomeLabel);

        addCustomerFormBtn = new JButton("CUSTOMER FORM");
        addCustomerFormBtn.setBounds(140, 225, 230, 30);
        addCustomerFormBtn.setFont(font1);
        addCustomerFormBtn.addMouseListener(this);
        addCustomerFormBtn.addActionListener(this);
        panel.add(addCustomerFormBtn);

        icon = new ImageIcon("images/re1.jpg");
        re1Label = new JLabel(icon);
        re1Label.setBounds(140, 65, 230, 150);
        panel.add(re1Label);

        roomBtn = new JButton("ROOM");
        roomBtn.setBounds(420, 225, 230, 30);
        roomBtn.setFont(font1);
        roomBtn.addMouseListener(this);
        roomBtn.addActionListener(this);
        panel.add(roomBtn);

        icon = new ImageIcon("images/re2.jpg");
        re2Label = new JLabel(icon);
        re2Label.setBounds(420, 65, 230, 150);
        panel.add(re2Label);

        customerInfoBtn = new JButton("CUSTOMER INFO");
        customerInfoBtn.setBounds(700, 225, 230, 30);
        customerInfoBtn.setFont(font1);
        customerInfoBtn.addMouseListener(this);
        customerInfoBtn.addActionListener(this);
        panel.add(customerInfoBtn);

        icon = new ImageIcon("images/re3.jpg");
        re3Label = new JLabel(icon);
        re3Label.setBounds(700, 65, 230, 150);
        panel.add(re3Label);

        checkOutBtn = new JButton("CHECK OUT");
        checkOutBtn.setBounds(140, 470, 230, 30);
        checkOutBtn.setFont(font1);
        checkOutBtn.addMouseListener(this);
        checkOutBtn.addActionListener(this);
        panel.add(checkOutBtn);

        icon = new ImageIcon("images/re4.jpg");
        re4Label = new JLabel(icon);
        re4Label.setBounds(140, 310, 230, 150);
        panel.add(re4Label);

        searchRoomBtn = new JButton("OTHERS");
        searchRoomBtn.setBounds(420, 470, 230, 30);
        searchRoomBtn.setFont(font1);
        searchRoomBtn.addMouseListener(this);
        searchRoomBtn.addActionListener(this);
        panel.add(searchRoomBtn);

        icon = new ImageIcon("images/re5.jpg");
        re5Label = new JLabel(icon);
        re5Label.setBounds(420, 310, 230, 150);
        panel.add(re5Label);

        logoutBtn = new JButton("LOGOUT");
        logoutBtn.setBounds(700, 470, 230, 30);
        logoutBtn.setFont(font1);
        logoutBtn.addMouseListener(this);
        logoutBtn.addActionListener(this);
        panel.add(logoutBtn);

        icon = new ImageIcon("images/re6.jpg");
        re6Label = new JLabel(icon);
        re6Label.setBounds(700, 310, 230, 150);
        panel.add(re6Label);

        this.setLayout(null);
        this.add(panel);
        panel.setBounds(0, 0, 1080, 585);
        this.add(backgroundLabel);

        this.setVisible(true);
    }

    public void mouseClicked(MouseEvent me) {}
    public void mousePressed(MouseEvent me) {}
    public void mouseReleased(MouseEvent me) {}
    public void mouseEntered(MouseEvent me) {}
    public void mouseExited(MouseEvent me) {}

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == logoutBtn) {
            JOptionPane.showMessageDialog(this, "Thanks for visiting! Come Again (*_*)", "Goodbye!", JOptionPane.INFORMATION_MESSAGE);
            Login logIn = new Login(rr);
            logIn.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == roomBtn) {
            RoomTable room = new RoomTable(rr);
            room.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == searchRoomBtn) {
            searchRoom sroom = new searchRoom(rr);
            sroom.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == addCustomerFormBtn) {
            addCustomer addCstr = new addCustomer(rr);
            addCstr.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == customerInfoBtn) {
            CustomerInfoFrame cstmrInfo = new CustomerInfoFrame(rr);
            cstmrInfo.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == checkOutBtn) {
            CheckOut checkOutPage = new CheckOut();
            checkOutPage.setVisible(true);
            this.setVisible(false);
        }
    }
}
