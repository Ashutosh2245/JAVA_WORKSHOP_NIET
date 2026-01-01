package EventHandling;

import GUI.LoginForm;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class ActionListenerExample extends JFrame implements ActionListener {
    JButton b1, b2;
    JDesktopPane desktop;
    JInternalFrame loginFrame;

    public ActionListenerExample() {
        setTitle("Button Event");
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        b1 = new JButton("First Event");
        b1.setMnemonic('F');
        buttonPanel.add(b1);

        b2 = new JButton("Second Event");
        b2.setMnemonic('S');
        buttonPanel.add(b2);

        add(buttonPanel, BorderLayout.NORTH);

        desktop = new JDesktopPane();
        desktop.setBackground(Color.LIGHT_GRAY);
        add(desktop, BorderLayout.CENTER);

        b1.addActionListener(this);

        setSize(900, 900);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            System.out.println("First Button Clicked");

            if (loginFrame == null || loginFrame.isClosed()) {
                loginFrame = new JInternalFrame("Login Form", true, true, true, true);
                LoginForm obj = new LoginForm();
                loginFrame.add(obj);
                loginFrame.setSize(600, 550);
                loginFrame.setVisible(true);

                loginFrame.setLocation(
                        (desktop.getWidth() - loginFrame.getWidth()) / 2,
                        (desktop.getHeight() - loginFrame.getHeight()) / 2
                );

                desktop.add(loginFrame);
                try {
                    loginFrame.setSelected(true);
                } catch (java.beans.PropertyVetoException e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    loginFrame.setIcon(false);
                    loginFrame.setSelected(true);
                } catch (java.beans.PropertyVetoException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        new ActionListenerExample();
    }
}
