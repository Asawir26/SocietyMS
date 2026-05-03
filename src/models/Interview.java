package models;

import java.time.LocalDateTime;

/**
 * Interview – UC09: Conduct Interviews
 * Society heads schedule and record interview outcomes for applicants.
 */
public class Interview {
    public enum Outcome { SCHEDULED, PASSED, FAILED, RESCHEDULED, NO_SHOW }

    private int interviewId;
    private int requestId;      // links to MembershipRequest
    private int studentId;
    private int societyId;
    private LocalDateTime scheduledTime;
    private Outcome outcome;
    private String notes;       // interviewer's recorded notes (UC09: record outcome)

    public Interview(int interviewId, int requestId, int studentId,
                     int societyId, LocalDateTime scheduledTime) {
        this.interviewId   = interviewId;
        this.requestId     = requestId;
        this.studentId     = studentId;
        this.societyId     = societyId;
        this.scheduledTime = scheduledTime;
        this.outcome       = Outcome.SCHEDULED;
        this.notes         = "";
    }

    // UC09: Record outcome after interview is conducted
    public void recordOutcome(Outcome outcome, String notes) {
        this.outcome = outcome;
        this.notes   = notes;
    }

    // UC09: Reschedule if applicant unavailable
    public void reschedule(LocalDateTime newTime) {
        this.scheduledTime = newTime;
        this.outcome       = Outcome.RESCHEDULED;
    }

    // Getters
    public int getInterviewId()            { return interviewId; }
    public int getRequestId()              { return requestId; }
    public int getStudentId()              { return studentId; }
    public int getSocietyId()              { return societyId; }
    public LocalDateTime getScheduledTime(){ return scheduledTime; }
    public Outcome getOutcome()            { return outcome; }
    public String getNotes()               { return notes; }

    // Setters
    public void setOutcome(Outcome o)  { this.outcome = o; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return "Interview[id=" + interviewId + ", student=" + studentId
                + ", outcome=" + outcome + "]";
    }
}
