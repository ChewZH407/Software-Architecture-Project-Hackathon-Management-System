import java.util.ArrayList;

public class Team {

        private String teamID;
        private String teamName;
        private String university;
        private String categoryName;
        private String status; // e.g. "Active", "Kicked Out"

        private ArrayList<Competitor> competitors;
        private ArrayList<Score> scores;

        public Team(String teamID, String teamName, String university, String categoryName, String status) {
            this.teamID = teamID;
            this.teamName = teamName;
            this.university = university;
            this.categoryName = categoryName;
            this.status = status;

            this.competitors = new ArrayList<>();
            this.scores = new ArrayList<>();
        }

        // -------- Getters --------
        public String getTeamID() { return teamID; }
        public String getTeamName() { return teamName; }
        public String getUniversity() { return university; }
        public String getCategoryName() { return categoryName; }
        public String getStatus() { return status; }
        public ArrayList<Score> getScores() { return scores; }

        //-------- Setter --------
        public void setStatus(String status) {
            this.status = status;
        }
        public void setTeamName(String teamName) {
            this.teamName = teamName;
        }

        public void setCategoryName(String categoryName) {
            this.categoryName = categoryName;
        }

        public void setUniversity(String university) {
            this.university = university;
        }

        // -------- Add competitor --------
        public void addCompetitor(Competitor c) {
            competitors.add(c);
        }

        public ArrayList<Competitor> getCompetitors() {
            return competitors;
        }

        // -------- Add score --------
        public void addScore(Score s) {
            scores.add(s);
        }

        // -------- Average Score --------
        public double getAverageScore() {
            if (scores.isEmpty()) return 0;
            double total = 0;
            for (Score s : scores) {
                total += s.getOverallScore();
            }
            return total / scores.size();
        }


    // -------- Detailed Report Output --------
        public String getDetailedInfo() {
            StringBuilder sb = new StringBuilder();

            sb.append("\n----------------------------------\n");
            sb.append("Team ID: ").append(teamID).append("\n");
            sb.append("Name: ").append(teamName).append("\n");
            sb.append("University: ").append(university).append("\n");
            sb.append("Category: ").append(categoryName).append("\n");
            sb.append("Status: ").append(status).append("\n");

            sb.append("Competitors:\n");
            for (Competitor c : competitors) {
                sb.append("   ").append(c).append("\n");
            }

            sb.append("Scores:\n");
            for (Score s : scores) {
                sb.append("   ").append(s).append("\n");
            }

            sb.append("Average Score: ").append(getAverageScore()).append("\n");

            return sb.toString();
        }
    }

