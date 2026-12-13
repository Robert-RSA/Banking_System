package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author Robert
 */
public class ChangePin extends JFrame implements ActionListener {

    JPasswordField txtNewPin, txtRenewPin;
    JButton btnChangePin, btnCancel;
    String pinNumber;

    ChangePin(String pinNumber) {
        this.pinNumber = pinNumber;
        
        setSize(800, 600);
        setVisible(true);
        setUndecorated(true);
        setLocation(200, 50);
        setTitle("Change Pin");
        setLayout(null);

        ImageIcon background = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image backgroundSize = background.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        ImageIcon objLogoSize = new ImageIcon(backgroundSize);
        JLabel image = new JLabel(objLogoSize);
        image.setBounds(0, 0, 800, 600);
        add(image);

        JLabel changePin = new JLabel("Change Pin");
        changePin.setBounds(300, 140, 200, 30);
        image.add(changePin);

        JLabel txtNewpin = new JLabel("Enter new pin: ");
        txtNewpin.setBounds(200, 180, 200, 30);
        image.add(txtNewpin);

        txtNewPin = new JPasswordField();
        txtNewPin.setBounds(320, 185, 100, 20);
        add(txtNewPin);

        JLabel txtRnewPin = new JLabel("Re-enter new pin: ");
        txtRnewPin.setBounds(200, 220, 200, 30);
        image.add(txtRnewPin);

        txtRenewPin = new JPasswordField();
        txtRenewPin.setBounds(320, 225, 100, 20);
        add(txtRenewPin);

        btnChangePin = new JButton("Save changes");
        btnChangePin.setBounds(370, 315, 130, 25);
        btnChangePin.addActionListener(this);
        image.add(btnChangePin);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(150, 315, 130, 25);
        btnCancel.addActionListener(this);
        image.add(btnCancel);

        repaint();
    }

    public static void main(String[] args) {
        new ChangePin("").setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnChangePin) {
            try {
                String newpin = txtNewPin.getText();
                String Renewpin = txtRenewPin.getText();

                if (!newpin.equals(Renewpin)) {
                    JOptionPane.showConfirmDialog(null, "Pin entered doesn't match");
                    return;
                }
                if (newpin.equals("")) {
                    JOptionPane.showConfirmDialog(null, "Please enter new pin");
                    return;
                }
                if (Renewpin.equals("")) {
                    JOptionPane.showConfirmDialog(null, "Please re-enter new pin");
                    return;
                }
                
                Conn connection = new Conn();
                String query1 = " update bank set pin_num = '" + newpin + "' where pin_num = '" + pinNumber + "'";
                String query2 = " update loginDetails set pin_num = '" + newpin + "' where pin_num = '" + pinNumber + "'";
                String query3 = " update accountDetails set pin_num = '" + newpin + "' where pin_num = '" + pinNumber + "'";
                
                connection.statement.execute(query1);
                connection.statement.execute(query2);
                connection.statement.execute(query3);
                
                JOptionPane.showMessageDialog(null, "Pin changed succefully");
                
                setVisible(false);
                new Transactions(newpin).setVisible(true);
                
            } catch (Exception er) {
                System.out.println(er);
            }

        } else {
            setVisible(false);
            new Transactions(pinNumber).setVisible(true);
        }

    }
}
