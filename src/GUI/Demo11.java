package GUI;
import javax.swing.*;
import java.awt.*;
class Demo11 extends JFrame{
    JComboBox cb;
    JList lst;
    public Demo11(){
        setLayout(new FlowLayout());
        setTitle("Example");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        String[] str = {"Red","Green","Yellow","Black"};
        cb = new JComboBox();
        add(cb);
        lst = new JList(str);
        add(lst);

    }
    public static void main(String[] args) {
        Demo11 obj = new Demo11();
        obj.setVisible(true);
        obj.setSize(600, 600);
    }
}