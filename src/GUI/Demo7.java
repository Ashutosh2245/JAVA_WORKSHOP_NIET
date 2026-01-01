package GUI;
import java.awt.*;
import javax.swing.*;
class Demo7 extends JFrame{
    JTextField t1,t2,t3;
    JPasswordField jp;
    public  Demo7(){
        setLayout(new FlowLayout());
        setTitle("Example");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        t1=new JTextField();
        add(t1);

        t2=new JTextField(30);
        t2.setToolTipText("Enter name");
        add(t2);

        t3 = new JTextField("NIET",30);
        add(t3);
        jp = new JPasswordField(30);
        jp.setToolTipText("Enter Password");
        add(jp);

    }
    public static void main(String[] args) {
        Demo7 obj = new Demo7();
        obj.setVisible(true);
        obj.setSize(600,600);
    }
}
