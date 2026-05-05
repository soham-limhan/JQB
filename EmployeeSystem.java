import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class EmployeeSystem extends JFrame {
    JTextField id,name,dept,salary; JLabel total;
    JTable table; DefaultTableModel m; Connection con;

    public EmployeeSystem(){
        setTitle("Employees"); setSize(600,450); setLayout(null);

        id=new JTextField(); id.setBounds(20,20,50,25); add(id);
        name=new JTextField(); name.setBounds(80,20,100,25); add(name);
        dept=new JTextField(); dept.setBounds(190,20,100,25); add(dept);
        salary=new JTextField(); salary.setBounds(300,20,80,25); add(salary);

        JButton add=new JButton("Add"); add.setBounds(20,60,80,25); add(add);
        JButton view=new JButton("View"); view.setBounds(110,60,80,25); add(view);
        JButton upd=new JButton("Update"); upd.setBounds(200,60,90,25); add(upd);
        JButton del=new JButton("Delete"); del.setBounds(300,60,90,25); add(del);

        m=new DefaultTableModel(new String[]{"ID","Name","Dept","Salary"},0);
        table=new JTable(m);
        add(new JScrollPane(table)).setBounds(20,100,540,260);

        total=new JLabel("Total: 0"); total.setBounds(20,370,200,30); add(total);

        try{ con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/emp_db","root","your_password"); }
        catch(Exception e){}

        add.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "INSERT INTO employees(name,department,salary) VALUES(?,?,?)");
                pst.setString(1,name.getText());
                pst.setString(2,dept.getText());
                pst.setDouble(3,Double.parseDouble(salary.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        view.addActionListener(e->{
            try{
                ResultSet rs=con.createStatement().executeQuery("SELECT * FROM employees");
                m.setRowCount(0);
                double t=0;
                while(rs.next()){
                    double s=rs.getDouble("salary");
                    m.addRow(new Object[]{rs.getInt(1),rs.getString(2),
                        rs.getString(3),s});
                    t+=s;
                }
                total.setText("Total: "+t);
            }catch(Exception ex){}
        });

        upd.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "UPDATE employees SET name=?,department=?,salary=? WHERE id=?");
                pst.setString(1,name.getText());
                pst.setString(2,dept.getText());
                pst.setDouble(3,Double.parseDouble(salary.getText()));
                pst.setInt(4,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        del.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "DELETE FROM employees WHERE id=?");
                pst.setInt(1,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] a){ new EmployeeSystem(); }
}