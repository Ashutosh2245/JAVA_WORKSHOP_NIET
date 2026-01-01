package EventHandling;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class MouseListenerExample extends JFrame implements MouseListener {
    JLabel label;
    public MouseListenerExample(){
        setTitle("MouseListener Example");
        setSize(600,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        label = new JLabel("Click or move mouse here");
        Font f = new Font("Arial Black", Font.BOLD,20);
        label.setBounds(100,100,400,60);
        label.setFont(f);
        add(label);

        this.addMouseListener(this);
    }
    public void mouseClicked(MouseEvent e){
        label.setText("Mouse clicked at (" +e.getX()+","+e.getY()+")");
    }
    public void mousePressed(MouseEvent e){
        label.setText("Mouse Pressed");
    }
    public void mouseReleased(MouseEvent e){
        label.setText("Mouse Released");
    }
    public void mouseEntered(MouseEvent e){
        label.setText("Mouse Entered");
    }
    public void mouseExited(MouseEvent e){
        label.setText("Mouse Exited");
    }

    public static void main(String[] args) {
        MouseListenerExample obj = new MouseListenerExample();
        obj.setVisible(true);
        obj.setSize(900,900);
    }

}
