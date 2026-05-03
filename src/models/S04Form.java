package models;

import java.time.LocalDateTime;

/**
 * S04Form – UC17: Submit S04 Form / UC18: Fill Form Details / UC19: Approve/Reject Event Form
 */
public class S04Form {
    public enum FormStatus { DRAFT, SUBMITTED, APPROVED, REJECTED }

    private int formId;
    private int eventId;
    private int submittedByUserId;
    private LocalDateTime eventDateTime;
    private String venue;
    private String guestInfo;
    private String additionalNotes;
    private FormStatus status;
    private LocalDateTime submittedAt;
    private String directorRemarks;

    public S04Form(int formId, int eventId, int submittedByUserId) {
        this.formId            = formId;
        this.eventId           = eventId;
        this.submittedByUserId = submittedByUserId;
        this.status            = FormStatus.DRAFT;
        this.directorRemarks   = "";
    }

    /** UC18 – Fill Form Details: date/time and venue are required */
    public boolean fillDetails(LocalDateTime eventDateTime, String venue,
                               String guestInfo, String notes) {
        if (eventDateTime == null || venue == null || venue.isBlank()) return false;
        this.eventDateTime   = eventDateTime;
        this.venue           = venue;
        this.guestInfo       = guestInfo;
        this.additionalNotes = notes;
        return true;
    }

    /** UC17 – Submit form; precondition: details must be filled */
    public boolean submit() {
        if (eventDateTime == null || venue == null || venue.isBlank()) return false;
        this.status      = FormStatus.SUBMITTED;
        this.submittedAt = LocalDateTime.now();
        return true;
    }

    /** UC19 – Director approves */
    public void approve(String remarks) {
        this.status          = FormStatus.APPROVED;
        this.directorRemarks = remarks;
    }

    /** UC19 – Director rejects */
    public void reject(String remarks) {
        this.status          = FormStatus.REJECTED;
        this.directorRemarks = remarks;
    }

    public int getFormId()                  { return formId; }
    public int getEventId()                 { return eventId; }
    public int getSubmittedByUserId()       { return submittedByUserId; }
    public LocalDateTime getEventDateTime() { return eventDateTime; }
    public String getVenue()                { return venue; }
    public String getGuestInfo()            { return guestInfo; }
    public String getAdditionalNotes()      { return additionalNotes; }
    public FormStatus getStatus()           { return status; }
    public LocalDateTime getSubmittedAt()   { return submittedAt; }
    public String getDirectorRemarks()      { return directorRemarks; }

    @Override
    public String toString() {
        return "S04Form[id=" + formId + ", event=" + eventId + ", status=" + status + "]";
    }
}
