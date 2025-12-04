import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class HackathonGUIView extends JFrame {

    private JButton closeButton;

    private JTable teamsTable;
    private DefaultTableModel teamsTableModel;

    private JTable scoresTable;
    private DefaultTableModel scoresTableModel;

    private JTextField nameField, categoryField, universityField;
    private JComboBox<String> statusBox;
    private JButton updateTeamButton, removeTeamButton;

    private JPanel scoresPanel;

    public HackathonGUIView() {
        setTitle("Hackathon Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ---------- TOP BAR ----------
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        closeButton = new JButton("Close & Generate Report");
        topPanel.add(closeButton);

        add(topPanel, BorderLayout.NORTH);

        // ---------- LEFT: TEAMS TABLE ----------
        String[] teamColumns = {"Team ID", "Team Name", "University", "Category", "Status", "Avg Score"};
        teamsTableModel = new DefaultTableModel(teamColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        teamsTable = new JTable(teamsTableModel);
        teamsTable.setAutoCreateRowSorter(true);
        teamsTable.setRowHeight(24);

        JScrollPane teamsScroll = new JScrollPane(teamsTable);

        // ---------- RIGHT SIDE ----------
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());

        // ----- Team Details (small) -----
        JPanel detailsPanel = new JPanel();
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Team Details"));
        detailsPanel.setLayout(new GridLayout(0, 1, 5, 5));
        detailsPanel.setPreferredSize(new Dimension(300, 250));

        nameField = new JTextField(15);
        categoryField = new JTextField(15);
        universityField = new JTextField(15);
        statusBox = new JComboBox<>(new String[]{"Active", "Kicked Out"});
        updateTeamButton = new JButton("Update Team");
        removeTeamButton = new JButton("Remove Team");

        detailsPanel.add(new JLabel("Team Name:"));
        detailsPanel.add(nameField);
        detailsPanel.add(new JLabel("Category:"));
        detailsPanel.add(categoryField);
        detailsPanel.add(new JLabel("University:"));
        detailsPanel.add(universityField);
        detailsPanel.add(new JLabel("Status:"));
        detailsPanel.add(statusBox);
        detailsPanel.add(updateTeamButton);
        detailsPanel.add(removeTeamButton);

        // ----- Scores Panel (big bottom) -----
        scoresPanel = new JPanel(new BorderLayout());
        scoresPanel.setBorder(BorderFactory.createTitledBorder("Scores"));
        scoresPanel.setPreferredSize(new Dimension(300, 300));

        // Add both to right side
        rightPanel.add(detailsPanel, BorderLayout.NORTH);
        rightPanel.add(scoresPanel, BorderLayout.CENTER);

        // ---------- SPLIT PANE ----------
        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                teamsScroll,
                rightPanel
        );

        splitPane.setDividerLocation(700); // More space for the Teams table
        splitPane.setResizeWeight(0.65);   // Left panel gets more width

        add(splitPane, BorderLayout.CENTER);
    }

    // --------- Getters ---------
    public JButton getCloseButton() { return closeButton; }
    public JTable getTeamsTable() { return teamsTable; }
    public DefaultTableModel getTeamsTableModel() { return teamsTableModel; }
    public DefaultTableModel getScoresTableModel() { return scoresTableModel; }
    public JTable getScoresTable() { return scoresTable; }

    public JTextField getNameField() { return nameField; }
    public JTextField getCategoryField() { return categoryField; }
    public JTextField getUniversityField() { return universityField; }
    public JComboBox<String> getStatusBox() { return statusBox; }
    public JButton getUpdateTeamButton() { return updateTeamButton; }
    public JButton getRemoveTeamButton() { return removeTeamButton; }

    // --------- Populate Methods ---------
    public void populateTeamsTable(ArrayList<Team> teams) {
        teamsTableModel.setRowCount(0);
        for (Team t : teams) {
            teamsTableModel.addRow(new Object[]{
                    t.getTeamID(),
                    t.getTeamName(),
                    t.getUniversity(),
                    t.getCategoryName(),
                    t.getStatus(),
                    String.format("%.2f", t.getAverageScore())
            });
        }
    }

    public void populateScoresTable(Team team) {

        scoresTableModel = new DefaultTableModel(
                new String[]{"Judge", "Creativity", "Technical", "Teamwork", "Presentation", "Overall"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col >= 1 && col <= 4;
            }
        };

        for (Score s : team.getScores()) {
            scoresTableModel.addRow(new Object[]{
                    s.getJudgeName(),
                    s.getCreativity(),
                    s.getTechnicalImplementation(),
                    s.getTeamwork(),
                    s.getPresentation(),
                    String.format("%.2f", s.getOverallScore())
            });
        }

        scoresTable = new JTable(scoresTableModel);
        scoresTable.setRowHeight(24);

        scoresPanel.removeAll();
        scoresPanel.add(new JScrollPane(scoresTable), BorderLayout.CENTER);
        scoresPanel.revalidate();
        scoresPanel.repaint();
    }

    public void displayTeamDetails(Team team) {
        nameField.setText(team.getTeamName());
        categoryField.setText(team.getCategoryName());
        universityField.setText(team.getUniversity());
        statusBox.setSelectedItem(team.getStatus());
    }
}
