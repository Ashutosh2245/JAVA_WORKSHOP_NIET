package EventHandling;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class ItemListenerExample extends JFrame implements ItemListener {
    JCheckBox checkBox1, checkBox2;
    JLabel label;

    public ItemListenerExample() {
        checkBox1 = new JCheckBox("Java");
        checkBox2 = new JCheckBox("Python");

        checkBox1.addItemListener(this);
        checkBox2.addItemListener(this);

        label = new JLabel("Selected: ");
        Font f = new Font("Arial Black", Font.BOLD, 30);
        label.setFont(f);

        setLayout(new FlowLayout());

        add(label);
        add(checkBox1);
        add(checkBox2);

        setTitle("Item Listener Example");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent e) {
        String text = "Selected: ";
        if (checkBox1.isSelected()) text += "Java ";
        if (checkBox2.isSelected()) text += "Python";
        label.setText(text);
    }

    public static void main(String[] args) {
        new ItemListenerExample();
    }
}
