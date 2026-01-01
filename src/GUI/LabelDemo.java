package GUI;
import java.awt.*;
class LabelDemo extends Frame{
    Label lblfirst, lbllast;
    Font f1;
    public LabelDemo(){
        setTitle("Label Example");

        FlowLayout f = new FlowLayout();
        setLayout(f);
        lblfirst = new Label("First Name: ");
        add(lblfirst);

        f1 = new Font("Serif",Font.BOLD+Font.ITALIC+Font.PLAIN,25);
        lbllast = new Label("Last Name: ");
        lbllast.setFont(f1);
        add(lbllast);

        lbllast = new Label("Last Name: ");
        add(lbllast);
    }

    public static void main(String[] args) {
        LabelDemo obj = new LabelDemo();
        obj.setVisible(true);
        obj.setSize(300,300);
        obj.setLocation(300,200);
    }
}
