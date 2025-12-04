public class Score {

    private String teamNumber;          // Team ID
    private String judgeName;           // Judge who scored
    private int creativity;
    private int technicalImplementation;
    private int teamwork;
    private int presentation;
    private double overallScore;

    public void setCreativity(int c) { this.creativity = c; }
    public void setTechnicalImplementation(int t) { this.technicalImplementation = t; }
    public void setTeamwork(int tw) { this.teamwork = tw; }
    public void setPresentation(int p) { this.presentation = p; }

    // Constructor matching CSV reading
    public Score(String teamNumber, String judgeName, int creativity, int technicalImplementation,
                 int teamwork, int presentation, double overallScore) {
        this.teamNumber = teamNumber;
        this.judgeName = judgeName;
        this.creativity = creativity;
        this.technicalImplementation = technicalImplementation;
        this.teamwork = teamwork;
        this.presentation = presentation;
        this.overallScore = overallScore;
    }

    // Alternative constructor (calculate overallScore later)
    public Score(int creativity, int technicalImplementation, int teamwork, int presentation) {
        this("", "", creativity, technicalImplementation, teamwork, presentation, 0);
        calculateOverallScore();
    }

    // -------- Getters --------
    public String getTeamNumber() { return teamNumber; }
    public String getJudgeName() { return judgeName; }
    public int getCreativity() { return creativity; }
    public int getTechnicalImplementation() { return technicalImplementation; }
    public int getTeamwork() { return teamwork; }
    public int getPresentation() { return presentation; }
    public double getOverallScore() { return overallScore; }

    // -------- Setters --------
    public void setTeamNumber(String teamNumber) { this.teamNumber = teamNumber; }
    public void setJudgeName(String judgeName) { this.judgeName = judgeName; }
    public void setOverallScore(double overallScore) { this.overallScore = overallScore; }

    // -------- Calculate overallScore from the 4 components --------
    public void calculateOverallScore() {
        // Simple average as an example
        this.overallScore = (creativity + technicalImplementation + teamwork + presentation) / 4.0;
    }

    @Override
    public String toString() {
        return "Judge: " + judgeName + ", Creativity: " + creativity + ", Technical: " + technicalImplementation +
                ", Teamwork: " + teamwork + ", Presentation: " + presentation + ", Overall: " + overallScore;
    }
}
