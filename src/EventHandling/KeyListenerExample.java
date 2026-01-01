package EventHandling;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
class KeyListenerExample extends JFrame implements KeyListener {
    JLabel label;
    public KeyListenerExample(){
        label = new JLabel("Press any key: ");
        label.setBounds(100,100,400,100);
        Font f = new Font("Arial Black",Font.BOLD,40);
        label.setFont(f);
        add(label);

        setTitle("KeyListener Example");
        setSize(600,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        addKeyListener(this);
    }
    public void keyTyped(KeyEvent e){
        label.setText("Key Typed: "+e.getKeyChar());
    }
    public void keyPressed(KeyEvent e){
        label.setText("Key Pressed: "+e.getKeyChar());
    }
    public void keyReleased(KeyEvent e){
        label.setText("Key Released: "+e.getKeyChar());
    }

    public static void main(String[] args) {
        KeyListenerExample obj = new KeyListenerExample();
    }
}
