import javax.swing.*;
import java.sql.*;

public class ComboDB extends JFrame {
    JComboBox<String> combo; Connection con;

    public ComboDB(){
        setTitle("Combo DB"); setSize(300,200); setLayout(null);

        combo=new JComboBox<>();
        combo.setBounds(60,60,150,25); add(combo);

        try{
            con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/combo_db","root","your_password");
            ResultSet rs=con.createStatement()
                .executeQuery("SELECT name FROM departments");
            while(rs.next()){
                combo.addItem(rs.getString(1));
            }
        }catch(Exception e){e.printStackTrace();}

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] a){ new ComboDB(); }
}