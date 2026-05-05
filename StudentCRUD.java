import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class StudentCRUD extends JFrame {
    JTextField id,name,course;
    JTable table; DefaultTableModel m;
    Connection con;

    public StudentCRUD() {
        setTitle("Students"); setSize(520,420); setLayout(null);

        id=new JTextField(); id.setBounds(20,20,50,25); add(id);
        name=new JTextField(); name.setBounds(80,20,120,25); add(name);
        course=new JTextField(); course.setBounds(210,20,120,25); add(course);

        JButton add=new JButton("Add"); add.setBounds(20,60,80,25); add(add);
        JButton upd=new JButton("Update"); upd.setBounds(110,60,90,25); add(upd);
        JButton del=new JButton("Delete"); del.setBounds(210,60,90,25); add(del);
        JButton view=new JButton("View"); view.setBounds(310,60,80,25); add(view);

        m=new DefaultTableModel(new String[]{"ID","Name","Course"},0);
        table=new JTable(m);
        add(new JScrollPane(table)).setBounds(20,100,460,260);

        try{ con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db","root","your_password"); }
        catch(Exception e){}

        add.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "INSERT INTO students(name,course) VALUES(?,?)");
                pst.setString(1,name.getText());
                pst.setString(2,course.getText());
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        view.addActionListener(e->{
            try{
                ResultSet rs=con.createStatement().executeQuery("SELECT * FROM students");
                m.setRowCount(0);
                while(rs.next()){
                    m.addRow(new Object[]{rs.getInt(1),rs.getString(2),rs.getString(3)});
                }
            }catch(Exception ex){}
        });

        upd.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "UPDATE students SET name=?,course=? WHERE id=?");
                pst.setString(1,name.getText());
                pst.setString(2,course.getText());
                pst.setInt(3,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        del.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "DELETE FROM students WHERE id=?");
                pst.setInt(1,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] a){ new StudentCRUD(); }
}