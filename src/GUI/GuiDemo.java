package GUI;
import java.awt.*;
class FormDemo extends Frame{
    public FormDemo(){
        setTitle("Application Form");
        Color c = new Color(12,60,124);
        setBackground(c);

    }

    public static void main(String[] args) {
        FormDemo obj = new FormDemo();
        obj.setVisible(true);
        obj.setSize(300,300);
        obj.setLocation(300,200);
        //obj.setBackground(Color.blue);
        //obj.setTitle("Application Form..");
        //obj.setForeground(Color.white);
    }
}
