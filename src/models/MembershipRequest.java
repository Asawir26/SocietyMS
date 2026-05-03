package models;

/**
 * MembershipRequest – tracks a student's application to a society.
 * UC04: Apply to Join Society
 * UC05: Approve/Reject Request
 */
public class MembershipRequest {
    public enum Status { PENDING, APPROVED, REJECTED }

    private int requestId;
    private int studentId;
    private int societyId;
    private Status status;
    private String studentName;
    private String societyName;

    public MembershipRequest(int requestId, int studentId, int societyId,
                              String studentName, String societyName) {
        this.requestId = requestId;
        this.studentId = studentId;
        this.societyId = societyId;
        this.studentName = studentName;
        this.societyName = societyName;
        this.status = Status.PENDING;
    }

    // Getters
    public int getRequestId()      { return requestId; }
    public int getStudentId()      { return studentId; }
    public int getSocietyId()      { return societyId; }
    public Status getStatus()      { return status; }
    public String getStudentName() { return studentName; }
    public String getSocietyName() { return societyName; }

    // Setters
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return "Request[student=" + studentName + ", society=" + societyName
                + ", status=" + status + "]";
    }
}
