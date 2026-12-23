
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class registration extends JFrame {
    JTextField Name, Email, Phone, Qualification, Skills, Experience, Resume;
    JButton file, register, reset, back;

    static final String url = "jdbc:mysql://localhost:3306/user_db";
    static final String user = "root";
    static final String pass = "root";

    public registration() {
        setTitle("Candidate Registration");
        setSize(500, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));

        Name = new JTextField();
        Email = new JTextField();
        Phone = new JTextField();
        Qualification = new JTextField();
        Skills = new JTextField();
        Experience = new JTextField();
        Resume = new JTextField();
        Resume.setEditable(false);
        file=new JButton("Choose File");

        JPanel resumepanel=new JPanel(new BorderLayout(5,0));
        resumepanel.add(Resume);
        resumepanel.add(file);

        form.add(new JLabel("Name: "));
        form.add(Name);

        form.add(new JLabel("Email: "));
        form.add(Email);

        form.add(new JLabel("Phone: "));
        form.add(Phone);

        form.add(new JLabel("Qualification: "));
        form.add(Qualification);

        form.add(new JLabel("Skills:"));
        form.add(Skills);

        form.add(new JLabel("Experience:"));
        form.add(Experience);

        form.add(new JLabel("Resume:"));
        form.add(resumepanel);

        add(form, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        register = new JButton("Register");
        reset = new JButton("Reset");
        back = new JButton("Back to Dashboard");

        buttonPanel.add(register);
        buttonPanel.add(reset);
        buttonPanel.add(back);
        add(buttonPanel,BorderLayout.SOUTH);

        file.addActionListener(e->{
            JFileChooser f=new JFileChooser();
            int result=f.showOpenDialog(this);
            if(result==JFileChooser.APPROVE_OPTION){
                File select=f.getSelectedFile();
                Resume.setText(select.getAbsolutePath());
            }
        });
        register.addActionListener(e->{
            String name=Name.getText().trim();
            String email=Email.getText().trim();
            String phone=Phone.getText().trim();
            String qualification=Qualification.getText().trim();
            String skills=Skills.getText().trim();
            String experience=Experience.getText().trim();
            String resume=Resume.getText().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() ||
                    qualification.isEmpty() || skills.isEmpty() || experience.isEmpty() || resume.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields and choose a resume file.");
                return;
            }
            String sql ="insert into candidates(name,email,phone,qualification,skills,experience,resume_path) values(?,?,?,?,?,?,?)";
            try(Connection con=DriverManager.getConnection(url,user,pass);
                PreparedStatement smt=con.prepareStatement(sql)){
                smt.setString(1,name);
                smt.setString(2,email);
                smt.setString(3,phone);
                smt.setString(4,qualification);
                smt.setString(5,skills);
                smt.setString(6,experience);
                smt.setString(7,resume);

                int rows = smt.executeUpdate();
                if(rows>0){
                    JOptionPane.showMessageDialog(this,"Registered Successfully");
                    Name.setText("");
                    Email.setText("");
                    Phone.setText("");
                    Qualification.setText("");
                    Skills.setText("");
                    Experience.setText("");
                    Resume.setText("");
                }

            }
            catch(Exception ex){
                System.out.println("Error: "+ex.getMessage());
            }
        });
        reset.addActionListener(e->{
            Name.setText("");
            Email.setText("");
            Phone.setText("");
            Qualification.setText("");
            Skills.setText("");
            Experience.setText("");
            Resume.setText("");
        });
        back.addActionListener(e->{
            dispose();
            new Dashboard().setVisible(true);
        });
    }

}