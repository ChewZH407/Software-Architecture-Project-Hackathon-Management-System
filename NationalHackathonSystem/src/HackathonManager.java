import javax.swing.*;
import java.util.ArrayList;

public class HackathonManager {
    public static void main(String[] args) {
        // -------------------------
        // Load data
        // -------------------------
        TeamList teamList = new TeamList();
        teamList.loadTeamsCSV("HackathonTeams.csv");
        teamList.loadCompetitorListCSV("CompetitorList.csv");
        teamList.loadScoresCSV("Scores.csv");

        // -------------------------
        // Create Staff (Manager)
        // -------------------------
        ArrayList<Staff> staffList = new ArrayList<>();
        staffList.add(new Organizer(1, "Alice", "pass1", "Manager")); // Set as Manager
        staffList.add(new Judge(2, "Bob", "pass2"));
        staffList.add(new Registrationclears(3, "Charlie", "pass3"));

        Staff manager = staffList.get(0); // Use Alice as the manager

        // -------------------------
        // Launch GUI
        // -------------------------
        SwingUtilities.invokeLater(() -> {
            HackathonGUIView view = new HackathonGUIView();

            // Pass the manager as the user so all buttons are enabled
            HackathonGUIController controller = new HackathonGUIController(view, teamList, manager);

            view.setVisible(true);
        });
    }
}
