package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Date;
import java.sql.*;

/**
 *
 * @author Robert
 */
public class FastCash extends JFrame implements ActionListener {

    JButton btnDeposit, btnSend, btnWithdraw, btnStatement, btnBack, btnExit, btnPin;
    String pin;

    FastCash(String pinNum) {
        this.pin = pinNum;

        setSize(800, 600);
        setVisible(true);
        setLocation(200, 50);
        setTitle("Fast Cash");
        setLayout(null);

        ImageIcon background = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image backgroundSize = background.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        ImageIcon objLogoSize = new ImageIcon(backgroundSize);
        JLabel image = new JLabel(objLogoSize);
        image.setBounds(0, 0, 800, 600);
        add(image);

        JLabel transaction = new JLabel("Select your amount");
        transaction.setBounds(250, 140, 200, 30);
        image.add(transaction);

        btnDeposit = new JButton("R 100");
        btnDeposit.setBounds(150, 255, 130, 24);
        btnDeposit.addActionListener(this);
        image.add(btnDeposit);

        btnSend = new JButton("R 200");
        btnSend.setBounds(150, 285, 130, 25);
        btnSend.addActionListener(this);
        image.add(btnSend);

        btnWithdraw = new JButton("R 2000");
        btnWithdraw.setBounds(370, 255, 130, 25);
        btnWithdraw.addActionListener(this);
        image.add(btnWithdraw);

        btnStatement = new JButton("Own Amount");
        btnStatement.setBounds(370, 285, 130, 25);
        btnStatement.addActionListener(this);
        image.add(btnStatement);

        btnBack = new JButton("Back");
        btnBack.setBounds(370, 315, 130, 25);
        btnBack.addActionListener(this);
        image.add(btnBack);

        btnPin = new JButton("R 1000");
        btnPin.setBounds(150, 315, 130, 25);
        btnPin.addActionListener(this);
        image.add(btnPin);

        btnExit = new JButton("Exit");
        btnExit.setBounds(465, 370, 100, 25);
        btnExit.setBackground(Color.RED);
        btnExit.setForeground(Color.BLACK);
        btnExit.addActionListener(this);
        image.add(btnExit);

        repaint();
    }

    public static void main(String[] args) {
        new FastCash("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnExit) {
            System.exit(0);
        } else if (e.getSource() == btnBack) {
            setVisible(false);
            new Transactions(pin).setVisible(true);
        } else {
            String amount = ((JButton) e.getSource()).getText().substring(2);
            Conn connection = new Conn();

            try {
                ResultSet rs = connection.statement.executeQuery("Select * from bank where pin_num = '" + pin + "'");
                int balance = 0;
                while (rs.next()) {
                    if (rs.getString("type").equals("Deposit")) {
                        balance = balance + Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance = balance - Integer.parseInt(rs.getString("amount"));
                    }
                }
                if (e.getSource() != btnBack && balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }
                Date date = new Date();
                String query = "Insert Into bank Values('" + pin + "', '" + date + "', 'Withdraw', '" + amount + "')";
                connection.statement.executeUpdate(query);
                JOptionPane.showConfirmDialog(null, "R " + amount + " Debited Succesfully");
                
                setVisible(false);
                new Transactions(pin).setVisible(true);
            } catch (Exception er) {
                System.out.println(er);
            }
        }
    }
}
