package models;

import java.time.LocalDateTime;

/**
 * SocietyMembership – UC13: Leave Society / UC20: Maintain Member Records
 * Tracks a confirmed (approved) membership between a student and a society.
 * When a student leaves (UC13), the membership status is set to INACTIVE.
 */
public class SocietyMembership {
    public enum MembershipStatus { ACTIVE, INACTIVE }

    private int membershipId;
    private int studentId;
    private int societyId;
    private String studentName;
    private String societyName;
    private MembershipStatus status;
    private LocalDateTime joinedAt;
    private LocalDateTime leftAt; // null if still active

    public SocietyMembership(int membershipId, int studentId, int societyId,
                              String studentName, String societyName) {
        this.membershipId = membershipId;
        this.studentId    = studentId;
        this.societyId    = societyId;
        this.studentName  = studentName;
        this.societyName  = societyName;
        this.status       = MembershipStatus.ACTIVE;
        this.joinedAt     = LocalDateTime.now();
        this.leftAt       = null;
    }

    /**
     * UC13: Member voluntarily leaves the society.
     * Precondition: membership must be ACTIVE.
     * Returns false if member is not currently active.
     */
    public boolean leaveSociety() {
        if (status == MembershipStatus.INACTIVE) return false;
        this.status = MembershipStatus.INACTIVE;
        this.leftAt = LocalDateTime.now();
        return true;
    }

    public boolean isActive() { return status == MembershipStatus.ACTIVE; }

    // Getters
    public int getMembershipId()          { return membershipId; }
    public int getStudentId()             { return studentId; }
    public int getSocietyId()             { return societyId; }
    public String getStudentName()        { return studentName; }
    public String getSocietyName()        { return societyName; }
    public MembershipStatus getStatus()   { return status; }
    public LocalDateTime getJoinedAt()    { return joinedAt; }
    public LocalDateTime getLeftAt()      { return leftAt; }

    @Override
    public String toString() {
        return "Membership[student=" + studentName + ", society=" + societyName
                + ", status=" + status + "]";
    }
}
