import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class VoterLogin extends JFrame {

    JTextField nameField, voterIdField;

    public VoterLogin() {

        setTitle("Voter Login");
        setSize(400, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Voter Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        nameField = new JTextField(15);
        voterIdField = new JTextField(15);
        JButton loginBtn = new JButton("Login");

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        panel.add(nameField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Voter ID:"), gbc);

        gbc.gridx = 1;
        panel.add(voterIdField, gbc);

        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);

        loginBtn.addActionListener(e -> login());

        add(panel);
        setVisible(true);
    }

    private void login() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM voters WHERE voter_id=? AND name=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, voterIdField.getText());
            pst.setString(2, nameField.getText());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                if (rs.getBoolean("has_voted")) {
                    JOptionPane.showMessageDialog(this, "You already voted!");
                } else {
                    new VoterDashboard(voterIdField.getText());
                    dispose();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Voter");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
