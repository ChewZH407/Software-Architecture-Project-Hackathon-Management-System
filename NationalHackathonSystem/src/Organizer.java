public class Organizer extends Staff {

    public Organizer(int staffID, String staffName, String password, String role) {
        super(staffID, staffName, password, role);
    }
        // Assign judges to a team
        public void assignJudgeToTeam(Judge judge, Team team) {
        }

        // Manage categories
        public void updateTeamCategory(Team team, String newCategory) {
        }

        // Example: Organizer generates report
        public void generateCompetitionReport() {
        }
    }


