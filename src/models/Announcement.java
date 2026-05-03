package models;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

/**
 * Announcement – UC12: Send Announcements
 * Society heads post announcements via email for upcoming events.
 * Special requirement: must notify members at least 1 week before event.
 */
public class Announcement {
    private int announcementId;
    private int societyId;
    private String subject;
    private String body;
    private LocalDateTime sentAt;
    private List<String> recipientEmails; // UC12: select recipients

    public Announcement(int announcementId, int societyId,
                        String subject, String body) {
        this.announcementId  = announcementId;
        this.societyId       = societyId;
        this.subject         = subject;
        this.body            = body;
        this.sentAt          = LocalDateTime.now();
        this.recipientEmails = new ArrayList<>();
    }

    // UC12: add a recipient before sending
    public void addRecipient(String email) {
        if (email != null && !email.isBlank() && !recipientEmails.contains(email)) {
            recipientEmails.add(email);
        }
    }

    /**
     * UC12 special requirement: announcement must be sent at least 1 week
     * before the event. Returns true if the timing constraint is satisfied.
     */
    public boolean isOnTime(LocalDateTime eventDateTime) {
        return sentAt.plusDays(7).isBefore(eventDateTime)
            || sentAt.plusDays(7).isEqual(eventDateTime);
    }

    // Getters
    public int getAnnouncementId()          { return announcementId; }
    public int getSocietyId()               { return societyId; }
    public String getSubject()              { return subject; }
    public String getBody()                 { return body; }
    public LocalDateTime getSentAt()        { return sentAt; }
    public List<String> getRecipientEmails(){ return recipientEmails; }

    // Setters
    public void setSubject(String s) { this.subject = s; }
    public void setBody(String b)    { this.body = b; }

    @Override
    public String toString() {
        return "Announcement[id=" + announcementId + ", subject=" + subject
                + ", recipients=" + recipientEmails.size() + "]";
    }
}
