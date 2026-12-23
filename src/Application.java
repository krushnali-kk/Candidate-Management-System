import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Application extends JFrame{
    JTextField search;
    JButton searchbtn,shortlisted,interview,reject,back;
    JTable table;
    DefaultTableModel tableModel;

    static final String url = "jdbc:mysql://localhost:3306/user_db";
    static final String user = "root";
    static final String pass = "root";

    public Application(){
        setTitle("Job Application");
        setSize(800,450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        search = new JTextField(25);
        searchbtn = new JButton("Search");

        searchPanel.add(new JLabel("Search by Skills:"));
        searchPanel.add(search);
        searchPanel.add(searchbtn);

        add(searchPanel, BorderLayout.NORTH);

        String[] columns = {"Candidate ID", "Job Title", "Candidate", "Skills", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        shortlisted = new JButton("Shortlist");
        interview = new JButton("Schedule Interview");
        reject = new JButton("Reject");
        back = new JButton("Back to Dashboard");

        buttonPanel.add(shortlisted);
        buttonPanel.add(interview);
        buttonPanel.add(reject);
        buttonPanel.add(back);
        add(buttonPanel, BorderLayout.SOUTH);

        searchbtn.addActionListener(e->{
            String skillsql=search.getText().trim();
            tableModel.setRowCount(0);
            String sql="select candidate_id,qualification,name,skills from candidates where skills like ?";
            try(Connection con=DriverManager.getConnection(url,user,pass);
            PreparedStatement smt=con.prepareStatement(sql)){
                smt.setString(1,"%"+skillsql+"%");
                ResultSet rs=smt.executeQuery();
                while(rs.next()){
                    Object[] row={
                      rs.getInt("candidate_id"),
                            rs.getString("qualification"),
                            rs.getString("name"),
                            rs.getString("skills"),
                    };
                    tableModel.addRow(row);
                }
                if (tableModel.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(this, "No candidates found with skill: " + skillsql);
                }
            }
            catch(Exception ex){
                System.out.println("Error "+ex.getMessage());
            }

        });
        shortlisted.addActionListener(e->{
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a candidate from the table first.");
                return;
            }

            String candidateName = (String) tableModel.getValueAt(selectedRow, 2);
            String skills = (String) tableModel.getValueAt(selectedRow, 3);

            String sql = "INSERT INTO shortlisted_candidates (candidate_name, skills) VALUES (?, ?)";

            try (Connection conn = DriverManager.getConnection(url,user,pass);
                 PreparedStatement pst = conn.prepareStatement(sql)) {

                pst.setString(1, candidateName);
                pst.setString(2, skills);

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    tableModel.setValueAt("Shortlisted", selectedRow, 4);
                    JOptionPane.showMessageDialog(this, candidateName + " has been added to Shortlisted Candidates.");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        });
        try {


            interview.addActionListener(e -> {
                JOptionPane.showMessageDialog(this, "Interbiew SCheduled...Date,time and other details will be mailed ");

            });
            reject.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to reject",
                        "Confirm",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    JOptionPane.showMessageDialog(this, "Candidate has been rejected");
                }
            });
            back.addActionListener(e->{
                dispose();
                new Dashboard().setVisible(true);
            });

        }
        catch(Exception ex){
            System.out.println("Error: "+ex.getMessage());
        }
    }
}
