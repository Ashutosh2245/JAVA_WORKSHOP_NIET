package GUI;
import javax.swing.*;
import java.awt.*;

class Demo14 extends JFrame{
    JButton b1,b2,b3,b4,b5;

    public Demo14(){
        setLayout(new BorderLayout());
        b1=new JButton("EAST");
        b2=new JButton("WEST");
        b3=new JButton("NORTH");
        b4=new JButton("SOUTH");
        b5=new JButton("CENTER");
        add("East",b1);
        add("West",b2);
        add("North",b3);
        add("South",b4);
        add("Center",b5);
    }
    public static void main(String[] args) {
        Demo14 obj = new Demo14();
        obj.setVisible(true);
        obj.setSize(600,600);
    }
}
