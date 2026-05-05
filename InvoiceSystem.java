import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class InvoiceSystem extends JFrame {
    JTextField product,price,qty;
    JTable items, invoices;
    DefaultTableModel mItems, mInv; JLabel total;
    Connection con;

    public InvoiceSystem(){
        setTitle("Invoice"); setSize(700,520); setLayout(null);

        product=new JTextField(); product.setBounds(20,20,120,25); add(product);
        price=new JTextField(); price.setBounds(150,20,80,25); add(price);
        qty=new JTextField(); qty.setBounds(240,20,80,25); add(qty);

        JButton add=new JButton("Add Item"); add.setBounds(330,20,110,25); add(add);

        mItems=new DefaultTableModel(new String[]{"Product","Price","Qty","Total"},0);
        items=new JTable(mItems);
        add(new JScrollPane(items)).setBounds(20,60,420,180);

        total=new JLabel("Total: 0"); total.setBounds(20,250,200,30); add(total);
        JButton save=new JButton("Save"); save.setBounds(200,250,100,30); add(save);

        mInv=new DefaultTableModel(new String[]{"ID","Total"},0);
        invoices=new JTable(mInv);
        add(new JScrollPane(invoices)).setBounds(20,290,300,170);

        JButton view=new JButton("View Invoices");
        view.setBounds(350,290,150,30); add(view);

        try{ con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/invoice_db","root","your_password"); }
        catch(Exception e){}

        add.addActionListener(e->{
            double p=Double.parseDouble(price.getText());
            int q=Integer.parseInt(qty.getText());
            double t=p*q;
            mItems.addRow(new Object[]{product.getText(),p,q,t});
            total.setText("Total: "+getTotal());
        });

        save.addActionListener(e->{
            try{
                PreparedStatement pst=con.prepareStatement(
                    "INSERT INTO invoices(total) VALUES(?)");
                pst.setDouble(1,getTotal());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this,"Saved");
                mItems.setRowCount(0); total.setText("Total: 0");
            }catch(Exception ex){}
        });

        view.addActionListener(e->{
            try{
                ResultSet rs=con.createStatement().executeQuery("SELECT * FROM invoices");
                mInv.setRowCount(0);
                while(rs.next()){
                    mInv.addRow(new Object[]{rs.getInt(1),rs.getDouble(2)});
                }
            }catch(Exception ex){}
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    double getTotal(){
        double s=0;
        for(int i=0;i<mItems.getRowCount();i++){
            s+=Double.parseDouble(mItems.getValueAt(i,3).toString());
        }
        return s;
    }
    public static void main(String[] a){ new InvoiceSystem(); }
}