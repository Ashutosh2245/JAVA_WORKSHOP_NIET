package GUI;
import javax.swing.*;
class Demo12 extends JFrame{
    JTextArea tx;
    JScrollPane js;
    public Demo12(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        tx = new JTextArea();
        js = new JScrollPane();
        js.setViewportView(tx);
        js.setBounds(40,100,250,150);
        tx.setToolTipText("Enter feedback");
        add(js);
    }
    public static void main(String[] args) {
        Demo12 obj = new Demo12();
        obj.setVisible(true);
        obj.setSize(600,600);
    }
}
