package GUI;
import javax.swing.*;
class RegistrationForm extends JFrame {
    JTextField name, email;
    JPasswordField pass;
    JRadioButton male, female;
    JButton submit;

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);


        name = new JTextField();
        name.setLocation(50, 30);
        name.setSize(280, 30);
        add(name);


        email = new JTextField();
        email.setLocation(50, 70);
        email.setSize(280, 30);
        add(email);


        pass = new JPasswordField();
        pass.setLocation(50, 110);
        pass.setSize(280, 30);
        add(pass);


        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        male.setLocation(50, 160);
        male.setSize(100, 30);

        female.setLocation(160, 160);
        female.setSize(100, 30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        add(male);
        add(female);

        submit = new JButton("Submit");
        submit.setLocation(120, 220);
        submit.setSize(120, 30);
        add(submit);
    }
    public static void main(String[] args) {
        RegistrationForm obj = new RegistrationForm();
        obj.setVisible(true);
        obj.setSize(600, 600);
    }
}
