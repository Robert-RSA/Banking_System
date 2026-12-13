package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author Robert
 */
public class RegisterTwo extends JFrame implements ActionListener {

    long regNum;
    JComboBox cmbReligion, cmbRace, cmbIncome, cmbOccupation;
    JRadioButton radRSA, radNotRSA;
    JButton next;
    String registerNum;

    RegisterTwo(String regNum) {
        
        this.registerNum = regNum;
        
        setSize(600, 500);
        setVisible(true);
        setLocation(100, 100);
        setTitle("Register - Page 2");
        setLayout(null);

        JLabel addDetails = new JLabel("Page 2: Additional Details");
        addDetails.setFont(new Font("Aerial", Font.BOLD, 20));
        addDetails.setBounds(170, 30, 300, 35);
        add(addDetails);

        JLabel religion = new JLabel("Religion: ");
        religion.setFont(new Font("Aerial", Font.BOLD, 15));
        religion.setBounds(100, 100, 100, 30);
        add(religion);

        String[] selReligion = {"Select Religion", "Christian ", "Muislim", "Other"};
        cmbReligion = new JComboBox(selReligion);
        cmbReligion.setBounds(250, 100, 230, 25);
        add(cmbReligion);

        JLabel race = new JLabel("Race: ");
        race.setFont(new Font("Aerial", Font.BOLD, 15));
        race.setBounds(100, 130, 100, 30);
        add(race);

        String[] selRace = {"Select Race", "Black ", "White", "Coloured", "Asian", "Other"};
        cmbRace = new JComboBox(selRace);
        cmbRace.setBounds(250, 130, 230, 25);
        add(cmbRace);

        JLabel cItizenship = new JLabel("CItizenship: ");
        cItizenship.setFont(new Font("Aerial", Font.BOLD, 15));
        cItizenship.setBounds(100, 160, 100, 30);
        add(cItizenship);

        radRSA = new JRadioButton("RSA CItizen");
        radRSA.setBounds(250, 160, 100, 30);
        add(radRSA);

        radNotRSA = new JRadioButton("Not RSA Citizen");
        radNotRSA.setBounds(350, 160, 120, 30);
        add(radNotRSA);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(radNotRSA);
        genderGroup.add(radRSA);

        JLabel income = new JLabel("Monthly Income: ");
        income.setFont(new Font("Aerial", Font.BOLD, 15));
        income.setBounds(100, 190, 150, 30);
        add(income);

        String[] selIncome = {"Select Income", "R0 - R5000 ", "R5000 - R10000", "R10000 - R30000", "R30000 - More"};
        cmbIncome = new JComboBox(selIncome);
        cmbIncome.setBounds(250, 190, 230, 25);
        add(cmbIncome);

        JLabel occupation = new JLabel("Occupation: ");
        occupation.setFont(new Font("Aerial", Font.BOLD, 15));
        occupation.setBounds(100, 220, 100, 30);
        add(occupation);

        String[] selOccupation = {"Select Occupation", "Student ", "Employed",  "Entrepreneur", "Unemployed"};
        cmbOccupation = new JComboBox(selOccupation);
        cmbOccupation.setBounds(250, 220, 230, 25);
        add(cmbOccupation);

        next = new JButton("Next");
        next.setBounds(380, 250, 100, 30);
        next.addActionListener(this);
        add(next);

        repaint();
    }

    public static void main(String[] args) {

        new RegisterTwo("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String religion = cmbReligion.getSelectedItem().toString();
        String race = cmbRace.getSelectedItem().toString();
        String income = cmbIncome.getSelectedItem().toString();
        String occupation = cmbOccupation.getSelectedItem().toString();

        String citizenship = null;
        if (radRSA.isSelected()) {
            citizenship = "RSA Citizen";
        } else if (radNotRSA.isSelected()) {
            citizenship = "Not RSA Citizen";
        } else {
            JOptionPane.showMessageDialog(this, "Please select citizenship");
            return;
        }

        try {
            if (cmbReligion.getSelectedIndex() == 0 || cmbRace.getSelectedIndex() == 0 || cmbIncome.getSelectedIndex() == 0 || cmbOccupation.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Please select all the fields");
                return;
            
             } else {
                Conn connection = new Conn();
                String query = "Insert Into registerTwo Values('" + regNum + "', '" + religion + "', '" + race + "', '" + citizenship + "', '" + income + "', '" + occupation + "')";
                connection.statement.executeUpdate(query);
            }
            
            setVisible(false);
            new AccountDetails(registerNum).setVisible(true);
        } catch (Exception er) {
            
        }

    }

}
