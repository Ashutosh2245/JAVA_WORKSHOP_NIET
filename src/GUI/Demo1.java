package GUI;
import java.awt.*;
import javax.swing.*;
class Demo1 extends JFrame{
    public Demo1(){
        JLabel l1, l2;
        setTitle("Login Form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        l1 = new JLabel("User Name: ");
        add(l1);

        l2= new JLabel();

        ImageIcon i = new ImageIcon("C:\\Users\\Ashutosh Kumar\\Downloads\\b4f58295b6c72def068836b6682f4b71.jpg");
        l2.setIcon(i);
        add(l2);

    }
    public static void main(String[] args) {
        Demo1 obj = new Demo1();
        obj.setVisible(true);
        obj.setSize(600,700);
    }
}
