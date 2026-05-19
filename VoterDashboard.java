import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class VoterDashboard extends JFrame {

    private String voterId;
    private ButtonGroup group;
    private ArrayList<Integer> candidateIds;

    public VoterDashboard(String voterId) {

        this.voterId = voterId;

        setTitle("Cast Your Vote");
        setSize(500,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10,10));
        
        JLabel title = new JLabel("Select Your Candidate", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10,30,10,30));

        group = new ButtonGroup();
        candidateIds = new ArrayList<>();

        loadCandidates(centerPanel);

        JScrollPane scrollPane = new JScrollPane(centerPanel);
        add(scrollPane, BorderLayout.CENTER);

        JButton voteBtn = new JButton("Cast Vote");
        voteBtn.setPreferredSize(new Dimension(150,40));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10,10,20,10));
        bottomPanel.add(voteBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        voteBtn.addActionListener(e -> castVote());

        setVisible(true);
    }

    private void loadCandidates(JPanel panel) {
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM candidates");

            while (rs.next()) {
                JRadioButton rb = new JRadioButton(
                        rs.getString("name") + " (" +
                        rs.getString("party") + ")"
                );
                rb.setFont(new Font("Arial", Font.PLAIN, 14));
                group.add(rb);
                panel.add(rb);
                panel.add(Box.createVerticalStrut(10));
                candidateIds.add(rs.getInt("candidate_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void castVote() {
        try {

            int index = -1;
            int i = 0;

            for (AbstractButton btn : java.util.Collections.list(group.getElements())) {
                if (btn.isSelected()) {
                    index = i;
                    break;
                }
                i++;
            }

            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Please select a candidate");
                return;
            }

            int candidateId = candidateIds.get(index);

            Connection con = DBConnection.getConnection();
            con.setAutoCommit(false);

            PreparedStatement pst1 = con.prepareStatement(
                    "UPDATE candidates SET vote_count = vote_count + 1 WHERE candidate_id=?");
            pst1.setInt(1, candidateId);
            pst1.executeUpdate();

            PreparedStatement pst2 = con.prepareStatement(
                    "UPDATE voters SET has_voted = TRUE WHERE voter_id=?");
            pst2.setString(1, voterId);
            pst2.executeUpdate();

            con.commit();

            JOptionPane.showMessageDialog(this, "Vote Cast Successfully");
            new MainFrame();
            dispose();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
