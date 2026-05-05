import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AttendanceSystem extends JFrame {
    JTextField sid,date;
    JComboBox<String> status;
    JTable table; DefaultTableModel m; Connection con;

    public AttendanceSystem(){
        setTitle("Attendance"); setSize(600,450); setLayout(null);

        sid=new JTextField(); sid.setBounds(20,20,100,25); add(sid);
        date=new JTextField(); date.setBounds(130,20,100,25); add(date);
        status=new JComboBox<>(new String[]{"Present","Absent"});
        status.setBounds(240,20,100,25); add(status);

        JButton add=new JButton("Mark"); add.setBounds(350,20,80,25); add(add);
        JButton view=new JButton("View"); view.setBounds(440,20,80,25); add(view);

        m=new DefaultTableModel(new String[]{"ID","Student","Date","Status"},0);
        table=new JTable(m);
        add(new JScrollPane(table)).setBounds(20,70,520,320);

        try{ con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/attendance_db","root","your_password"); }
        catch(Exception e){}

        add.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "INSERT INTO attendance(student_id,date,status) VALUES(?,?,?)");
                pst.setString(1,sid.getText());
                pst.setString(2,date.getText());
                pst.setString(3,status.getSelectedItem().toString());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this,"Marked");
            }catch(Exception ex){}
        });

        view.addActionListener(e->{
            try{
                ResultSet rs=con.createStatement().executeQuery("SELECT * FROM attendance");
                m.setRowCount(0);
                while(rs.next()){
                    m.addRow(new Object[]{rs.getInt(1),rs.getString(2),
                        rs.getString(3),rs.getString(4)});
                }
            }catch(Exception ex){}
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] a){ new AttendanceSystem(); }
}