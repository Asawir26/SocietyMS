package models;

/**
 * EventFeedback – UC10: Submit Event Feedback
 * Students submit feedback after attending an event.
 * Precondition: student must have been registered for the event (UC11).
 */
public class EventFeedback {
    private int feedbackId;
    private int eventId;
    private int studentId;
    private int rating;       // 1–5 star rating
    private String comments;

    public EventFeedback(int feedbackId, int eventId, int studentId,
                         int rating, String comments) {
        this.feedbackId = feedbackId;
        this.eventId    = eventId;
        this.studentId  = studentId;
        this.rating     = validateRating(rating);
        this.comments   = comments;
    }

    // UC10: rating must be between 1 and 5
    private int validateRating(int r) {
        if (r < 1) return 1;
        if (r > 5) return 5;
        return r;
    }

    // Getters
    public int getFeedbackId()  { return feedbackId; }
    public int getEventId()     { return eventId; }
    public int getStudentId()   { return studentId; }
    public int getRating()      { return rating; }
    public String getComments() { return comments; }

    // Setters
    public void setRating(int rating)      { this.rating = validateRating(rating); }
    public void setComments(String c)      { this.comments = c; }

    @Override
    public String toString() {
        return "Feedback[event=" + eventId + ", student=" + studentId
                + ", rating=" + rating + "/5]";
    }
}
