package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

/**
 *
 * @author Robert
 */
public class AccountDetails extends JFrame implements ActionListener {
    
    JRadioButton savings, cheque;
    JCheckBox s1, s2, s3, s4;
    JButton submit, cancel;
    
    String registerNum;
    
    AccountDetails(String regNum) {
        
        this.registerNum = regNum;
        
        setSize(600, 500);
        setVisible(true);
        setLocation(100, 100);
        setTitle("Register - Page 3");
        setLayout(null);
        
        JLabel accDetails = new JLabel("Page 3: Account Details");
        accDetails.setFont(new Font("Aerial", Font.BOLD, 20));
        accDetails.setBounds(170, 30, 300, 35);
        add(accDetails);
        
        JLabel accType = new JLabel("Account Type: ");
        accType.setFont(new Font("Aerial", Font.BOLD, 15));
        accType.setBounds(100, 90, 150, 30);
        add(accType);
        
        savings = new JRadioButton("Savings");
        savings.setBounds(250, 90, 100, 30);
        add(savings);
        
        cheque = new JRadioButton("Cheque");
        cheque.setBounds(350, 90, 100, 30);
        add(cheque);
        
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(savings);
        genderGroup.add(cheque);
        
        JLabel cardNum = new JLabel("Card Number: ");
        cardNum.setFont(new Font("Aerial", Font.BOLD, 15));
        cardNum.setBounds(100, 120, 150, 30);
        add(cardNum);
        
        JLabel number = new JLabel("XXXX-XXXX-XXXX-2026");
        number.setFont(new Font("Aerial", Font.BOLD, 15));
        number.setBounds(250, 120, 180, 30);
        add(number);
        
        JLabel pinNum = new JLabel("Pin Number:");
        pinNum.setFont(new Font("Aerial", Font.BOLD, 15));
        pinNum.setBounds(100, 150, 100, 30);
        add(pinNum);
        
        JLabel pin = new JLabel("XXXXX");
        pin.setFont(new Font("Aerial", Font.BOLD, 15));
        pin.setBounds(250, 150, 100, 30);
        add(pin);
        
        JLabel services = new JLabel("Services:");
        services.setFont(new Font("Aerial", Font.BOLD, 15));
        services.setBounds(100, 200, 100, 30);
        add(services);
        
        s1 = new JCheckBox("Online Banking");
        s1.setFont(new Font("Aerial", Font.BOLD, 15));
        s1.setBounds(250, 200, 150, 30);
        add(s1);
        
        s2 = new JCheckBox("Account Statement");
        s2.setFont(new Font("Aerial", Font.BOLD, 15));
        s2.setBounds(250, 230, 200, 30);
        add(s2);
        
        s3 = new JCheckBox("Notifications");
        s3.setFont(new Font("Aerial", Font.BOLD, 15));
        s3.setBounds(250, 260, 200, 30);
        add(s3);
        
        s4 = new JCheckBox(
                "<html>I hereby declare that the bank account information provided below is accurate, "
                + "up-to-date, and belongs to me.</html>"
        );
        s4.setFont(new Font("Arial", Font.BOLD, 15));
        s4.setBounds(100, 290, 400, 60);
        add(s4);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(100, 350, 100, 30);
        cancel.addActionListener(this);
        add(cancel);
        
        submit = new JButton("Submit");
        submit.setBounds(380, 350, 100, 30);
        submit.addActionListener(this);
        add(submit);
        
        repaint();
    }
    
    public String cardNum() {
        String cardNo = "";
        
        for (int i = 0; i < 12; i++) {
            cardNo = cardNo + (int) (Math.random() * 10);
        }
        cardNo = cardNo + "2026";
        
        return cardNo.substring(0, 4) + " " + cardNo.substring(4, 8) + " " + cardNo.substring(8, 12) + " " + cardNo.substring(12, 16);
    }
    
    public static void main(String[] args) {
        new AccountDetails("");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == submit) {
            String accType = null;
            if (savings.isSelected()) {
                accType = "Savings";
            } else if (cheque.isSelected()) {
                accType = "Cheque";
            } else {
                JOptionPane.showMessageDialog(this, "Please select account type");
                return;
            }
            
            String cardNum = cardNum();
            
            Random randomNum = new Random();
            String pinNum = "" + Math.abs((randomNum.nextLong() % 90000L) + 10000L);
            
            String services = "";
            if (s1.isSelected()) {
                services = services + "Online Banking ";
            }
            if (s2.isSelected()) {
                services = services + "Account Statement ";
            }
            if (s3.isSelected()) {
                services = services + "Notifications ";
            }
            
            try {
                
                if (!s1.isSelected() && !s2.isSelected() && !s3.isSelected()) {
                    JOptionPane.showMessageDialog(this, "Please select atleast one service");
                    return;
                } else {
                    Conn connection = new Conn();
                    String query1 = "Insert Into accountDetails Values('" + registerNum + "', '" + accType + "', '" + cardNum + "', '" + pinNum + "', '" + services + "')";
                    String query2 = "Insert Into loginDetails Values('" + registerNum + "',  '" + cardNum + "', '" + pinNum + "')";
                    connection.statement.executeUpdate(query1);
                    connection.statement.executeUpdate(query2);
                    
                    JOptionPane.showMessageDialog(this, "Account registered successfully. \n ---The following are log in details---\n\n Card Number: " + cardNum + "\n Pin: " + pinNum);
                    
                }
                
                setVisible(false);
                new Deposit(pinNum).setVisible(false);
                
            } catch (Exception er) {
                System.out.println(er);
            }
            
        } else if (e.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
        
    }
    
}
