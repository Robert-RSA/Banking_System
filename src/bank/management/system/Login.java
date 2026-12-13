package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Login extends JFrame implements ActionListener {

    JButton btnRegister, btnLogin;
    JTextField txtCardNo;
    JPasswordField txtPinNo;

    Login() {

        setSize(600, 400);
        setVisible(true);
        setTitle("RMP BANK");
        setLocation(400, 100);

        //Logo
        setLayout(null);
        ImageIcon logo = new ImageIcon(ClassLoader.getSystemResource("icons/login_logo.png"));
        Image logoSize = logo.getImage().getScaledInstance(600, 100, Image.SCALE_DEFAULT);
        ImageIcon objLogoSize = new ImageIcon(logoSize);
        JLabel label = new JLabel(objLogoSize);
        label.setBounds(10, 10, 565, 100);
        add(label);

        //Welcome message
        JLabel text = new JLabel("Welcome To RMP Bank");
        text.setFont(new Font("Aerial", Font.BOLD, 20));
        text.setBounds(200, 110, 230, 20);
        add(text);

        //Login details
        JLabel cardNo = new JLabel("Enter Card No: ");
        cardNo.setFont(new Font("Aerial", Font.BOLD, 20));
        cardNo.setBounds(170, 150, 230, 20);
        add(cardNo);

        txtCardNo = new JTextField();
        txtCardNo.setBounds(330, 150, 200, 24);
        add(txtCardNo);

        JLabel pinNo = new JLabel("Enter Pin: ");
        pinNo.setFont(new Font("Aerial", Font.BOLD, 20));
        pinNo.setBounds(170, 200, 230, 20);
        add(pinNo);

        txtPinNo = new JPasswordField();
        txtPinNo.setBounds(330, 200, 200, 24);
        add(txtPinNo);

        //Buttons
        btnLogin = new JButton("LOG IN");
        btnLogin.setBounds(170, 250, 100, 30);
        btnLogin.addActionListener(this);
        add(btnLogin);

        btnRegister = new JButton("REGISTER");
        btnRegister.setBounds(430, 250, 100, 30);
        btnRegister.addActionListener(this);
        add(btnRegister);

        repaint();
    }

    public static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == btnLogin) {
            String cardNum = txtCardNo.getText().trim();
            String pinNum = new String(txtPinNo.getPassword()).trim();

            Conn connection = new Conn();
            String query = "SELECT * FROM logindetails where card_Num = '" + cardNum + "' and pin_num = '" + pinNum + "'";

            try {
                ResultSet rs = connection.statement.executeQuery(query);
                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pinNum).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Log In!!");
                }
                rs.close();

            } catch (SQLException er) {
                er.printStackTrace();
            }

        } else if (e.getSource() == btnRegister) {
            setVisible(false);
            new RegisterOne("").setVisible(true);
        }

    }

}
