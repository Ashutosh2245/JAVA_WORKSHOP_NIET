package GUI;
import javax.swing.*;
import java.awt.*;
class Demo9 extends JFrame{
    JCheckBox c1,c2;
    JRadioButton r1,r2;
    ButtonGroup bg;
    public Demo9(){
        setLayout(new FlowLayout());
        setTitle("Example");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        c1 = new JCheckBox("Hindi");
        add(c1);
        c2=new JCheckBox("English",true);
        add(c2);

        bg = new ButtonGroup();
        r1 = new JRadioButton("Male",true);
        bg.add(r1);
        add(r1);

        r2 = new JRadioButton("Female");
        bg.add(r2);
        add(r2);
    }
    public static void main(String[] args) {
        Demo9 obj = new Demo9();
        obj.setVisible(true);
        obj.setSize(800,800);
    }
}