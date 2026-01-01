package GUI;
import javax.swing.*;
import java.awt.*;
class Demo8 extends JFrame{
    JButton b1,b2;
    ImageIcon i;
    JTextArea tx,tx1;
    public Demo8(){
        setLayout(new FlowLayout());
        setTitle("Example");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        b1=new JButton("Click");
        b1.setMnemonic('C');
        b1.setToolTipText("Click me");
        add(b1);
        i=new ImageIcon("C:\\Users\\Ashutosh Kumar\\Downloads\\b4f58295b6c72def068836b6682f4b71.jpg");

        b2=new JButton("Save");
        add(b2);

        tx = new JTextArea();
        add(tx);

        tx1 = new JTextArea(30,30);
        tx1.setToolTipText("Enter Address");
        add(tx1);
        b2.setIcon(i);
    }
    public static void main(String[] args) {
        Demo8 obj = new Demo8();
        obj.setVisible(true);
        obj.setSize(800,800);
    }
}
