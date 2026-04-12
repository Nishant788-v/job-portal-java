package jobportal;

import java.awt.*;
import java.util.List;
import javax.swing.*;

public class JobPortalGUI extends JFrame {

    private List<Candidate> candidates;
    private List<Company> companies;

    private JTextArea displayArea;

    public JobPortalGUI() {

        candidates = JobPortal.loadCandidates();
        companies = JobPortal.loadCompanies();

        setTitle("Job Portal System");
        setSize(650, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // ===== TITLE =====
        JLabel title = new JLabel("JOB PORTAL SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(title, BorderLayout.NORTH);

        // ===== LEFT PANEL =====
        JPanel panel = new JPanel(new GridLayout(6, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(40, 40, 60));

        Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

        JButton addCandidate = new JButton("Add Candidate");
        JButton addCompany = new JButton("Add Company");
        JButton viewCandidates = new JButton("View Candidates");
        JButton viewCompanies = new JButton("View Companies");
        JButton checkEligibility = new JButton("Check Eligibility");
        JButton clearScreen = new JButton("Clear Screen");

        JButton[] buttons = {addCandidate, addCompany, viewCandidates, viewCompanies, checkEligibility, clearScreen};

        for (JButton btn : buttons) {
            btn.setFont(btnFont);
            btn.setBackground(new Color(60, 120, 200));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1, true));

            // 🔥 Hover Effect
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(100, 149, 237));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(60, 120, 200));
                }
            });

            panel.add(btn);
        }

        add(panel, BorderLayout.WEST);

        // ===== DISPLAY AREA =====
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        displayArea.setBackground(new Color(245, 245, 245));
        displayArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        displayArea.setEditable(false);
        displayArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(scrollPane, BorderLayout.CENTER);

        // ===== SUBTITLE =====
        JLabel subtitle = new JLabel("Manage Candidates & Companies");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setHorizontalAlignment(JLabel.CENTER);
        add(subtitle, BorderLayout.SOUTH);

        // ================= BUTTON ACTIONS =================

        // Add Candidate
        addCandidate.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID"));
                String name = JOptionPane.showInputDialog("Enter Name");
                int yop = Integer.parseInt(JOptionPane.showInputDialog("Enter YOP"));
                int per = Integer.parseInt(JOptionPane.showInputDialog("Enter %"));

                candidates.add(new Candidate(id, name, yop, per));
                JobPortal.saveCandidates(candidates);

                JOptionPane.showMessageDialog(this, "Candidate Added!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });

        // Add Company
        addCompany.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Company ID"));
                String name = JOptionPane.showInputDialog("Enter Company Name");
                int yop = Integer.parseInt(JOptionPane.showInputDialog("Eligible YOP"));
                int per = Integer.parseInt(JOptionPane.showInputDialog("Min %"));

                companies.add(new Company(id, name, yop, per));
                JobPortal.saveCompanies(companies);

                JOptionPane.showMessageDialog(this, "Company Added!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });

        // View Candidates
        viewCandidates.addActionListener(e -> {
            displayArea.setText("=== Candidates ===\n\n");
            for (Candidate c : candidates) {
                displayArea.append(c + "\n");
            }
        });

        // View Companies
        viewCompanies.addActionListener(e -> {
            displayArea.setText("=== Companies ===\n\n");
            for (Company c : companies) {
                displayArea.append(c + "\n");
            }
        });

        // Check Eligibility
        checkEligibility.addActionListener(e -> {
            displayArea.setText("=== Eligible Candidates ===\n");

            for (Company comp : companies) {
                displayArea.append("\nCompany: " + comp.getCompname() + "\n");

                List<Candidate> eligible = JobPortal.getEligibleCandidates(candidates, comp);

                if (eligible.isEmpty()) {
                    displayArea.append("No eligible candidates\n");
                } else {
                    for (Candidate c : eligible) {
                        displayArea.append(c + "\n");
                    }
                }
            }
        });

        // Clear Screen
        clearScreen.addActionListener(e -> displayArea.setText(""));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new JobPortalGUI();
    }
}