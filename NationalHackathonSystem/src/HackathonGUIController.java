import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class HackathonGUIController {

    private HackathonGUIView view;
    private TeamList teamList;
    private Object user; // Can be Staff, Competitor, or null (Guest)

    public HackathonGUIController(HackathonGUIView view, TeamList teamList, Object user) {
        this.view = view;
        this.teamList = teamList;
        this.user = user;
        initController();
    }

    private void initController() {
        // Populate the table initially
        view.populateTeamsTable(teamList.getAllTeams());

        // Add listener to select a team in the table
        view.getTeamsTable().getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = view.getTeamsTable().getSelectedRow();
            if (selectedRow >= 0) {
                Team team = teamList.getAllTeams().get(selectedRow);
                view.displayTeamDetails(team);
                view.populateScoresTable(team);

                // Disable editing if Guest or Student
                if (user == null || user instanceof Competitor) {
                    view.getUpdateTeamButton().setEnabled(false);
                    view.getRemoveTeamButton().setEnabled(false);
                    view.getNameField().setEditable(false);
                    view.getCategoryField().setEditable(false);
                    view.getUniversityField().setEditable(false);
                    view.getStatusBox().setEnabled(false);
                } else if (user instanceof Staff) {
                    // Staff can edit
                    view.getUpdateTeamButton().setEnabled(true);
                    view.getRemoveTeamButton().setEnabled(true);
                    view.getNameField().setEditable(true);
                    view.getCategoryField().setEditable(true);
                    view.getUniversityField().setEditable(true);
                    view.getStatusBox().setEnabled(true);
                }
            }
        });

        // Close button
        view.getCloseButton().addActionListener(e -> closeApplication());

        // Update team button (for Staff only)
        if (user instanceof Staff) {
            view.getUpdateTeamButton().addActionListener(e -> updateSelectedTeam());
            view.getRemoveTeamButton().addActionListener(e -> removeSelectedTeam());
        }
    }

    private void updateSelectedTeam() {
        int selectedRow = view.getTeamsTable().getSelectedRow();
        if (selectedRow >= 0) {
            Team team = teamList.getAllTeams().get(selectedRow);
            team.setTeamName(view.getNameField().getText());
            team.setCategoryName(view.getCategoryField().getText());
            team.setUniversity(view.getUniversityField().getText());
            team.setStatus((String) view.getStatusBox().getSelectedItem());

            // Refresh table
            view.populateTeamsTable(teamList.getAllTeams());
            JOptionPane.showMessageDialog(view, "Team updated!");
        }
    }

    private void removeSelectedTeam() {
        int selectedRow = view.getTeamsTable().getSelectedRow();
        if (selectedRow >= 0) {
            Team team = teamList.getAllTeams().get(selectedRow);
            teamList.getAllTeams().remove(team);
            view.populateTeamsTable(teamList.getAllTeams());
            JOptionPane.showMessageDialog(view, "Team removed!");
        }
    }

    private void closeApplication() {
        // Generate report
        ArrayList<String> report = teamList.getFinalReport();
        try {
            java.nio.file.Files.write(java.nio.file.Paths.get("HackathonReport.txt"), report);
            JOptionPane.showMessageDialog(view, "Report saved as HackathonReport.txt");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error saving report: " + ex.getMessage());
        }

        // Close application
        System.exit(0);
    }
}
