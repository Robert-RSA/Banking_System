
package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

/**
 *
 * @author Robert
 */
public class Withdrawal extends JFrame implements ActionListener {

    JTextField txtAmount;
    JButton btnDeposit, btnBack, btnExit;
    String pin;

    Withdrawal(String pinNum) {
        this.pin = pinNum;

        setSize(800, 600);
        setVisible(true);
        setLocation(200, 50);
        setTitle("Withdraw Money");
        setLayout(null);

        ImageIcon background = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image backgroundSize = background.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        ImageIcon objLogoSize = new ImageIcon(backgroundSize);
        JLabel image = new JLabel(objLogoSize);
        image.setBounds(0, 0, 800, 600);
        add(image);

        JLabel transaction = new JLabel("Withdraw");
        transaction.setBounds(300, 140, 200, 30);
        image.add(transaction);

        JLabel lblDeposit = new JLabel("Enter the amount you want to withdraw: ");
        lblDeposit.setBounds(230, 180, 250, 30);
        image.add(lblDeposit);

        txtAmount = new JTextField();
        txtAmount.setBounds(250, 220, 150, 24);
        add(txtAmount);

        btnDeposit = new JButton("Withdraw");
        btnDeposit.setBounds(370, 315, 130, 25);
        btnDeposit.addActionListener(this);
        image.add(btnDeposit);

        btnBack = new JButton("Back");
        btnBack.setBounds(150, 315, 130, 25);
        btnBack.addActionListener(this);
        image.add(btnBack);

        btnExit = new JButton("Exit");
        btnExit.setBounds(465, 370, 100, 25);
        btnExit.setBackground(Color.RED);
        btnExit.setForeground(Color.BLACK);
        btnExit.addActionListener(this);
        image.add(btnExit);

        repaint();
    }

    public static void main(String[] args) {
        new Withdrawal("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnDeposit) {
            String amount;
            amount = txtAmount.getText().trim();
            Date date = new Date();

            if (amount.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter the amount you want to withdraw");

            } else {
                try {
                    Conn connection = new Conn();
                    String query = "Insert Into bank Values('" + pin + "', '" + date + "', 'Withdraw', '" + amount + "')";
                    connection.statement.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "R" + amount + " Withdrawal successfully");
                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                } catch (Exception er) {
                    System.out.println(er);
                }
            }

        } else if (e.getSource() == btnBack) {
            setVisible(false);
            new Transactions(pin).setVisible(true);

        } else if (e.getSource() == btnExit) {
            System.exit(0);
        }

    }

}
