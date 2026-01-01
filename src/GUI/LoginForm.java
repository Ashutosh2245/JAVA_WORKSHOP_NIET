package GUI;

import javax.swing.*;

public class LoginForm extends JPanel {
    JTextField name, email;
    JPasswordField pass;
    JTextArea address;
    JScrollPane addressScroll;
    JList roleList, genderList;
    JScrollPane roleScroll, genderScroll;
    JButton submit, reset;

    public LoginForm() {
        setLayout(null);

        JLabel nameL = new JLabel("Name:");
        nameL.setBounds(50, 10, 100, 20);
        add(nameL);

        name = new JTextField();
        name.setBounds(50, 30, 350, 30);
        add(name);

        JLabel emailL = new JLabel("Email:");
        emailL.setBounds(50, 60, 100, 20);
        add(emailL);

        email = new JTextField();
        email.setBounds(50, 80, 350, 30);
        add(email);

        JLabel passL = new JLabel("Password:");
        passL.setBounds(50, 110, 100, 20);
        add(passL);

        pass = new JPasswordField();
        pass.setBounds(50, 130, 350, 30);
        add(pass);

        JLabel addressL = new JLabel("Address:");
        addressL.setBounds(50, 160, 100, 20);
        add(addressL);

        address = new JTextArea();
        address.setLineWrap(true);
        address.setWrapStyleWord(true);
        addressScroll = new JScrollPane(address);
        addressScroll.setBounds(50, 180, 350, 100);
        add(addressScroll);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(50, 280, 100, 20);
        add(roleLabel);

        String[] roles = {"Child", "Teacher", "Employee", "Administrator", "Other"};
        roleList = new JList(roles);
        roleList.setVisibleRowCount(3);
        roleScroll = new JScrollPane(roleList);
        roleScroll.setBounds(50, 300, 150, 70);
        add(roleScroll);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(250, 280, 100, 20);
        add(genderLabel);

        String[] genders = {"Male", "Female", "Other"};
        genderList = new JList(genders);
        genderList.setVisibleRowCount(3);
        genderScroll = new JScrollPane(genderList);
        genderScroll.setBounds(250, 300, 150, 70);
        add(genderScroll);

        submit = new JButton("Submit");
        submit.setBounds(100, 400, 120, 30);
        add(submit);

        reset = new JButton("Reset");
        reset.setBounds(260, 400, 120, 30);
        add(reset);
    }
    public static void main(String[] args) {
        LoginForm obj = new LoginForm();
        obj.setVisible(true);
        obj.setSize(600,600);
    }
}
