import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class TeamList {

    private ArrayList<Team> teams;

    public TeamList() {
        teams = new ArrayList<>();
    }

    // -------------------------
    // LOAD TEAMS CSV
    // -------------------------
    public void loadTeamsCSV(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } // skip header
    
                String[] p = line.split(",");
                String teamID = p[0].trim();
                String teamName = p[1].trim();
                String university = p[2].trim();
                String category = p[3].trim();
                String status = (p.length > 4) ? p[4].trim() : "Active";

                Team t = new Team(teamID, teamName, university, category, status);
                addTeam(t);
            }
        } catch (Exception e) {
            System.out.println("Error loading teams: " + e.getMessage());
        }
    }

    // -------------------------
    // LOAD COMPETITORS CSV
    // -------------------------
    public void loadCompetitorListCSV(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } // skip header

                String[] p = line.split(",");
                if (p.length < 5) continue; // skip invalid lines

                // Clean each field
                String studentID = p[0].trim().replace("\r", "");
                String email = p[1].trim().replace("\r", "");
                int phoneNumber = Integer.parseInt(p[2].trim());
                boolean isLeader = Boolean.parseBoolean(p[3].trim());
                String teamID = p[4].trim().replace("\r", "");

                Competitor c = new Competitor(studentID, email, phoneNumber, isLeader);
                c.setTeamID(teamID);

                Team team = findTeam(teamID);
                if (team != null) {
                    team.addCompetitor(c);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading competitors: " + e.getMessage());
            e.printStackTrace();
        }
    }


    // -------------------------
    // LOAD SCORES CSV
    // -------------------------
    public void loadScoresCSV(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; }

                String[] p = line.split(",");
                String teamID = p[0].trim();
                String judgeName = p[1].trim();
                int creativity = Integer.parseInt(p[2].trim());
                int technical = Integer.parseInt(p[3].trim());
                int teamwork = Integer.parseInt(p[4].trim());
                int presentation = Integer.parseInt(p[5].trim());

                Score s = new Score(teamID, judgeName, creativity, technical, teamwork, presentation, 0);
                s.calculateOverallScore();

                Team t = findTeam(teamID);
                if (t != null) {
                    t.addScore(s);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading scores: " + e.getMessage());
        }
    }

    // -------------------------
    // ADD TEAM
    // -------------------------
    public void addTeam(Team t) {
        teams.add(t);
    }

    // -------------------------
    // FIND TEAM BY ID
    // -------------------------
    public Team findTeam(String id) {
        for (Team t : teams) {
            if (t.getTeamID().equals(id)) {
                return t;
            }
        }
        return null;
    }

    // -------------------------
    // GET ALL TEAMS
    // -------------------------
    public ArrayList<Team> getAllTeams() {
        return teams;
    }

    // -------------------------
    // FINAL REPORT
    // -------------------------
    public ArrayList<String> getFinalReport() {
        ArrayList<String> report = new ArrayList<>();
        report.add("======= HACKATHON REPORT =======");

        for (Team t : teams) {
            report.add(t.getDetailedInfo());
        }

        report.add("\n----- SUMMARY -----");

        Team top = getHighestScoringTeam();
        if (top != null) {
            report.add("Top Team: " + top.getTeamName() + " (Avg Score: " + top.getAverageScore() + ")");
        }

        report.add(String.format("Overall Average Score: %.2f", getOverallAverageScore()));

        int[] freq = getScoreFrequency();
        report.add("Score Frequency:");
        for (int i = 0; i < freq.length; i++) {
            report.add(i + ": " + freq[i]);
        }

        return report;
    }

    // -------------------------
    // ANALYTICS
    // -------------------------
    public Team getHighestScoringTeam() {
        if (teams.isEmpty()) return null;

        Team best = teams.get(0);

        for (Team t : teams) {
            if (t.getAverageScore() > best.getAverageScore()) {
                best = t;
            }
        }
        return best;
    }

    public int[] getScoreFrequency() {
        int[] freq = new int[11]; // scores 0–10

        for (Team t : teams) {
            for (Score s : t.getScores()) {
                freq[s.getCreativity()]++;
                freq[s.getTechnicalImplementation()]++;
                freq[s.getTeamwork()]++;
                freq[s.getPresentation()]++;
            }
        }

        return freq;
    }

    public double getOverallAverageScore() {
        if (teams.isEmpty()) return 0.0;

        double total = 0.0;
        int count = 0;

        for (Team t : teams) {
            total += t.getAverageScore();
            count++;
        }

        return (count == 0) ? 0.0 : total / count;
    }
}
