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
        setSize(600, 500);
        setLayout(new BorderLayout());

        // Buttons Panel
        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));

        JButton addCandidate = new JButton("Add Candidate");
        JButton addCompany = new JButton("Add Company");
        JButton viewCandidates = new JButton("View Candidates");
        JButton viewCompanies = new JButton("View Companies");
        JButton checkEligibility = new JButton("Check Eligibility");
        JButton clearScreen = new JButton("Clear Screen");

        panel.add(addCandidate);
        panel.add(addCompany);
        panel.add(viewCandidates);
        panel.add(viewCompanies);
        panel.add(checkEligibility);
        panel.add(clearScreen);

        add(panel, BorderLayout.WEST);

        // Display Area
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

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
            displayArea.setText("=== Candidates ===\n");
            for (Candidate c : candidates) {
                displayArea.append(c + "\n");
            }
        });

        // View Companies
        viewCompanies.addActionListener(e -> {
            displayArea.setText("=== Companies ===\n");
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

