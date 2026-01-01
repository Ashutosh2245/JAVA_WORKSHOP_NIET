package GUI;
import javax.swing.*;
import java.awt.*;
class Demo16 extends JFrame {
    public Demo16() {
        setTitle("BoxLayout Numbers");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        String[] labels = {"1", "2", "3", "4", "5","6","7","8","9"};

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));


        for (int i = 0; i < labels.length; i++) {
            JButton btn = new JButton(labels[i]);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(btn);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        add(panel);
    }

    public static void main(String[] args) {
        Demo16 obj = new Demo16();
        obj.setVisible(true);
        obj.setSize(600,600);
    }
}
