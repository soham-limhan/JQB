import javax.swing.*;
import java.sql.*;

public class LoginSystem extends JFrame {
    JTextField user; JPasswordField pass;

    public LoginSystem() {
        setTitle("Login"); setSize(300,200); setLayout(null);

        JLabel l1=new JLabel("User"); l1.setBounds(20,20,80,25); add(l1);
        user=new JTextField(); user.setBounds(100,20,120,25); add(user);

        JLabel l2=new JLabel("Pass"); l2.setBounds(20,60,80,25); add(l2);
        pass=new JPasswordField(); pass.setBounds(100,60,120,25); add(pass);

        JButton login=new JButton("Login");
        login.setBounds(100,100,100,30); add(login);

        login.addActionListener(e->{
            try(Connection con=DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/login_db","root","your_password")){
                PreparedStatement pst=con.prepareStatement(
                    "SELECT * FROM users WHERE username=? AND password=?");
                pst.setString(1,user.getText());
                pst.setString(2,new String(pass.getPassword()));
                ResultSet rs=pst.executeQuery();

                if(rs.next()){
                    JOptionPane.showMessageDialog(this,"Login Success");
                    new JFrame("Dashboard"){{
                        setSize(250,150); add(new JLabel("Welcome!",SwingConstants.CENTER));
                        setVisible(true);
                    }};
                }else{
                    JOptionPane.showMessageDialog(this,"Invalid Credentials");
                }
            }catch(Exception ex){ex.printStackTrace();}
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] a){ new LoginSystem(); }
}