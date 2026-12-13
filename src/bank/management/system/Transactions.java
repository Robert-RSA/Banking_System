package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author Robert
 */
public class Transactions extends JFrame implements ActionListener {

    JButton btnDeposit, btnSend, btnWithdraw, btnStatement, btnBalance, btnExit, btnPin;
    String pin;

    Transactions(String pinNum) {
        this.pin = pinNum;

        setSize(800, 600);
        setVisible(true);
        setLocation(200, 50);
        setTitle("Transactions - 4");
        setLayout(null);

        ImageIcon background = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image backgroundSize = background.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        ImageIcon objLogoSize = new ImageIcon(backgroundSize);
        JLabel image = new JLabel(objLogoSize);
        image.setBounds(0, 0, 800, 600);
        add(image);

        JLabel transaction = new JLabel("Select your Transactions");
        transaction.setBounds(250, 140, 200, 30);
        image.add(transaction);

        btnDeposit = new JButton("Deposit Cash");
        btnDeposit.setBounds(150, 255, 130, 24);
        btnDeposit.addActionListener(this);
        image.add(btnDeposit);

        btnSend = new JButton("Send Cash");
        btnSend.setBounds(150, 285, 130, 25);
        btnSend.addActionListener(this);
        image.add(btnSend);

        btnWithdraw = new JButton("Withdraw Cash");
        btnWithdraw.setBounds(370, 255, 130, 25);
        btnWithdraw.addActionListener(this);
        image.add(btnWithdraw);

        btnStatement = new JButton("View Statement");
        btnStatement.setBounds(370, 285, 130, 25);
        btnStatement.addActionListener(this);
        image.add(btnStatement);

        btnBalance = new JButton("View Balance");
        btnBalance.setBounds(370, 315, 130, 25);
        btnBalance.addActionListener(this);
        image.add(btnBalance);

        btnPin = new JButton("Change Pin");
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
        new Transactions("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnExit) {
            System.exit(0);
        } else if (e.getSource() == btnDeposit) {
            setVisible(false);
            new Deposit(pin).setVisible(true);
        } else if (e.getSource() == btnWithdraw) {
            setVisible(false);
            new Withdrawal(pin).setVisible(true);
        }else if (e.getSource() == btnSend){
            setVisible(false);
            new FastCash(pin).setVisible(true);
        }else if (e.getSource() == btnPin){
            setVisible(false);
            new ChangePin(pin).setVisible(true); 
        }else if (e.getSource() == btnBalance){
            setVisible(true);
            new Balance(pin).setVisible(true);
        }else if (e.getSource() == btnStatement){
            setVisible(true);
            new Statement(pin).setVisible(true);
        }
    }
}
