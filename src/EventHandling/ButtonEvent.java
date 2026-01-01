package EventHandling;
import GUI.LoginForm;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
class ButtonEvent extends JFrame implements ActionListener {
    JButton b1,b2;
    public ButtonEvent(){
        setTitle("Button Event");
        setLayout(new FlowLayout());

        b1 = new JButton("First Event");
        b1.setMnemonic('F');
        add(b1);

        b2 = new JButton("Second Event");
        b2.setMnemonic('S');
        add(b2);

        b1.addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==b1){
            System.out.println("First Button Clicked");
            LoginForm obj = new LoginForm();
            obj.setVisible(true);
            obj.setSize(600, 600);
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        ButtonEvent obj = new ButtonEvent();
        obj.setVisible(true);
        obj.setSize(900,900);
    }
}
