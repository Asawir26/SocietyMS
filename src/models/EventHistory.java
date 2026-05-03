package models;

import java.time.LocalDateTime;

/**
 * EventHistory – UC14: Maintain Event History
 */
public class EventHistory {
    private int historyId;
    private int eventId;
    private String eventTitle;
    private String venue;
    private int societyId;
    private LocalDateTime heldOn;
    private int totalRegistered;
    private int totalAttended;
    private String summary;

    public EventHistory(int historyId, int eventId, String eventTitle,
                        String venue, int societyId, LocalDateTime heldOn,
                        int totalRegistered) {
        this.historyId       = historyId;
        this.eventId         = eventId;
        this.eventTitle      = eventTitle;
        this.venue           = venue;
        this.societyId       = societyId;
        this.heldOn          = heldOn;
        this.totalRegistered = totalRegistered;
        this.totalAttended   = 0;
        this.summary         = "";
    }

    public void setTotalAttended(int n) { this.totalAttended = n; }
    public void setSummary(String s)    { this.summary = s; }

    public int getHistoryId()          { return historyId; }
    public int getEventId()            { return eventId; }
    public String getEventTitle()      { return eventTitle; }
    public String getVenue()           { return venue; }
    public int getSocietyId()          { return societyId; }
    public LocalDateTime getHeldOn()   { return heldOn; }
    public int getTotalRegistered()    { return totalRegistered; }
    public int getTotalAttended()      { return totalAttended; }
    public String getSummary()         { return summary; }

    @Override
    public String toString() {
        return "EventHistory[title=" + eventTitle + ", heldOn=" + heldOn
                + ", attended=" + totalAttended + "/" + totalRegistered + "]";
    }
}
