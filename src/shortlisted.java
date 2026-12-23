import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class shortlisted extends JFrame {
    JTextArea display;
    JButton back;

    static final String url = "jdbc:mysql://localhost:3306/user_db";
    static final String user = "root";
    static final String pass = "root";

    public shortlisted() {
        setTitle("Shortlisted Candidates");
        setSize(700, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        display = new JTextArea();
        display.setEditable(false);
        add(new JScrollPane(display), BorderLayout.CENTER);

        back = new JButton("Back to Dashboard");
        add(back, BorderLayout.SOUTH);

        back.addActionListener(e -> {
            dispose();
            new Dashboard().setVisible(true);
        });
        display.setText("");
        String sql="select candidate_name,skills from shortlisted_candidates order by shortlisted_id DESC";
        try(Connection con=DriverManager.getConnection(url,user,pass);
        PreparedStatement smt=con.prepareStatement(sql);
        ResultSet rs=smt.executeQuery()){
            boolean found=false;
            int count=1;
            while(rs.next()){
                found=true;
                String name=rs.getString("candidate_name");
                String skills=rs.getString("skills");
                display.append(count+"Name: "+name+"| Skills "+skills+"\n");
                count++;
            }
            if(!found){
                display.setText("No Shortlisted candidates found");
            }
        }
        catch(Exception ex){
            System.out.print("Error "+ex.getMessage());
        }

    }
}