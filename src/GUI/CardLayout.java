package GUI;
import javax.swing.*;
import java.awt.*;
class DemoCard extends JFrame {
    CardLayout card;
    JPanel panel;
    DemoCard() {
        setTitle("CardLayout Example");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        card = new CardLayout();
        panel = new JPanel(card);
        JButton b1 = new JButton("ASHUTOSH");
        JButton b2 = new JButton("NOIDA");
        JButton b3 = new JButton("INDIA");

        b1.addActionListener(e -> card.next(panel));
        b2.addActionListener(e -> card.next(panel));
        b3.addActionListener(e -> card.next(panel));

        panel.add(b1, "a");
        panel.add(b2, "b");
        panel.add(b3, "c");

        add(panel);
    }

    public static void main(String[] args) {
        DemoCard obj = new DemoCard();
        obj.setVisible(true);
        obj.setSize(900, 900);
    }
}
