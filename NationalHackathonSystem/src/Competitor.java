public class Competitor {

    private String studentID;
    private String email;
    private int phoneNumber;
    private boolean isLeader;
    private String teamID;

    public Competitor(String studentID, String email, int phoneNumber, boolean isLeader) {
        this.studentID = studentID;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isLeader = isLeader;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setTeamID(String teamID) {
        this.teamID = teamID;
    }

    public String getTeamID() {
        return teamID;
    }

    public String toString() {
        return studentID + "," + email + "," + phoneNumber + "," + isLeader + "," + teamID;
    }
}
