package bank.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.*;

/**
 *
 * @author Robert
 */
public class Statement extends JFrame implements ActionListener {

    String pinNumber;

    Statement(String pinNumber) {
        this.pinNumber = pinNumber;

        setLayout(null);
        setSize(500, 500);
        setVisible(true);
        setLocation(200, 50);
        setTitle("Balance");
        getContentPane().setBackground(Color.WHITE);

        JLabel statement = new JLabel();
        statement.setBounds(30, 150, 300, 25);
        add(statement);

        JTextArea txtstatement = new JTextArea();
        txtstatement.setBounds(20, 140, 450, 250);
        txtstatement.setEditable(false);
        txtstatement.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtstatement.setBackground(Color.WHITE);
        add(txtstatement);

        JLabel bank = new JLabel("RMB Bank");
        bank.setBounds(140, 20, 100, 25);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 25);
        add(card);

        try {
            Conn connection = new Conn();
            ResultSet rs = connection.statement.executeQuery("select * from loginDetails where pin_num = '" + pinNumber + "'");
            while (rs.next()) {
                card.setText("Card Number: " + rs.getString("card_Num").substring(0, 4) + "XXXXXXXX2026");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        try {

            Conn connection = new Conn();

            ResultSet rs = connection.statement.executeQuery( "SELECT * FROM bank WHERE pin_num='" + pinNumber + "'");

            int balance = 0;
            txtstatement.append("Date\t\tType\tAmount\n");
            txtstatement.append("-------------------------------------------------------\n");

            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                int amount = Integer.parseInt(rs.getString("amount"));

                if (type.equals("Deposit")) {
                    balance += amount;
                } else {
                    balance -= amount;
                }

                txtstatement.append(date + "\t" + type + "\tR" + amount + "\n");
            }

            txtstatement.append("\n-------------------------------------------------------");
            txtstatement.append("\nCurrent Balance : R" + balance);

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public static void main(String[] args) {
        new Statement("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
