package GUI;
import java.awt.*;

class BasicLogin extends Frame {
    TextField user, pass;
    Button login;

    public BasicLogin() {
        setTitle("Basic Login Form");
        setLayout(new FlowLayout());

        add(new Label("Username:"));
        user = new TextField(20);
        add(user);

        add(new Label("Password:"));
        pass = new TextField(20);
        pass.setEchoChar('*');
        add(pass);

        login = new Button("Login");
        add(login);
        login.addActionListener(e -> {
            String username = user.getText();
            String password = pass.getText();
            if (username.equals("admin") && password.equals("1234")) {
                System.out.println("Login Successful!");
            } else {
                System.out.println("Invalid Username or Password");
            }
        });
    }
    public static void main(String[] args) {
        BasicLogin obj = new BasicLogin();
        obj.setSize(300, 200);
        obj.setVisible(true);
    }
}
