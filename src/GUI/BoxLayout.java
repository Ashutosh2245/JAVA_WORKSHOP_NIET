package GUI;
import javax.swing.*;
import java.awt.*;

class DemoBox extends JFrame {
    JPanel panel;
    DemoBox() {
        setTitle("BoxLayout Example");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JButton b1 = new JButton("ASHUTOSH");
        JButton b2 = new JButton("NOIDA");
        JButton b3 = new JButton("INDIA");

        panel.add(b1);
        panel.add(Box.createRigidArea(new Dimension(0, 10))); // vertical gap
        panel.add(b2);
        panel.add(Box.createRigidArea(new Dimension(0, 10))); // vertical gap
        panel.add(b3);

        add(panel);
    }

    public static void main(String[] args) {
        DemoBox obj = new DemoBox();
        obj.setVisible(true);
        obj.setSize(900,900);
    }
}
