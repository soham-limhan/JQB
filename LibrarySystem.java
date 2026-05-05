import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class LibrarySystem extends JFrame {
    JTextField id,title,author,isbn,qty,search;
    JTable table; DefaultTableModel m; Connection con;

    public LibrarySystem(){
        setTitle("Library"); setSize(600,450); setLayout(null);

        id=new JTextField(); id.setBounds(20,20,50,25); add(id);
        title=new JTextField(); title.setBounds(80,20,100,25); add(title);
        author=new JTextField(); author.setBounds(190,20,100,25); add(author);
        isbn=new JTextField(); isbn.setBounds(300,20,100,25); add(isbn);
        qty=new JTextField(); qty.setBounds(410,20,60,25); add(qty);

        JButton add=new JButton("Add"); add.setBounds(20,60,80,25); add(add);
        JButton upd=new JButton("Update"); upd.setBounds(110,60,90,25); add(upd);
        JButton del=new JButton("Delete"); del.setBounds(210,60,90,25); add(del);

        search=new JTextField(); search.setBounds(310,60,100,25); add(search);
        JButton srch=new JButton("Search"); srch.setBounds(420,60,90,25); add(srch);

        m=new DefaultTableModel(new String[]{"ID","Title","Author","ISBN","Qty"},0);
        table=new JTable(m);
        add(new JScrollPane(table)).setBounds(20,100,540,300);

        try{ con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db","root","your_password"); }
        catch(Exception e){}

        add.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "INSERT INTO books(title,author,isbn,quantity) VALUES(?,?,?,?)");
                pst.setString(1,title.getText());
                pst.setString(2,author.getText());
                pst.setString(3,isbn.getText());
                pst.setInt(4,Integer.parseInt(qty.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        srch.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "SELECT * FROM books WHERE title LIKE ? OR author LIKE ?");
                pst.setString(1,"%"+search.getText()+"%");
                pst.setString(2,"%"+search.getText()+"%");
                ResultSet rs=pst.executeQuery();
                m.setRowCount(0);
                while(rs.next()){
                    m.addRow(new Object[]{rs.getInt(1),rs.getString(2),rs.getString(3),
                        rs.getString(4),rs.getInt(5)});
                }
            }catch(Exception ex){}
        });

        upd.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "UPDATE books SET title=?,author=?,isbn=?,quantity=? WHERE id=?");
                pst.setString(1,title.getText());
                pst.setString(2,author.getText());
                pst.setString(3,isbn.getText());
                pst.setInt(4,Integer.parseInt(qty.getText()));
                pst.setInt(5,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        del.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "DELETE FROM books WHERE id=?");
                pst.setInt(1,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] a){ new LibrarySystem(); }
}