package Sessional3;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame implements ActionListener {

    public JLabel nameLabel, mobileLabel, genderLabel, dobLabel, addressLabel, outputLabel;
    public JTextField nameField, mobileField, dobField;
    public JRadioButton maleBtn, femaleBtn;
    public ButtonGroup genderGroup;
    public JTextArea addressArea, outputArea;
    public JCheckBox termsCheckBox;
    public JButton submitBtn, resetBtn;

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(500, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        nameField = new JTextField();
        nameField.setBounds(180, 50, 200, 30);

        mobileLabel = new JLabel("Mobile No:");
        mobileLabel.setBounds(50, 100, 100, 30);
        mobileField = new JTextField();
        mobileField.setBounds(180, 100, 200, 30);

        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 150, 100, 30);
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        maleBtn.setBounds(180, 150, 80, 30);
        femaleBtn.setBounds(260, 150, 80, 30);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);

        dobLabel = new JLabel("Date of Birth:");
        dobLabel.setBounds(50, 200, 100, 30);
        dobField = new JTextField("DD/MM/YYYY");
        dobField.setBounds(180, 200, 200, 30);

        addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 250, 100, 30);
        addressArea = new JTextArea();
        addressArea.setBounds(180, 250, 200, 60);
        addressArea.setLineWrap(true);

        termsCheckBox = new JCheckBox("I accept the Terms & Conditions.");
        termsCheckBox.setBounds(100, 330, 300, 30);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(100, 370, 120, 30);
        resetBtn = new JButton("Reset");
        resetBtn.setBounds(240, 370, 120, 30);
        submitBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        outputLabel = new JLabel("Submitted Data:");
        outputLabel.setBounds(50, 420, 150, 30);
        outputArea = new JTextArea();
        outputArea.setBounds(50, 450, 380, 100);
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);

        add(nameLabel);
        add(nameField);
        add(mobileLabel);
        add(mobileField);
        add(genderLabel);
        add(maleBtn);
        add(femaleBtn);
        add(dobLabel);
        add(dobField);
        add(addressLabel);
        add(addressArea);
        add(termsCheckBox);
        add(submitBtn);
        add(resetBtn);
        add(outputLabel);
        add(outputArea);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            if (!termsCheckBox.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please accept Terms & Conditions first!");
                return;
            }
            outputArea.setText(collectData());
        } else if (e.getSource() == resetBtn) {
            resetForm();
        }
    }

    private String collectData() {
        String name = nameField.getText();
        String mobile = mobileField.getText();
        String gender = maleBtn.isSelected() ? "Male" : (femaleBtn.isSelected() ? "Female" : "Not Selected");
        String dob = dobField.getText();
        String address = addressArea.getText();

        return "Name: " + name + "\n"
                + "Mobile No: " + mobile + "\n"
                + "Gender: " + gender + "\n"
                + "Date of Birth: " + dob + "\n"
                + "Address: " + address;
    }

    private void resetForm() {
        nameField.setText("");
        mobileField.setText("");
        genderGroup.clearSelection();
        dobField.setText("");
        addressArea.setText("");
        termsCheckBox.setSelected(false);
        outputArea.setText("");
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}
