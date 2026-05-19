import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Online Voting System");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Online Voting System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton adminBtn = new JButton("Admin Login");
        JButton voterBtn = new JButton("Voter Login");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(adminBtn, gbc);

        gbc.gridy = 2;
        panel.add(voterBtn, gbc);

        adminBtn.addActionListener(e -> {
            new AdminLogin();
            dispose();
        });

        voterBtn.addActionListener(e -> {
            new VoterLogin();
            dispose();
        });

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
