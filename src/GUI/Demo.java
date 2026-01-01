package GUI;
import java.awt.*;
class Demo extends Frame{
    TextField t1,t2,t3,t4,t5;
    public Demo(){
        setTitle("Example: ");

        setLayout(new FlowLayout());
        t1 = new TextField();
        add(t1);

        t2 = new TextField(20);
        add(t2);

        t3 = new TextField("NIET");
        add(t3);

        t4 = new TextField("NIET",50);
        add(t4);

        t5 = new TextField(30);
        t5.setEchoChar('?');
        add(t5);
    }

    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.setVisible(true);
        obj.setSize(600,700);
    }

}
