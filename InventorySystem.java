import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class InventorySystem extends JFrame {
    JTextField id,name,qty,price;
    JComboBox<String> cat;
    JTable table; DefaultTableModel m; Connection con;

    public InventorySystem(){
        setTitle("Inventory"); setSize(600,480); setLayout(null);

        id=new JTextField(); id.setBounds(20,20,50,25); add(id);
        name=new JTextField(); name.setBounds(80,20,100,25); add(name);
        qty=new JTextField(); qty.setBounds(190,20,60,25); add(qty);
        price=new JTextField(); price.setBounds(260,20,70,25); add(price);
        cat=new JComboBox<>(new String[]{"Electronics","Food","Clothing"});
        cat.setBounds(340,20,140,25); add(cat);

        JButton add=new JButton("Add"); add.setBounds(20,60,80,25); add(add);
        JButton upd=new JButton("Update"); upd.setBounds(110,60,90,25); add(upd);
        JButton del=new JButton("Delete"); del.setBounds(210,60,90,25); add(del);
        JButton view=new JButton("View"); view.setBounds(310,60,80,25); add(view);

        m=new DefaultTableModel(new String[]{"ID","Name","Qty","Price","Category"},0);
        table=new JTable(m);
        add(new JScrollPane(table)).setBounds(20,100,540,320);

        try{ con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db","root","your_password"); }
        catch(Exception e){}

        add.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "INSERT INTO products(name,quantity,price,category) VALUES(?,?,?,?)");
                pst.setString(1,name.getText());
                pst.setInt(2,Integer.parseInt(qty.getText()));
                pst.setDouble(3,Double.parseDouble(price.getText()));
                pst.setString(4,cat.getSelectedItem().toString());
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        view.addActionListener(e->{
            try{
                ResultSet rs=con.createStatement().executeQuery("SELECT * FROM products");
                m.setRowCount(0);
                while(rs.next()){
                    m.addRow(new Object[]{rs.getInt(1),rs.getString(2),
                        rs.getInt(3),rs.getDouble(4),rs.getString(5)});
                }
            }catch(Exception ex){}
        });

        upd.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "UPDATE products SET name=?,quantity=?,price=?,category=? WHERE id=?");
                pst.setString(1,name.getText());
                pst.setInt(2,Integer.parseInt(qty.getText()));
                pst.setDouble(3,Double.parseDouble(price.getText()));
                pst.setString(4,cat.getSelectedItem().toString());
                pst.setInt(5,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        del.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "DELETE FROM products WHERE id=?");
                pst.setInt(1,Integer.parseInt(id.getText()));
                pst.executeUpdate();
            }catch(Exception ex){}
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] a){ new InventorySystem(); }
}