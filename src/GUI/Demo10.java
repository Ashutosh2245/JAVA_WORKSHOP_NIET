package GUI;
import javax.swing.*;
import java.awt.*;
class Demo10 extends JFrame {
    JTextField t1,t2;
    public Demo10(){
        setLayout(null);
        setTitle("Example");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        t1 = new JTextField();
        t1.setBounds(40,30,260,30);
        add(t1);

        t2=new JTextField();
        t2.setLocation(40,100);
        t2.setSize(200,30);
        add(t2);
    }
    public static void main(String[] args) {
        Demo10 obj = new Demo10();
        obj.setVisible(true);
        obj.setSize(600,600);
    }
}
