package GUI;
import javax.swing.*;
class Demo13 extends JFrame{
    JMenuBar mb;
    JMenu file, edit;
    JMenuItem new1, open, save, exit, cut, copy,paste;
    JSeparator jt;

    public Demo13(){
        mb = new JMenuBar();
        file = new JMenu("File");
        new1 = new JMenuItem("New");
        open = new JMenuItem("Open");
        jt = new JSeparator();
        save = new JMenuItem("Save");
        exit = new JMenuItem("Exit");
        file.add(new1);
        file.add(open);
        file.add(jt);
        file.add(save);
        file.add(exit);
        mb.add(file);

        edit = new JMenu("Edit");
        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");
        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        mb.add(edit);
        setJMenuBar(mb);

    }

    public static void main(String[] args) {
        Demo13 obj = new Demo13();
        obj.setVisible(true);
        obj.setSize(600,600);
    }
}
