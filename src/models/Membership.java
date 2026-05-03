package models;

/**
 * Membership – UC13: Leave Society / UC20: Maintain Member Records
 * Tracks active membership of a student in a society.
 */
public class Membership {
    public enum Status { ACTIVE, LEFT, SUSPENDED }

    private int membershipId;
    private int studentId;
    private int societyId;
    private String studentName;
    private String societyName;
    private Status status;
    private String joinDate;   // stored as string for simplicity

    public Membership(int membershipId, int studentId, int societyId,
                      String studentName, String societyName, String joinDate) {
        this.membershipId = membershipId;
        this.studentId    = studentId;
        this.societyId    = societyId;
        this.studentName  = studentName;
        this.societyName  = societyName;
        this.status       = Status.ACTIVE;
        this.joinDate     = joinDate;
    }

    // UC13: member voluntarily leaves
    public void leaveSociety() {
        this.status = Status.LEFT;
    }

    // UC20: update record
    public void suspend() {
        this.status = Status.SUSPENDED;
    }

    public void reinstate() {
        this.status = Status.ACTIVE;
    }

    // Getters
    public int getMembershipId()  { return membershipId; }
    public int getStudentId()     { return studentId; }
    public int getSocietyId()     { return societyId; }
    public String getStudentName(){ return studentName; }
    public String getSocietyName(){ return societyName; }
    public Status getStatus()     { return status; }
    public String getJoinDate()   { return joinDate; }

    // Setters
    public void setStatus(Status s) { this.status = s; }

    @Override
    public String toString() {
        return "Membership[student=" + studentName + ", society="
                + societyName + ", status=" + status + "]";
    }
}
