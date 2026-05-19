import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AdminDashboard extends JFrame {

    private JTextField candidateName, candidateParty;
    private JTextField voterId, voterName;
    private JTextArea resultArea;

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout(15,15));

        JLabel title = new JLabel("Admin Dashboard", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1,2,20,20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

        centerPanel.add(createCandidatePanel());
        centerPanel.add(createVoterPanel());

        add(centerPanel, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(new BorderLayout(10,10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));

        JButton viewResultBtn = new JButton("View Results");
        JButton logoutBtn = new JButton("Logout");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(viewResultBtn);
        buttonPanel.add(logoutBtn);

        resultArea = new JTextArea(6,50);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);
        
        JButton resetBtn = new JButton("Reset Election");
        buttonPanel.add(resetBtn);
        
        JButton statsBtn = new JButton("Show Statistics");
        buttonPanel.add(statsBtn);

        statsBtn.addActionListener(e -> showStatistics());
        resetBtn.addActionListener(e -> resetElection());
        viewResultBtn.addActionListener(e -> viewResults());
        logoutBtn.addActionListener(e -> {
            new MainFrame();
            dispose();
        });

        setVisible(true);
    }

private JPanel createCandidatePanel() {

    JPanel panel = new JPanel(new GridBagLayout());
    panel.setBorder(BorderFactory.createTitledBorder("Candidate Management"));
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10,10,10,10);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    candidateName = new JTextField(15);
    candidateParty = new JTextField(15);

    JButton addBtn = new JButton("Add Candidate");
    JButton removeBtn = new JButton("Remove Candidate");

    gbc.gridx=0; gbc.gridy=0;
    panel.add(new JLabel("Name:"), gbc);

    gbc.gridx=1;
    panel.add(candidateName, gbc);

    gbc.gridx=0; gbc.gridy=1;
    panel.add(new JLabel("Party:"), gbc);

    gbc.gridx=1;
    panel.add(candidateParty, gbc);

    gbc.gridx=0; gbc.gridy=2;
    panel.add(addBtn, gbc);

    gbc.gridx=1;
    panel.add(removeBtn, gbc);
    
    JButton searchBtn = new JButton("Search");
JButton updateBtn = new JButton("Update");

gbc.gridx=0; gbc.gridy=3;
panel.add(searchBtn, gbc);

gbc.gridx=1;
panel.add(updateBtn, gbc);

searchBtn.addActionListener(e -> searchCandidate());
updateBtn.addActionListener(e -> updateCandidate());

    addBtn.addActionListener(e -> addCandidate());
    removeBtn.addActionListener(e -> removeCandidate());

    return panel;
}

private JPanel createVoterPanel() {

    JPanel panel = new JPanel(new GridBagLayout());
    panel.setBorder(BorderFactory.createTitledBorder("Voter Management"));
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10,10,10,10);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    voterId = new JTextField(15);
    voterName = new JTextField(15);

    JButton addBtn = new JButton("Add Voter");
    JButton removeBtn = new JButton("Remove Voter");

    gbc.gridx=0; gbc.gridy=0;
    panel.add(new JLabel("Voter ID:"), gbc);

    gbc.gridx=1;
    panel.add(voterId, gbc);

    gbc.gridx=0; gbc.gridy=1;
    panel.add(new JLabel("Name:"), gbc);

    gbc.gridx=1;
    panel.add(voterName, gbc);

    gbc.gridx=0; gbc.gridy=2;
    panel.add(addBtn, gbc);

    gbc.gridx=1;
    panel.add(removeBtn, gbc);
    
    JButton searchBtn = new JButton("Search");
JButton updateBtn = new JButton("Update");

gbc.gridx=0; gbc.gridy=3;
panel.add(searchBtn, gbc);

gbc.gridx=1;
panel.add(updateBtn, gbc);

