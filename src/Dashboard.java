import javax.swing.*;
import java.awt.*;
 public class Dashboard extends JFrame{
     public Dashboard(){
         setTitle("Recruitment Management System - Dashboard");
         setSize(950,600);
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         setLayout(new BorderLayout());

         JPanel sidebar=new JPanel();
         sidebar.setLayout(new BoxLayout(sidebar,BoxLayout.Y_AXIS));

         JLabel menutitle=new JLabel("Dashboard");
         JButton registration=new JButton("Candidate Registration");
         JButton applications=new JButton("Job Application");
         JButton shortlisted=new JButton("Shortlisted Candidate");
         JButton logout=new JButton("Logout");

         sidebar.add(menutitle);
         sidebar.add(registration);
         sidebar.add(applications);
         sidebar.add(shortlisted);
         sidebar.add(logout);

         add(sidebar, BorderLayout.WEST);

         JPanel mainpanel=new JPanel(new BorderLayout());
         JPanel banner=new JPanel();
         JLabel bannerlabel=new JLabel("Build Your Team, find the best for brighter future");
         banner.add(bannerlabel);

         mainpanel.add(banner, BorderLayout.NORTH);
         JPanel cards=new JPanel(new GridLayout(4,2,10,10));
         cards.add(new JLabel("Total Vacancies "));
         cards.add(new JLabel(" 5 "));
         cards.add(new JLabel("Total Candidatess "));
         cards.add(new JLabel(" 24 "));
         cards.add(new JLabel("Total Applications "));
         cards.add(new JLabel(" 18 "));
         cards.add(new JLabel("Shortlisted "));
         cards.add(new JLabel("6 "));

         mainpanel.add(cards, BorderLayout.CENTER);
         add(mainpanel, BorderLayout.CENTER);

         registration.addActionListener(e ->{
             JOptionPane.showMessageDialog(this,"Redirecting to candidate registration form");
             dispose();
             new registration().setVisible(true);

         });
         applications.addActionListener(e ->{
             JOptionPane.showMessageDialog(this,"Redirecting to job applications");
             dispose();
             new Application().setVisible(true);
         });
         shortlisted.addActionListener(e->{
             JOptionPane.showMessageDialog(this,"Redirecting to Shortlisted candidates");
             dispose();
             new shortlisted().setVisible(true);
         });
         logout.addActionListener(e->{
             int confirm=JOptionPane.showConfirmDialog(
               this,"Are you sure you want to logout",
               "Logout Confirmation",
               JOptionPane.YES_NO_OPTION
             );
             if(confirm==JOptionPane.YES_OPTION){
                 dispose();
                 new login().setVisible(true);
             }
         });
     }


 }