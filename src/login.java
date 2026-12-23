import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class login extends JFrame implements ActionListener{
    JTextField name;
    JPasswordField password;
    JButton login,register;

    static final String url="jdbc:mysql://localhost:3306/user_db";
    static final String user="root";
    static final String pass="root";

    public login(){
        setTitle("Login Form");
        setSize(320,200);
        setLayout(new GridLayout(3,2,10,10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel(" USername "));
        name=new JTextField();
        add(name);

        add(new JLabel(" Password "));
        password=new JPasswordField();
        add(password);

        login=new JButton("Login");
        register=new JButton("Register");
        add(login);
        add(register);
        login.addActionListener(this);
        register.addActionListener(this);

        setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        String username=name.getText();
        String p=new String(password.getPassword());
        try(Connection con=DriverManager.getConnection(url,user,pass)){
            if(e.getSource()==login){
                String sql="select * from users where username=? and password=?";
                PreparedStatement smt=con.prepareStatement(sql);
                smt.setString(1,username);
                smt.setString(2,p);

                ResultSet rs=smt.executeQuery();
                if(rs.next()){
                    JOptionPane.showMessageDialog(this,"Login Successfull! welcome, "+username);
                    dispose();
                    new Dashboard().setVisible(true);
                }
                else{
                    JOptionPane.showMessageDialog(this,"Invalid username or password");
                }
            }
            else if(e.getSource()==register){
                String sql="insert into users(username,password) values(?,?)";
                PreparedStatement smt=con.prepareStatement(sql);
                smt.setString(1,username);
                smt.setString(2,p);
                smt.executeUpdate();
                JOptionPane.showMessageDialog(this,"User Registered Successfully!");
                name.setText("");
                password.setText("");

            }
        }
        catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Error"+ex.getMessage());
        }

    }
    public static void main(String[] args){
        new login();
    }

}
