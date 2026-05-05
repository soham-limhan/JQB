import javax.swing.*;

public class MenuBarExample extends JFrame {
    public MenuBarExample(){
        setTitle("Menu"); setSize(400,300);

        JMenuBar bar=new JMenuBar();

        JMenu file=new JMenu("File");
        JMenuItem n=new JMenuItem("New");
        JMenuItem o=new JMenuItem("Open");
        JMenuItem x=new JMenuItem("Exit");

        n.addActionListener(e->msg("New"));
        o.addActionListener(e->msg("Open"));
        x.addActionListener(e->System.exit(0));

        file.add(n); file.add(o); file.add(x);

        JMenu edit=new JMenu("Edit");
        JMenuItem cut=new JMenuItem("Cut");
        JMenuItem copy=new JMenuItem("Copy");
        JMenuItem paste=new JMenuItem("Paste");

        cut.addActionListener(e->msg("Cut"));
        copy.addActionListener(e->msg("Copy"));
        paste.addActionListener(e->msg("Paste"));

        edit.add(cut); edit.add(copy); edit.add(paste);

        bar.add(file); bar.add(edit);
        setJMenuBar(bar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    void msg(String s){ JOptionPane.showMessageDialog(this, s+" Clicked"); }
    public static void main(String[] a){ new MenuBarExample(); }
}