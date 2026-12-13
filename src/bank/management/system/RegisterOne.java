package bank.management.system;

import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;

/**
 *
 * @author Robert
 */
public class RegisterOne extends JFrame implements ActionListener {

    long randomNum;
    JTextField txtName, txtSurname, txtCellNo, txtEmail, txtAddress, txtCode;
    JRadioButton radMale, radFemale;
    JComboBox cmbMarital, cmbCity;
    JDateChooser chooseDate;
    JButton next;

    RegisterOne(String regNum) {
        setSize(600, 600);
        setVisible(true);
        setLocation(100, 100);
        setTitle("Register");
        setLayout(null);

        //Generate random numbers
        Random ranNum = new Random();
        randomNum = Math.abs((ranNum.nextLong() % 9000L) + 1000L); //to create a 4 digit number

        //Registration form
        JLabel appNum = new JLabel("Registration Number: " + randomNum);
        appNum.setFont(new Font("Aerial", Font.BOLD, 30));
        appNum.setBounds(100, 20, 410, 40);
        add(appNum);

        JLabel personalDetails = new JLabel("Page 1: Personal Details");
        personalDetails.setFont(new Font("Aerial", Font.BOLD, 20));
        personalDetails.setBounds(170, 60, 300, 35);
        add(personalDetails);

        JLabel name = new JLabel("Name: ");
        name.setFont(new Font("Aerial", Font.BOLD, 15));
        name.setBounds(100, 100, 100, 30);
        add(name);

        txtName = new JTextField();
        txtName.setBounds(250, 100, 230, 25);
        add(txtName);

        JLabel surname = new JLabel("Surname: ");
        surname.setFont(new Font("Aerial", Font.BOLD, 15));
        surname.setBounds(100, 130, 100, 30);
        add(surname);

        txtSurname = new JTextField();
        txtSurname.setBounds(250, 130, 230, 25);
        add(txtSurname);

        JLabel dob = new JLabel("Date of Birth: ");
        dob.setFont(new Font("Aerial", Font.BOLD, 15));
        dob.setBounds(100, 160, 200, 30);
        add(dob);

        chooseDate = new JDateChooser();
        chooseDate.setBounds(250, 160, 200, 30);
        add(chooseDate);

        JLabel gender = new JLabel("Gender: ");
        gender.setFont(new Font("Aerial", Font.BOLD, 15));
        gender.setBounds(100, 190, 100, 30);
        add(gender);

        radMale = new JRadioButton("Male");
        radMale.setBounds(250, 190, 100, 30);
        add(radMale);

        radFemale = new JRadioButton("Female");
        radFemale.setBounds(400, 190, 100, 30);
        add(radFemale);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(radMale);
        genderGroup.add(radFemale);

        JLabel cellNo = new JLabel("Phone Number: ");
        cellNo.setFont(new Font("Aerial", Font.BOLD, 15));
        cellNo.setBounds(100, 220, 200, 30);
        add(cellNo);

        txtCellNo = new JTextField();
        txtCellNo.setBounds(250, 220, 230, 25);
        add(txtCellNo);

        JLabel email = new JLabel("Email Address: ");
        email.setFont(new Font("Aerial", Font.BOLD, 15));
        email.setBounds(100, 250, 200, 30);
        add(email);

        txtEmail = new JTextField();
        txtEmail.setBounds(250, 250, 230, 25);
        add(txtEmail);

        JLabel marital = new JLabel("Marital Status: ");
        marital.setFont(new Font("Aerial", Font.BOLD, 15));
        marital.setBounds(100, 280, 200, 30);
        add(marital);

        String[] maritialStatus = {"Select Status", "Married", "Single"};
        cmbMarital = new JComboBox(maritialStatus);
        cmbMarital.setBounds(250, 280, 200, 25);
        add(cmbMarital);

        JLabel address = new JLabel("Physical Address: ");
        address.setFont(new Font("Aerial", Font.BOLD, 15));
        address.setBounds(100, 310, 200, 30);
        add(address);

        txtAddress = new JTextField();
        txtAddress.setBounds(250, 310, 230, 25);
        add(txtAddress);

        JLabel city = new JLabel("City: ");
        city.setFont(new Font("Aerial", Font.BOLD, 15));
        city.setBounds(100, 340, 100, 30);
        add(city);

        String[] selCity = {"Select City", "Pretoria ", "Johannesburg", "Polokwane", "Cape Town", "Durban"};
        cmbCity = new JComboBox(selCity);
        cmbCity.setBounds(250, 340, 200, 25);
        add(cmbCity);

        JLabel posCode = new JLabel("Postal Code: ");
        posCode.setFont(new Font("Aerial", Font.BOLD, 15));
        posCode.setBounds(100, 370, 200, 30);
        add(posCode);

        txtCode = new JTextField();
        txtCode.setBounds(250, 370, 230, 25);
        add(txtCode);

        next = new JButton("Next");
        next.setBounds(380, 420, 100, 30);
        next.addActionListener(this);
        add(next);

        repaint();
    }

    RegisterOne() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String regNum = "" + randomNum;
        String name = txtName.getText().trim();
        String surname = txtSurname.getText().trim();
        String dob = ((JTextField) chooseDate.getDateEditor().getUiComponent()).getText();
        String cellNo = txtCellNo.getText().trim();
        String email = txtEmail.getText().trim();
        String address = txtAddress.getText().trim();
        String code = txtCode.getText().trim();

        String gender = null;
        if (radMale.isSelected()) {
            gender = "Male";
        } else if (radFemale.isSelected()) {
            gender = "Female";
        } else {
            JOptionPane.showMessageDialog(this, "Please select gender");
            return;
        }

        String marital = cmbMarital.getSelectedItem().toString();
        String city = cmbCity.getSelectedItem().toString();

        try {
            if (name.equals("") || surname.equals("") || address.equals("") || code.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter correct details");

            } else if (!cellNo.startsWith("+")) {
                JOptionPane.showMessageDialog(this, "Phone number must start with country code (e.g. +27)");
                return;

            } else if (cmbCity.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Please select city");
                return;

            } else if (cmbMarital.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Please select martial status");
                return;

            } else if (email.startsWith("@") || email.endsWith("@") || !email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(this, "Please enter email in correct format");
                return;

            } else {
                Conn connection = new Conn();
                String query = "Insert Into register Values('" + regNum + "', '" + name + "', '" + surname + "', '" + dob + "', '" + gender + "', '" + cellNo + "', '" + email + "', '" + marital + "', '" + address + "', '" + city + "', '" + code + "')";
                connection.statement.executeUpdate(query);
                
            }
            
            //Validating if email or registration num already exists in the database
            
            setVisible(false);
            new RegisterTwo(regNum).setVisible(true);
            
        } catch (Exception er) {
            System.out.println(er);
        }

    }

    public static void main(String[] args) {

        new RegisterOne("");

    }

}