searchBtn.addActionListener(e -> searchVoter());
updateBtn.addActionListener(e -> updateVoter());

    addBtn.addActionListener(e -> addVoter());
    removeBtn.addActionListener(e -> removeVoter());

    return panel;
}

    private void addCandidate() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO candidates(name, party) VALUES (?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, candidateName.getText());
            pst.setString(2, candidateParty.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Candidate Added");
            candidateName.setText("");
            candidateParty.setText("");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addVoter() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO voters(voter_id, name) VALUES (?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, voterId.getText());
            pst.setString(2, voterName.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Voter Added");
            voterId.setText("");
            voterName.setText("");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void removeCandidate() {
    try {
        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM candidates WHERE name=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, candidateName.getText());

        int rows = pst.executeUpdate();

        if(rows > 0){
            JOptionPane.showMessageDialog(this, "Candidate Removed");
        } else {
            JOptionPane.showMessageDialog(this, "Candidate Not Found");
        }

        candidateName.setText("");
        candidateParty.setText("");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    private void removeVoter() {
    try {
        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM voters WHERE voter_id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, voterId.getText());

        int rows = pst.executeUpdate();

        if(rows > 0){
            JOptionPane.showMessageDialog(this, "Voter Removed");
        } else {
            JOptionPane.showMessageDialog(this, "Voter Not Found");
        }

        voterId.setText("");
        voterName.setText("");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
private void searchCandidate() {
    try {
        resultArea.setText("");

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM candidates WHERE name=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, candidateName.getText());

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            resultArea.append("=== Candidate Details ===\n");
            resultArea.append("Name: " + rs.getString("name") + "\n");
            resultArea.append("Party: " + rs.getString("party") + "\n");
            resultArea.append("Votes: " + rs.getInt("vote_count") + "\n");
        } else {
            resultArea.append("Candidate Not Found\n");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    private void updateCandidate() {
    try {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE candidates SET party=? WHERE name=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, candidateParty.getText());
        pst.setString(2, candidateName.getText());

        int rows = pst.executeUpdate();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Candidate Updated");
        } else {
            JOptionPane.showMessageDialog(this, "Candidate Not Found");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
private void searchVoter() {
    try {
        resultArea.setText("");

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM voters WHERE voter_id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, voterId.getText());

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            resultArea.append("=== Voter Details ===\n");
            resultArea.append("Voter ID: " + rs.getString("voter_id") + "\n");
            resultArea.append("Name: " + rs.getString("name") + "\n");
        } else {
            resultArea.append("Voter Not Found\n");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    private void updateVoter() {
    try {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE voters SET name=? WHERE voter_id=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, voterName.getText());
        pst.setString(2, voterId.getText());

        int rows = pst.executeUpdate();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Voter Updated");
        } else {
            JOptionPane.showMessageDialog(this, "Voter Not Found");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
private void showStatistics() {
    try {
        resultArea.setText("");

        Connection con = DBConnection.getConnection();

        ResultSet totalVoters = con.createStatement()
                .executeQuery("SELECT COUNT(*) FROM voters");

        ResultSet totalCandidates = con.createStatement()
                .executeQuery("SELECT COUNT(*) FROM candidates");

        ResultSet votedCount = con.createStatement()
                .executeQuery("SELECT COUNT(*) FROM voters WHERE has_voted = TRUE");

        int voters = 0;
        int candidates = 0;
        int voted = 0;

        if (totalVoters.next()) {
            voters = totalVoters.getInt(1);
        }

        if (totalCandidates.next()) {
            candidates = totalCandidates.getInt(1);
        }

        if (votedCount.next()) {
            voted = votedCount.getInt(1);
        }

        double percentage = 0;
        if (voters > 0) {
            percentage = (voted * 100.0) / voters;
        }

        resultArea.append("=== SYSTEM STATISTICS ===\n");
        resultArea.append("Total Voters: " + voters + "\n");
        resultArea.append("Total Candidates: " + candidates + "\n");
        resultArea.append("Voted: " + voted + "\n");
        resultArea.append("Participation: " + String.format("%.2f", percentage) + "%\n");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    private void resetElection() {
    try {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to reset all votes?",
                "Confirm Reset",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            Connection con = DBConnection.getConnection();

            con.createStatement().executeUpdate(
                    "UPDATE candidates SET vote_count = 0"
            );

            con.createStatement().executeUpdate(
                    "UPDATE voters SET has_voted = FALSE"
            );

            JOptionPane.showMessageDialog(this, "Election Reset Successfully");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

private void viewResults() {
    try {
        resultArea.setText("");

        Connection con = DBConnection.getConnection();

        ResultSet rs = con.createStatement()
                .executeQuery("SELECT * FROM candidates");

        while (rs.next()) {
            resultArea.append(
                    rs.getString("name") + " (" +
                    rs.getString("party") + ") - Votes: " +
                    rs.getInt("vote_count") + "\n"
            );
        }

        resultArea.append("\n");

        ResultSet winner = con.createStatement().executeQuery(
                "SELECT * FROM candidates ORDER BY vote_count DESC LIMIT 1"
        );

        if (winner.next()) {
            resultArea.append("=== WINNER ===\n");
            resultArea.append(
                    winner.getString("name") + " (" +
                    winner.getString("party") + ") with " +
                    winner.getInt("vote_count") + " votes\n"
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
