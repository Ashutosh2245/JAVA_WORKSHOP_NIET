package GUI;
import javax.swing.*;
import java.awt.*;

class FormDemo1  extends JFrame{
    public FormDemo1(){
        setTitle("Application Form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    public static void main(String[] args) {
        FormDemo obj = new FormDemo();
        obj.setVisible(true);
        obj.setSize(300,300);
        obj.setLocation(300,200);
        //obj.setTitle("Application Form..");
        obj.setBackground(Color.red);
    }
}

