import java.util.ArrayList;

public class Staff {

        private int staffID;
        private String staffName;
        private String password;
        private String role;
        private boolean loggedIn;

        public Staff(int staffID, String staffName, String password, String role) {
            this.staffID = staffID;
            this.staffName = staffName;
            this.password = password;
            this.role = role;
            this.loggedIn = false;
        }

        // -------- Login method --------
        public boolean login(String inputPassword) {
            if (password.equals(inputPassword)) {
                loggedIn = true;
                return true;
            }
            return false;
        }

        // -------- Logout method --------
        public void logout() {
            loggedIn = false;
        }

        // -------- View full team details --------
        public ArrayList<String> viewTeamDetails(TeamList teamList) {
            ArrayList<String> details = new ArrayList<>();
            if (!loggedIn) return details; // empty list if not logged in

            for (Team team : teamList.getAllTeams()) {
                details.add(team.getDetailedInfo());
            }
            return details;
        }

        // -------- Print report --------
        public ArrayList<String> printReport(TeamList teamList) {
            ArrayList<String> report = new ArrayList<>();
            if (!loggedIn) return report;

            report.add("=== Hackathon Final Report ===");
            report.addAll(teamList.getFinalReport()); // TeamList handles report generation
            return report;
        }

        // -------- Getters --------
        public int getStaffID() { return staffID; }
        public String getStaffName() { return staffName; }
        public String getRole() { return role; }
        public boolean isLoggedIn() { return loggedIn; }

    }