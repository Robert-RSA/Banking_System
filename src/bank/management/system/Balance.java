package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;

/**
 *
 * @author Robert
 */
public class Balance extends JFrame implements ActionListener {

    JButton btnBack;
    String pinNumber;

    Balance(String pinNumber) {
        this.pinNumber = pinNumber;

        setSize(800, 600);
        setVisible(true);
        setLocation(200, 50);
        setTitle("Balance");
        setLayout(null);

        ImageIcon background = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image backgroundSize = background.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        ImageIcon objLogoSize = new ImageIcon(backgroundSize);
        JLabel image = new JLabel(objLogoSize);
        image.setBounds(0, 0, 800, 600);
        add(image);

        btnBack = new JButton("Back");
        btnBack.setBounds(150, 315, 130, 25);
        btnBack.addActionListener(this);
        image.add(btnBack);

        Conn connection = new Conn();
        int balance = 0;
        try {
            ResultSet rs = connection.statement.executeQuery("Select * from bank where pin_num = '" + pinNumber + "'");
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance = balance + Integer.parseInt(rs.getString("amount"));
                } else {
                    balance = balance - Integer.parseInt(rs.getString("amount"));
                }
            }
        } catch (Exception er) {
            System.out.println(er);
        }

        JLabel lblbalance = new JLabel("Your current balance is: R " + balance);
        lblbalance.setBounds(230, 180, 250, 30);
        image.add(lblbalance);

        repaint();

    }

    public static void main(String[] args) {
        new Balance("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new Transactions(pinNumber).setVisible(true);
    }

}
